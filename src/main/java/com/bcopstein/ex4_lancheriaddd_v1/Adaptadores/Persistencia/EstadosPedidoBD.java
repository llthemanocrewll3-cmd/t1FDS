package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import java.time.LocalDateTime;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table(name = "estadosPedido")
public class EstadosPedidoBD {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idHistorico;

    @ManyToOne 
    @JoinColumn(name = "id")
    private PedidoBD pedido;

    @Enumerated(EnumType.STRING)
    private Status statusPedido;
    private LocalDateTime tempoMudanca;


    public EstadosPedidoBD() {}

    public EstadosPedidoBD(PedidoBD pedido, Status statusPedido, LocalDateTime tempoMudanca){
        this.pedido = pedido;
        this.statusPedido = statusPedido;
        this.tempoMudanca = tempoMudanca;
    }

    public long getPedidoId(){
        return this.pedido.getId();
    }

    public Status getStatus(){
        return this.statusPedido;
    }

    public LocalDateTime getTempoMudanca(){
        return this.tempoMudanca;
    }
}
