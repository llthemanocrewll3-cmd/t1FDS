package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.EstadosPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido.Status;

@Service 
public class PagamentoService implements IPagamentoService{

    private HistoricoEstadosPedidoService historicoEstadosPedidoService;
    private PedidoService pedidoService;

    public PagamentoService(HistoricoEstadosPedidoService historicoEstadosPedidoService,
                            PedidoService pedidoService
    ){
        this.historicoEstadosPedidoService = historicoEstadosPedidoService;
        this.pedidoService = pedidoService;
    }

    @Override
    public void pagaPedido(Cliente cliente, Pedido pedido) {
        if (pedido.getStatus() != Status.APROVADO){
            throw new IllegalStateException("Pedido nao foi aprovado");
        }

        pedidoService.calculaCustoFinal(cliente, pedido);
        pedido.setStatus(Status.PAGO);

        pedidoService.adicionaPedido(pedido);

        historicoEstadosPedidoService.salvar(new EstadosPedido(pedido.getId(), pedido.getStatus(), LocalDateTime.now()));
    }

    @Override
    public void cancelaPedido(Pedido pedido) {

        // Pedido pago nao e cancelado
        if (pedido.getStatus() == Status.PAGO){
            throw new IllegalStateException("Pedido ja esta pago e nao pode ser cancelado");
        }
        else if (pedido.getStatus() != Status.APROVADO){
            throw new IllegalStateException("Pedido nao foi aprovado");
        }

        pedido.setStatus(Status.CANCELADO);

        pedidoService.adicionaPedido(pedido);

        historicoEstadosPedidoService.salvar(new EstadosPedido(pedido.getId(), pedido.getStatus(), LocalDateTime.now()));
    }
    
}
