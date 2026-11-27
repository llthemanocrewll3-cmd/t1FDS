package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

public interface IPagamentoService {
    void pagaPedido(Cliente cliente, Pedido pedido);
    void cancelaPedido(Pedido pedido);
}
