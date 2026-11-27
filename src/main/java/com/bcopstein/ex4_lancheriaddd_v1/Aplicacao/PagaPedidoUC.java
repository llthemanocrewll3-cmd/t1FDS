package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.CozinhaService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PagamentoService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PedidoService;

@Component 
public class PagaPedidoUC {
    private PagamentoService pagamentoService;
    private PedidoService pedidoService;
    private CozinhaService cozinhaService;

    public PagaPedidoUC(PagamentoService pagamentoService, PedidoService pedidoService, CozinhaService cozinhaService){
        this.pagamentoService = pagamentoService;
        this.pedidoService = pedidoService;
        this.cozinhaService = cozinhaService;
    }

    public void run(long pedidoID){
        Pedido pedidoPeloId = pedidoService.recuperaPorId(pedidoID);

        if (pedidoPeloId == null){
            throw new IllegalArgumentException("Pedido nao encontrado");
        }

        pagamentoService.pagaPedido(pedidoPeloId.getCliente(), pedidoPeloId);

        // O pagamento do pedido implica que o pedido seja encaminhado para a cozinha
        // Continuando o fluxo
        cozinhaService.chegadaDePedido(pedidoPeloId);
    }
}
