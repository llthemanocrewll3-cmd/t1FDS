package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.LinkedList;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Receita;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;

@Entity
@Table(name = "receitas")
@Getter
@Setter
@NoArgsConstructor
public class ReceitaBD {

    @Id
    private Long id;
    private String titulo;
    
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "receita_ingrediente",
        joinColumns = @JoinColumn(name = "receita_id"),
        inverseJoinColumns = @JoinColumn(name = "ingrediente_id")
    )
    private List<IngredienteBD> ingredientes;

    public ReceitaBD(Long id, String titulo, List<IngredienteBD> ingredientes) {
        this.id = id;
        this.titulo = titulo;
        this.ingredientes = ingredientes;
    }

    public Receita paraDominio() {
        List<Ingrediente> ingredientesNaoBD = new LinkedList<>();
        if (ingredientes != null) {
            for (IngredienteBD in : ingredientes) {
                ingredientesNaoBD.add(in.paraDominio());
            }
        }
        return new Receita(this.id, this.titulo, ingredientesNaoBD);
    }
}
