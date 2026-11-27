package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IClienteRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IPedidoRepository;

import org.springframework.stereotype.Component;

//component pra gerenciar o autowired
@Component
public class PoliticaDescontoFidelidade implements IPoliticaDesconto {


    private static IPedidoRepository pedidoRepository;
    private String id = "7_OFF3Pedidos";

    public PoliticaDescontoFidelidade() {

    }

    //se por no construtor vai ter que mudar muita coisa no factory
    @Autowired
    public void setPedidoRepository(IPedidoRepository pedidoRepository) {
        PoliticaDescontoFidelidade.pedidoRepository = pedidoRepository;
    }

    public String getId() {
        return this.id;
    };

    public String toString() {
        return "Política: " + id + "- Descrição: Desconto de 7% para clientes com mais de três pedidos nos últimos 20 dias";
    }

    public double calculaDesconto(Cliente cliente, Pedido pedido) {
        double custoBase = pedido.getValor();

        int nPedidosUltimosVinteDias = pedidoRepository.contaPedidosRecentes(cliente.getCpf(), LocalDateTime.now().minusDays(20));

        return  (nPedidosUltimosVinteDias > 3) ? custoBase * 0.07 : 0d;
    };

}
