package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.EstadosPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido.Status;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.HistoricoEstadosPedidoService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PedidoService;

@Component 
public class RecuperaPedidosEntreguesUC {
    private PedidoService pedidoService;
    private HistoricoEstadosPedidoService historicoEstadosPedidoService;

    public RecuperaPedidosEntreguesUC(PedidoService pedidoService, HistoricoEstadosPedidoService historicoEstadosPedidoService){
        this.pedidoService = pedidoService;
        this.historicoEstadosPedidoService = historicoEstadosPedidoService;
    }

    public List<Pedido> run(LocalDateTime dataInicial, LocalDateTime dataFinal){

        // Filtra se esta entregue e se a data em que mudou para estado ENTREGUE esta dentro do intervalo
        // definido pela dataInicial e dataFinal
        List<EstadosPedido> historicoDePedidosEntregues = historicoEstadosPedidoService.buscaTodos().stream()
        .filter(historico -> historico.getStatus() == Status.ENTREGUE)
        .filter(historico -> historico.getTempoMudanca().isAfter(dataInicial) 
        && historico.getTempoMudanca().isBefore(dataFinal)).toList();

        if (historicoDePedidosEntregues.isEmpty()){
            return new ArrayList<>();
        }

        List<Pedido> pedidosEntregues = new ArrayList<>();

        for (EstadosPedido historico : historicoDePedidosEntregues){
            pedidosEntregues.add(pedidoService.recuperaPorId(historico.getPedidoId()));
        }

        return pedidosEntregues;
    }
}
