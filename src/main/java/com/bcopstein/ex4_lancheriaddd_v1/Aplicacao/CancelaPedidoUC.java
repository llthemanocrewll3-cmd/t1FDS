package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PagamentoService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PedidoService;

@Component 
public class CancelaPedidoUC {
    private PagamentoService pagamentoService;
    private PedidoService pedidoService;

    public CancelaPedidoUC(PagamentoService pagamentoService, PedidoService pedidoService){
        this.pagamentoService = pagamentoService;
        this.pedidoService = pedidoService;
    }

    public void run(long pedidoID){
        Pedido pedidoPeloId = pedidoService.recuperaPorId(pedidoID);

        if (pedidoPeloId == null){
            throw new IllegalArgumentException("Pedido nao encontrado");
        }

        pagamentoService.cancelaPedido(pedidoPeloId);
    }
}
