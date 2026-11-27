package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.repository.query.Param;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia.PedidoBD;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

public interface IPedidoRepository {

    public List<Pedido> pedidosCliente(String cpf);

    public long salvar(Pedido pedido);

    public Pedido recuperaPorId(long id);

    int contaPedidosRecentes(@Param("cpf") String cpf, @Param("dataLimite") LocalDateTime dataLimite);

}
