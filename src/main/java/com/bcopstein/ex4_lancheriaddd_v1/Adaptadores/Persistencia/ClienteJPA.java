package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import org.springframework.stereotype.Repository;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IClienteRepository;

@Repository
public class ClienteJPA implements IClienteRepository {

    private ClienteBDRepository repository;

    public ClienteJPA(ClienteBDRepository clienteRepositoryJPA) {
        this.repository = clienteRepositoryJPA;
    }

    public Cliente clienteBDparaCliente(ClienteBD cli) {
        if (cli == null) {
            return null;
        }

        return new Cliente(cli.getCpf(), cli.getNome(), cli.getCelular(), cli.getEndereco(), cli.getEmail(), cli.getSenha());
    }

    public ClienteBD clienteParaClienteBD(Cliente cli) {
        if (cli == null) {
            return null;
        }

        return new ClienteBD(
            cli.getCpf(),
            cli.getNome(),
            cli.getCelular(),
            cli.getEndereco(),
            cli.getEmail(),
            cli.getSenha()
        );
    }

    // os saves sao -> 1. passa pro tipo bd (ex cliente pra clienteBD) -> da save pelo repository
    @Override
    public void salvar(Cliente cliente) {
        ClienteBD espelho = clienteParaClienteBD(cliente);
        repository.save(espelho);
    }

    @Override
    public Cliente clientePorCPF(String cpf) {
        ClienteBD clienteBD = repository.findById(cpf).orElse(null);

        return clienteBDparaCliente(clienteBD);
    }

    @Override
    public Cliente clientePorEmail(String email) {
        ClienteBD clienteBD = repository.findByEmail(email).orElse(null);

        return clienteBDparaCliente(clienteBD);
    }

    @Override
    public boolean existePorCPF(String cpf) {
        return repository.existsById(cpf);
    }

    @Override
    public boolean existePorEmail(String email) {
        return repository.existsByEmail(email);
    }
}
