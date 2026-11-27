package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.EstadosPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IHistoricoEstadosPedidoRepository;

@Service 
public class HistoricoEstadosPedidoService {
    private IHistoricoEstadosPedidoRepository historicoEstadosPedidoRepository;

    public HistoricoEstadosPedidoService(IHistoricoEstadosPedidoRepository historicoEstadosPedidoRepository){
        this.historicoEstadosPedidoRepository = historicoEstadosPedidoRepository;
    }

    public void salvar(EstadosPedido estadosPedido){
        historicoEstadosPedidoRepository.salvar(estadosPedido);
    }

    public List<EstadosPedido> buscaTodos(){
        return historicoEstadosPedidoRepository.buscaTodos();
    }

    public List<EstadosPedido> recuperaPeloId(long pedidoId){
        return historicoEstadosPedidoRepository.historicoPorId(pedidoId);
    }
}
