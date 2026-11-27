package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;

@Entity
@Table(name = "ingredientes")
//mesmo da table nome como ta dos inserts do data.sql
//pra ja fazer autoamticamente getter e setter
@Getter
@Setter
@NoArgsConstructor
public class IngredienteBD {

    @Id
    private Long id;

    private String descricao;

    public IngredienteBD(Long id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }


    public Ingrediente paraDominio() {
        return new Ingrediente(this.id, this.descricao);
    }
}
