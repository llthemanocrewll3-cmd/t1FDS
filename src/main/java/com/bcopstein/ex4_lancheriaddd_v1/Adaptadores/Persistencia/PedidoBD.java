package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;
import java.util.LinkedList;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;

@Entity
@Table(name = "tb_pedidos")
//ja poe getter e setter automaticamente
@Getter
@Setter
@NoArgsConstructor
public class PedidoBD {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_cpf", nullable = false)
    private ClienteBD cliente;

    private LocalDateTime dataHoraPagamento;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinColumn(name = "pedido_id")
    private List<ItemPedidoBD> itens;

    @Enumerated(EnumType.STRING)
    private Pedido.Status status;

    private double valor;
    private double impostos;
    private double desconto;
    private double valorCobrado;

    public PedidoBD(long id, ClienteBD cliente, LocalDateTime dataHoraPagamento, List<ItemPedidoBD> itens,
                    Pedido.Status status, double valor, double impostos, double desconto, double valorCobrado) {
        this.id = id;
        this.cliente = cliente;
        this.dataHoraPagamento = dataHoraPagamento;
        this.itens = itens;
        this.status = status;
        this.valor = valor;
        this.impostos = impostos;
        this.desconto = desconto;
        this.valorCobrado = valorCobrado;
    }

    public Pedido paraDominio() {
        Cliente clientePuro = this.cliente != null ? new Cliente(
            this.cliente.getCpf(),
            this.cliente.getNome(),
            this.cliente.getCelular(),
            this.cliente.getEndereco(),
            this.cliente.getEmail()
        ) : null;

        List<ItemPedido> itensPuros = new LinkedList<>();
        if (this.itens != null) {
            for (ItemPedidoBD itemBD : this.itens) {
                if (itemBD.getProduto() != null) {
                    itensPuros.add(new ItemPedido(itemBD.getProduto().paraDominio(), itemBD.getQuantidade()));
                }
            }
        }

        return new Pedido(
            this.id,
            clientePuro,
            this.dataHoraPagamento,
            itensPuros,
            this.status,
            this.valor,
            this.impostos,
            this.desconto,
            this.valorCobrado
        );
    }
}
