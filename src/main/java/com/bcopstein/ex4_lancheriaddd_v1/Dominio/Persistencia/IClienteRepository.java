package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia;

import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

public interface IClienteRepository {
    public void salvar(Cliente cliente);
    public Cliente clientePorCPF(String cpf);
    public Cliente clientePorEmail(String email);
    public boolean existePorCPF(String cpf);
    public boolean existePorEmail(String email);
}
