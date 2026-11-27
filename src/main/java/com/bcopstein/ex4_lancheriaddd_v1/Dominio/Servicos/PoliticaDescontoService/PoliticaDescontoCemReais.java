package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IClienteRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IPedidoRepository;

import org.springframework.stereotype.Service;


public class PoliticaDescontoCemReais implements IPoliticaDesconto {

    private String id = "10_OFFCem";

    public PoliticaDescontoCemReais() {

    }

    public String getId() {
        return this.id;
    };

    public String toString() {
        return "Política: " + id + "- Descrição: Desconto de 10% para pedidos com valor superior a 100";
    }

    public double calculaDesconto(Cliente cliente, Pedido pedido) {
        return (pedido.getValor() > 100) ? pedido.getValor()*0.1 : 0d;
    };

}
