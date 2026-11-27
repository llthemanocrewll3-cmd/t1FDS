package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia;

import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.EstadosPedido;

public interface IHistoricoEstadosPedidoRepository {
    void salvar(EstadosPedido estadosPedido);
    List<EstadosPedido> historicoPorId(long pedidoId);
    List<EstadosPedido> buscaTodos();
}
