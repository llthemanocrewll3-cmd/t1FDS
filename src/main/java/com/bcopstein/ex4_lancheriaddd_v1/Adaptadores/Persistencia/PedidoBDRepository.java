package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IPedidoRepository;

import java.time.LocalDateTime;
import java.util.List;


public interface PedidoBDRepository extends JpaRepository<PedidoBD, Long>{

    //pra achar os pedidos do cliente
    List<PedidoBD> findByClienteCpf(String cpf);

    //com esse eu nao preciso trazer na memoria todos os pedidos para contar
    @Query("SELECT COUNT(p) FROM PedidoBD p WHERE p.cliente.cpf = :cpf AND p.dataHoraPagamento >= :dataLimite")
    int contaPedidosRecentes(@Param("cpf") String cpf, @Param("dataLimite") LocalDateTime dataLimite);




}
