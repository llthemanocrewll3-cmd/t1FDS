package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades;

import java.time.LocalDateTime;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido.Status;

public class EstadosPedido {
    private long pedidoId;
    private Status statusPedido;
    private LocalDateTime tempoMudanca;

    public EstadosPedido(long pedidoId, Status statusPedido, LocalDateTime tempoMudanca){
        this.pedidoId = pedidoId;
        this.statusPedido = statusPedido;
        this.tempoMudanca = tempoMudanca;
    }

    public long getPedidoId(){
        return this.pedidoId;
    }

    public Status getStatus(){
        return this.statusPedido;
    }

    public LocalDateTime getTempoMudanca(){
        return this.tempoMudanca;
    }
}
