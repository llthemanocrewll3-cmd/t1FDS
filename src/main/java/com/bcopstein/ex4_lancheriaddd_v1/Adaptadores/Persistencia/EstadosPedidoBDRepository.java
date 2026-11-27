package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface EstadosPedidoBDRepository extends JpaRepository<EstadosPedidoBD, Long>{
    
}
