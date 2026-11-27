package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.PedidoController;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.EstadosPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido.Status;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IClienteRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IProdutoRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.EstoqueService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.HistoricoEstadosPedidoService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PedidoService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ImpostoService.ImpostoService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService.IPoliticaDesconto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService.PoliticaDescontoService;

@Component
public class SubmetePedidoUC {
    private EstoqueService estoqueService;
    private PoliticaDescontoService politicaDescontoService;
    private PedidoService pedidoService;
    private IClienteRepository clienteRepository;
    private IProdutoRepository produtoRepository;
    private ImpostoService impostoService;
    private HistoricoEstadosPedidoService historicoEstadosPedidoService;

    public SubmetePedidoUC(EstoqueService estoqueService, PoliticaDescontoService politicaDescontoService,
            PedidoService pedidoService, IClienteRepository clienteRepository,
            IProdutoRepository produtoRepository,
            HistoricoEstadosPedidoService historicoEstadosPedidoService) {
        this.estoqueService = estoqueService;
        this.politicaDescontoService = politicaDescontoService;
        this.pedidoService = pedidoService;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
        this.impostoService = impostoService;
        this.historicoEstadosPedidoService = historicoEstadosPedidoService;
    }

    //retorna itens faltantes no estoque e sua quantidade
    //retorna itens com id inexistente
    public record ItemFaltanteDTO(String produto, int quantidadeFaltante) {}
    public record SubmetePedidoResponse(
        Pedido pedido,
        List<ItemFaltanteDTO> itensFaltantes,
        List<Long> produtosInexistentes,
        String mensagem
    ) {}

    public synchronized SubmetePedidoResponse run(String cpf, String enderecoEntrega, List<PedidoController.ItemPedidoDTO> itensDto) throws IllegalAccessException {
        Cliente cliente = clienteRepository.clientePorCPF(cpf);
        if (cliente == null) {
            throw new IllegalAccessException("Cliente não encontrado.");
        }

        if (itensDto == null || itensDto.isEmpty()) {
            throw new IllegalAccessException("Sem itens no pedido.");
        }

        List<ItemPedido> itensPedido = new ArrayList<>();
        List<Long> produtosInexistentes = new ArrayList<>();

        for (PedidoController.ItemPedidoDTO dto : itensDto) {
            Produto produto = produtoRepository.recuperaProdutoPorid(dto.idProduto());
            if (produto == null) {
                produtosInexistentes.add(dto.idProduto());
            } else {
                itensPedido.add(new ItemPedido(produto, dto.quantidade()));
            }
        }

        // Modificacao: apos criar pedido, pedidoService adiciona o pedido e forma o ID para que o historico
        // salve esse historico sem causar erro 404 pelo ID nao encontrado
        Pedido pedido = new Pedido(cliente, null, itensPedido, Status.NOVO, 0.0, 0.0, 0.0, 0.0);

        /*
        PedidoBD (espelho do pedido) foi salvo no banco. O adiciona pedido usa o salvar do
        repository, e ambos retornam o id gerado pelo banco pois ele é responsável pela geração
        do ID
        */

        long id = pedidoService.adicionaPedido(pedido);
        pedido.setId(id);

        historicoEstadosPedidoService.salvar(new EstadosPedido(pedido.getId(), pedido.getStatus(), LocalDateTime.now()));

        //O verificaDisponibilidade em vez de false ele retorna o que faltou por distinção: lista vazia significa que nada faltou
        List<Long> ingredientesFaltantes = itensPedido.isEmpty()
                ? List.of()
                : estoqueService.verificaDisponibilidadePedido(itensPedido);

        if (!produtosInexistentes.isEmpty() || !ingredientesFaltantes.isEmpty()) {
            pedido.setStatus(Status.NEGADO);
            pedidoService.adicionaPedido(pedido);
            historicoEstadosPedidoService.salvar(new EstadosPedido(pedido.getId(), pedido.getStatus(), LocalDateTime.now()));

            List<ItemFaltanteDTO> listaFaltantes = pedidoService.calcularItensFaltantes(itensPedido);

            return new SubmetePedidoResponse(
                pedido,
                listaFaltantes,
                produtosInexistentes,
                "Pedido não aprovado. Verifique os itens faltantes ou inexistentes."
            );
        }

        for (ItemPedido item : pedido.getItens()) {
            int quantidadePizzas = item.getQuantidade();
            for (Ingrediente ingrediente : item.getItem().getReceita().getIngredientes()) {
                estoqueService.retira(ingrediente, quantidadePizzas);
            }
        }

        pedidoService.calculaCustoFinal(cliente, pedido);

        pedido.setStatus(Status.APROVADO);
        pedidoService.adicionaPedido(pedido);
        historicoEstadosPedidoService.salvar(new EstadosPedido(pedido.getId(), pedido.getStatus(), LocalDateTime.now()));

        return new SubmetePedidoResponse(
            pedido,
            List.of(),
            List.of(),
            "Pedido OK e aprovado com sucesso!"
        );
    }





}
