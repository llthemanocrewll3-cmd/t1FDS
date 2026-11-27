package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.OneToOne;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "produtos")
//ja poe automatico getter e setter
@Getter @Setter 
public class ProdutoBD {
    @Id
    private long id;
    private String descricao;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "receita_id")
    private ReceitaBD receita;

    private int preco;

    protected ProdutoBD() {
    }

    public ProdutoBD(long id, String descricao, ReceitaBD receita, int preco) {
        if (!Produto.precoValido(preco))
            throw new IllegalArgumentException("Preco invalido: " + preco);
        if (descricao == null || descricao.length() == 0)
            throw new IllegalArgumentException("Descricao invalida");
        if (receita == null)
            throw new IllegalArgumentException("Receita invalida");
        this.id = id;
        this.descricao = descricao;
        this.receita = receita;
        this.preco = preco;
    }

    public long getId(){
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public ReceitaBD getReceita() {
        return receita;
    }

    public int getPreco() {
        return preco;
    }

    public void setPreco(int preco) {
        if (!Produto.precoValido(preco))
            throw new IllegalArgumentException("Preco invalido: " + preco);
        this.preco = preco;
    }

    public static boolean precoValido(int preco) {
        return preco > 0;
    }

    public Produto paraDominio() {
        return new Produto(
            this.id,
            this.descricao,
            this.receita != null ? this.receita.paraDominio() : null,
            this.preco
        );
    }

    @Override
    public String toString() {
        return "Produto [id=" + id + ", descricao=" + descricao + ", receita=" + receita + ", preco=" + preco + "]";
    }
}
