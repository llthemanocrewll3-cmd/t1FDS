package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "estoque")
@Getter @Setter @NoArgsConstructor

//sem itemEstoque pois daria muito trabalho pra passar e tirar de dominio enquanto nao seria necessario
public class EstoqueBD {

    @Id
    private Long ingredienteId;

    private int quantidade;

    public EstoqueBD(Long ingredienteId, int quantidade) {
        this.ingredienteId = ingredienteId;
        this.quantidade = quantidade;
    }
}
