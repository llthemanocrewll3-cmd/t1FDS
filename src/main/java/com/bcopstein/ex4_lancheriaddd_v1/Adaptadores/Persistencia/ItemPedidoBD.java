package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_itens_pedido")
//ja poe getter e setter automaticamente
@Getter
@Setter
@NoArgsConstructor
public class ItemPedidoBD {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantidade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id")
    private ProdutoBD produto;

    public ItemPedidoBD(int quantidade, ProdutoBD produto) {
        this.quantidade = quantidade;
        this.produto = produto;
    }
}
