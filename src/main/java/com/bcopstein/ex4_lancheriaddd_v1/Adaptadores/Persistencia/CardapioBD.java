package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "cardapios")
@Getter
@Setter
@NoArgsConstructor
public class CardapioBD {

    @Id
    private long id;

    private String titulo;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "cardapio_produto", joinColumns = @JoinColumn(name = "cardapio_id"))
    @Column(name = "produto_id")
    private List<Long> produtoIds = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "cardapio_sugestoes", joinColumns = @JoinColumn(name = "cardapio_id"))
    @Column(name = "produto_id")
    private List<Long> sugestoesDoChefIds = new ArrayList<>();

    public CardapioBD(long id, String titulo, List<Long> produtoIds, List<Long> sugestoesDoChefIds) {
        this.id = id;
        this.titulo = titulo;
        this.produtoIds = produtoIds != null ? produtoIds : new ArrayList<>();
        this.sugestoesDoChefIds = sugestoesDoChefIds != null ? sugestoesDoChefIds : new ArrayList<>();
    }
}
