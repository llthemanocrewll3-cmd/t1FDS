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


public class PoliticaDescontoSextaFeira implements IPoliticaDesconto {

    private String id = "15_OFFSexta";

    public PoliticaDescontoSextaFeira() {

    }

    public String getId() {
        return this.id;
    };

    public String toString() {
        return "Política: " + id + "- Descrição: Desconto de 15% às sextas-feiras";
    }

    public double calculaDesconto(Cliente cliente, Pedido pedido) {
        double custoBase = pedido.getValor();

        LocalDateTime hoje = LocalDateTime.now();

        if (hoje.getDayOfWeek() == DayOfWeek.FRIDAY)
            return custoBase * 0.15;

        return  0d;
    };

}
