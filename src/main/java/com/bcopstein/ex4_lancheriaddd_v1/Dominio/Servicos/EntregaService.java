package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.EstadosPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido.Status;

@Service 
public class EntregaService implements IEntregaService{
    private HistoricoEstadosPedidoService historicoEstadosPedidoService;
    private PedidoService pedidoService;

    // Pedidos que estao prontos entram na fila para entrega
    private Queue<Pedido> prontosParaEntrega;

    // Pode carregar ate 6 pedidos simultaneamente para transporte
    private List<Pedido> emTransporte;

    private ScheduledExecutorService scheduler;

    public EntregaService(HistoricoEstadosPedidoService historicoEstadosPedidoService,
                          PedidoService pedidoService
    ){
        this.historicoEstadosPedidoService = historicoEstadosPedidoService;
        this.pedidoService = pedidoService;
        prontosParaEntrega = new LinkedList<>();
        emTransporte = new ArrayList<>();
        scheduler = Executors.newSingleThreadScheduledExecutor();
    }

    // Chegada de pedidos que entram na fila de entrega
    // e monta a viagem
    @Override
    public synchronized void chegada(Pedido pedido) {
        prontosParaEntrega.add(pedido);

        if (emTransporte.isEmpty()){
            montaViagem();
        }
    }

    // Carrega ate 6 pedidos na bagagem de transporte

    // Tempo de viagem de 10 segundos multiplicando o tamanho da bagagem
    // e scheduler para chamar pedido entregue apos o tempoDeViagem
    private void montaViagem() {
        while (!prontosParaEntrega.isEmpty() && emTransporte.size() < 6){
            colocaParaTransporte(prontosParaEntrega.poll());
        } 

        long tempoDeViagem = 10 * emTransporte.size();

        scheduler.schedule(() -> finalizaViagem(), tempoDeViagem, TimeUnit.SECONDS);
    }

    // O pedido leva status de transporte e entra na bagagem para ser transportado
    private void colocaParaTransporte(Pedido pedido) {
        pedido.setStatus(Status.TRANSPORTE);

        pedidoService.adicionaPedido(pedido);

        historicoEstadosPedidoService.salvar(new EstadosPedido(pedido.getId(), pedido.getStatus(), LocalDateTime.now())); 

        emTransporte.add(pedido);
    }
    
    // Altera status do pedido como entregue
    private void pedidoEntregue(Pedido pedido) {
        pedido.setStatus(Status.ENTREGUE);

        pedidoService.adicionaPedido(pedido);

        historicoEstadosPedidoService.salvar(new EstadosPedido(pedido.getId(), pedido.getStatus(), LocalDateTime.now()));
    }

    // Para cada pedido, coloca como entregue depois de terminar o scheduler
    // Continua fluxo enquanto ainda chegarem pedidos prontos
    private synchronized void finalizaViagem(){
        for (Pedido p : emTransporte){
            pedidoEntregue(p);
        }

        emTransporte.clear();

        if (!prontosParaEntrega.isEmpty()){
            montaViagem();
        }
    }
}
