package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IClienteRepository;

@Component
public class CadastraClienteUC {
    private final IClienteRepository clienteRepository;

    public CadastraClienteUC(IClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public record CadastraClienteDTO(
        String cpf,
        String nome,
        String celular,
        String endereco,
        String email,
        String senha
    ) {}

    public record ClienteResponseDTO(
        String cpf,
        String nome,
        String celular,
        String endereco,
        String email
    ) {}

    public ClienteResponseDTO run(CadastraClienteDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Dados do cliente não informados.");
        }
        if (dto.cpf() == null || dto.cpf().trim().isEmpty()) {
            throw new IllegalArgumentException("CPF é obrigatório.");
        }
        if (dto.nome() == null || dto.nome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        if (dto.celular() == null || dto.celular().trim().isEmpty()) {
            throw new IllegalArgumentException("Celular/telefone é obrigatório.");
        }
        if (dto.endereco() == null || dto.endereco().trim().isEmpty()) {
            throw new IllegalArgumentException("Endereço é obrigatório.");
        }
        if (dto.email() == null || dto.email().trim().isEmpty()) {
            throw new IllegalArgumentException("E-mail (usuário) é obrigatório.");
        }
        if (dto.senha() == null || dto.senha().trim().isEmpty()) {
            throw new IllegalArgumentException("Senha é obrigatória.");
        }

        String cpfLimpo = dto.cpf().trim();
        String emailLimpo = dto.email().trim().toLowerCase();

        if (clienteRepository.existePorCPF(cpfLimpo)) {
            throw new IllegalArgumentException("Cliente já cadastrado com o CPF informado: " + cpfLimpo);
        }

        if (clienteRepository.existePorEmail(emailLimpo)) {
            throw new IllegalArgumentException("Cliente já cadastrado com o e-mail informado: " + emailLimpo);
        }

        Cliente novoCliente = new Cliente(
            cpfLimpo,
            dto.nome().trim(),
            dto.celular().trim(),
            dto.endereco().trim(),
            emailLimpo,
            dto.senha()
        );

        clienteRepository.salvar(novoCliente);

        return new ClienteResponseDTO(
            novoCliente.getCpf(),
            novoCliente.getNome(),
            novoCliente.getCelular(),
            novoCliente.getEndereco(),
            novoCliente.getEmail()
        );
    }
}
