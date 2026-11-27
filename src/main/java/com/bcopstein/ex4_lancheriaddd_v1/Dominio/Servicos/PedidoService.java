package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.SubmetePedidoUC.ItemFaltanteDTO;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IPedidoRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ImpostoService.ImpostoService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService.PoliticaDescontoService;

@Service
public class PedidoService {
    private final IPedidoRepository pedidoRepository;
    private final PoliticaDescontoService politicaDescontoService;
    private final ImpostoService impostoService;
    private EstoqueService estoqueService;


    public PedidoService(IPedidoRepository pedidoRepository, PoliticaDescontoService politicaDescontoService, EstoqueService estoqueService, ImpostoService impostoService) {
        this.pedidoRepository = pedidoRepository;
        this.politicaDescontoService = politicaDescontoService;
        this.estoqueService = estoqueService;
        this.impostoService = impostoService;
    }

    public long adicionaPedido(Pedido pedido) {
        return pedidoRepository.salvar(pedido);
    }

    public Pedido recuperaPorId(long id) {
        return pedidoRepository.recuperaPorId(id);
    }

    public void calculaCustoFinal(Cliente cliente, Pedido pedido) {
        double custoItens = 0.0;
        for (ItemPedido item : pedido.getItens()) {
            custoItens += item.getItem().getPreco() * item.getQuantidade();
        }
        pedido.setValor(custoItens);

        double valorDesconto = politicaDescontoService.calculaDesconto(cliente, pedido);
        pedido.setDesconto(valorDesconto);

        double imposto = impostoService.calculaImposto(custoItens - valorDesconto);
        pedido.setImpostos(imposto);

        pedido.setValorCobrado(custoItens - valorDesconto + imposto);
    }

    public List<ItemFaltanteDTO> calcularItensFaltantes(List<ItemPedido> itens) {
        List<ItemFaltanteDTO> faltantes = new ArrayList<>();
        java.util.Map<Long, Integer> saldoSimulado = new java.util.HashMap<>();

        for (ItemPedido item : itens) {
            int maximoPossivel = item.getQuantidade();

            // Descobre o ingrediente gargalo que limita a produção deste item
            for (Ingrediente ing : item.getItem().getReceita().getIngredientes()) {
                int saldoAtual = saldoSimulado.computeIfAbsent(
                    ing.getId(),
                    id -> estoqueService.retornaQuantidade(id)
                );
                if (saldoAtual < maximoPossivel) {
                    maximoPossivel = saldoAtual;
                }
            }

            int quantidadeQueFaltou = item.getQuantidade() - maximoPossivel;
            if (quantidadeQueFaltou > 0) {
                faltantes.add(new ItemFaltanteDTO(item.getItem().getDescricao(), quantidadeQueFaltou));
            }

            for (Ingrediente ing : item.getItem().getReceita().getIngredientes()) {
                saldoSimulado.put(ing.getId(), saldoSimulado.get(ing.getId()) - maximoPossivel);
            }
        }

        return faltantes;
    }

    public Set<Produto> calculaProdutosIndisponiveis(List<Produto> produtos) {
        Set<Produto> faltantes = new HashSet<>();
        java.util.Map<Long, Integer> saldoSimulado = new java.util.HashMap<>();

        for (Produto produto : produtos) {

            boolean indisponivel = false;
            // Descobre o ingrediente gargalo que limita a produção deste item
            for (Ingrediente ing : produto.getReceita().getIngredientes()) {
                int saldoAtual = saldoSimulado.computeIfAbsent(
                    ing.getId(),
                    id -> estoqueService.retornaQuantidade(id)
                );
                if (saldoAtual < 1) {
                    indisponivel = true;
                    break; //sai do laco dos ingredientes
                }
            }

            if (indisponivel) {
                faltantes.add(produto);
            }
        }

        return faltantes;
    }
}
