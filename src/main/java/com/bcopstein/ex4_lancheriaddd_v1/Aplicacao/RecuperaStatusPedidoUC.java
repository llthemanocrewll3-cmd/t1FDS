package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;
import java.util.List;

import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.EstadosPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido.Status;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.HistoricoEstadosPedidoService;

@Component 
public class RecuperaStatusPedidoUC {
    private HistoricoEstadosPedidoService historicoEstadosPedidoService;

    public RecuperaStatusPedidoUC(HistoricoEstadosPedidoService historicoEstadosPedidoService){
        this.historicoEstadosPedidoService = historicoEstadosPedidoService;
    }

    // Recupera a ultima linha do historico armazenado e recupera o status
    public Status run(long pedidoId){
        List<EstadosPedido> historicoPorId = historicoEstadosPedidoService.recuperaPeloId(pedidoId);

        if (historicoPorId == null || historicoPorId.isEmpty()){
            return null;
        }

        return historicoPorId.get(historicoPorId.size() - 1).getStatus();
    }
}
