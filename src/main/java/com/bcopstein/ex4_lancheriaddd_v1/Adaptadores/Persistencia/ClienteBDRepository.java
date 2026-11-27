package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;


public interface ClienteBDRepository extends JpaRepository<ClienteBD, String>  {


}
