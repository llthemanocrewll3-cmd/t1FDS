package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDateTime;
import java.util.LinkedList;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IPedidoRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;

@Repository
public class PedidoJPA implements IPedidoRepository {

    private final PedidoBDRepository pedidoBDRepository;

    public PedidoJPA(PedidoBDRepository pedidoBDRepository) {
        this.pedidoBDRepository = pedidoBDRepository;
    }

    @Override
    public List<Pedido> pedidosCliente(String cpf) {
        List<PedidoBD> listaDoBanco = pedidoBDRepository.findByClienteCpf(cpf);
        return pedidoBDparaPedido(listaDoBanco);
    }

    //como o JPA que está gerando o id, o retorna para mostrar no dto / atualizar o da memória
    @Override
    public long salvar(Pedido pedido) {
        PedidoBD espelho = pedidoParaPedidoBD(pedido);
        pedidoBDRepository.save(espelho);
        return espelho.getId();
    }

    public List<Pedido> pedidoBDparaPedido(List<PedidoBD> pedidosBD) {
        return pedidosBD.stream()
                .map(this::pedidoBDparaPedido)
                .collect(Collectors.toList());
    }

    private PedidoBD pedidoParaPedidoBD(Pedido p) {
        if (p == null) {
            return null;
        }

        ClienteBD clienteBD = null;
        if (p.getCliente() != null) {
            clienteBD = new ClienteBD(
                p.getCliente().getCpf(),
                p.getCliente().getNome(),
                p.getCliente().getCelular(),
                p.getCliente().getEndereco(),
                p.getCliente().getEmail()
            );
        }

        List<ItemPedidoBD> itensBD = new LinkedList<>();
        if (p.getItens() != null) {
            for (ItemPedido item : p.getItens()) {
                ProdutoBD prodBD = new ProdutoBD();
                prodBD.setId(item.getItem().getId());
                prodBD.setDescricao(item.getItem().getDescricao());
                prodBD.setPreco(item.getItem().getPreco());

                itensBD.add(new ItemPedidoBD(item.getQuantidade(), prodBD));
            }
        }

        return new PedidoBD(
            p.getId(),
            clienteBD,
            p.getDataHoraPagamento(),
            itensBD,
            p.getStatus(),
            p.getValor(),
            p.getImpostos(),
            p.getDesconto(),
            p.getValorCobrado()
        );
    }

    public Pedido pedidoBDparaPedido(PedidoBD p) {
        if (p == null) {
            return null;
        }

        Cliente clientePuro = null;
        if (p.getCliente() != null) {
            clientePuro = new Cliente(
                p.getCliente().getCpf(),
                p.getCliente().getNome(),
                p.getCliente().getCelular(),
                p.getCliente().getEndereco(),
                p.getCliente().getEmail()
            );
        }

        List<ItemPedido> itensPuros = new LinkedList<>();
        if (p.getItens() != null) {
            for (ItemPedidoBD itemBD : p.getItens()) {
                if (itemBD.getProduto() != null) {
                    itensPuros.add(new ItemPedido(itemBD.getProduto().paraDominio(), itemBD.getQuantidade()));
                }
            }
        }

        return new Pedido(
            p.getId(),
            clientePuro,
            p.getDataHoraPagamento(),
            itensPuros,
            p.getStatus(),
            p.getValor(),
            p.getImpostos(),
            p.getDesconto(),
            p.getValorCobrado()
        );
    }

    @Override
    public Pedido recuperaPorId(long id) {
        return pedidoBDparaPedido(pedidoBDRepository.findById(id).orElse(null));
    }

    @Override
    public int contaPedidosRecentes(String cpf, LocalDateTime dataLimite) {
        return pedidoBDRepository.contaPedidosRecentes(cpf, dataLimite);
    }
}
