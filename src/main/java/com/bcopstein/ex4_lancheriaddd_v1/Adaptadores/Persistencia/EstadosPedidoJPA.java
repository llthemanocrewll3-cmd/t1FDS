package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.EstadosPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IHistoricoEstadosPedidoRepository;

@Repository 
public class EstadosPedidoJPA implements IHistoricoEstadosPedidoRepository{
    private final EstadosPedidoBDRepository estadosPedidoBDRepository;
    private final PedidoBDRepository pedidoBDRepository;

    public EstadosPedidoJPA(EstadosPedidoBDRepository estadosPedidoBDRepository,
                            PedidoBDRepository pedidoBDRepository
    ){
        this.estadosPedidoBDRepository = estadosPedidoBDRepository;
        this.pedidoBDRepository = pedidoBDRepository;
    }

    @Override
    public void salvar(EstadosPedido estadosPedido) {
        PedidoBD pedidoDoBanco = pedidoBDRepository.findById(estadosPedido.getPedidoId()).orElse(null);

        if (pedidoDoBanco == null){
            throw new IllegalArgumentException("Pedido não encontrado");
        }

        EstadosPedidoBD paraBanco = new EstadosPedidoBD(pedidoDoBanco, estadosPedido.getStatus(), estadosPedido.getTempoMudanca());
        estadosPedidoBDRepository.save(paraBanco);
    }

    @Override
    public List<EstadosPedido> historicoPorId(long pedidoId) {
        List<EstadosPedidoBD> listaDoBanco = estadosPedidoBDRepository.findAll();

        List<EstadosPedido> historico = listaDoBanco.stream().
        filter(h -> h.getPedidoId() == pedidoId)
        .map(h -> new EstadosPedido(h.getPedidoId(), h.getStatus(), h.getTempoMudanca())).toList();

        return historico;
    }

    @Override
    public List<EstadosPedido> buscaTodos() {
        List<EstadosPedidoBD> listaDoBanco = estadosPedidoBDRepository.findAll();
        
        return listaDoBanco.stream() 
        .map(h -> new EstadosPedido(h.getPedidoId(), h.getStatus(), h.getTempoMudanca())).toList();
    }
    
}
