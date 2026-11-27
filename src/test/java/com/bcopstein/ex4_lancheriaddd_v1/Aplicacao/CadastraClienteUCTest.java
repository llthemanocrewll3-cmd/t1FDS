package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.CadastraClienteUC.CadastraClienteDTO;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.CadastraClienteUC.ClienteResponseDTO;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IClienteRepository;

/*
 * CASOS DE TESTE - CadastraClienteUC (UC11: Cadastrar um usuário)
 *
 * CT1  Cadastro com todos os dados válidos e inéditos -> Sucesso, cliente salvo e DTO retornado
 * CT2  Tentativa de cadastro com DTO nulo              -> IllegalArgumentException
 * CT3  Tentativa de cadastro com CPF nulo ou vazio    -> IllegalArgumentException
 * CT4  Tentativa de cadastro com Nome nulo ou vazio   -> IllegalArgumentException
 * CT5  Tentativa de cadastro com Celular nulo ou vazio -> IllegalArgumentException
 * CT6  Tentativa de cadastro com Endereço nulo ou vazio -> IllegalArgumentException
 * CT7  Tentativa de cadastro com Email nulo ou vazio  -> IllegalArgumentException
 * CT8  Tentativa de cadastro com Senha nula ou vazia  -> IllegalArgumentException
 * CT9  Tentativa de cadastro com CPF já existente     -> IllegalArgumentException
 * CT10 Tentativa de cadastro com Email já existente   -> IllegalArgumentException
 */
class CadastraClienteUCTest {

    private IClienteRepository fakeRepository;
    private CadastraClienteUC cadastraClienteUC;

    // Repositório fake em memória para isolamento do teste unitário
    static class FakeClienteRepository implements IClienteRepository {
        private final Map<String, Cliente> porCpf = new HashMap<>();
        private final Map<String, Cliente> porEmail = new HashMap<>();

        @Override
        public void salvar(Cliente cliente) {
            porCpf.put(cliente.getCpf(), cliente);
            porEmail.put(cliente.getEmail().toLowerCase(), cliente);
        }

        @Override
        public Cliente clientePorCPF(String cpf) {
            return porCpf.get(cpf);
        }

        @Override
        public Cliente clientePorEmail(String email) {
            return porEmail.get(email.toLowerCase());
        }

        @Override
        public boolean existePorCPF(String cpf) {
            return porCpf.containsKey(cpf);
        }

        @Override
        public boolean existePorEmail(String email) {
            return porEmail.containsKey(email.toLowerCase());
        }
    }

    @BeforeEach
    void setUp() {
        fakeRepository = new FakeClienteRepository();
        cadastraClienteUC = new CadastraClienteUC(fakeRepository);
    }

    @Test
    void ct1_cadastroComSucesso() {
        CadastraClienteDTO dto = new CadastraClienteDTO(
            "12345678900",
            "Donald Pato",
            "51999998888",
            "Rua Disney, 10",
            "donald@disney.com",
            "pato123"
        );

        ClienteResponseDTO response = cadastraClienteUC.run(dto);

        assertNotNull(response);
        assertEquals("12345678900", response.cpf());
        assertEquals("Donald Pato", response.nome());
        assertEquals("51999998888", response.celular());
        assertEquals("Rua Disney, 10", response.endereco());
        assertEquals("donald@disney.com", response.email());

        // Confirma que foi persistido no repositório
        Cliente salvo = fakeRepository.clientePorCPF("12345678900");
        assertNotNull(salvo);
        assertEquals("pato123", salvo.getSenha());
    }

    @Test
    void ct2_dtoNulo() {
        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(null));
    }

    @Test
    void ct3_cpfNuloOuVazio() {
        CadastraClienteDTO dtoCpfNulo = new CadastraClienteDTO(null, "Nome", "123", "End", "email@teste.com", "pass");
        CadastraClienteDTO dtoCpfVazio = new CadastraClienteDTO("   ", "Nome", "123", "End", "email@teste.com", "pass");

        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoCpfNulo));
        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoCpfVazio));
    }

    @Test
    void ct4_nomeNuloOuVazio() {
        CadastraClienteDTO dtoNomeNulo = new CadastraClienteDTO("123", null, "123", "End", "email@teste.com", "pass");
        CadastraClienteDTO dtoNomeVazio = new CadastraClienteDTO("123", "  ", "123", "End", "email@teste.com", "pass");

        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoNomeNulo));
        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoNomeVazio));
    }

    @Test
    void ct5_celularNuloOuVazio() {
        CadastraClienteDTO dtoCelNulo = new CadastraClienteDTO("123", "Nome", null, "End", "email@teste.com", "pass");
        CadastraClienteDTO dtoCelVazio = new CadastraClienteDTO("123", "Nome", "", "End", "email@teste.com", "pass");

        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoCelNulo));
        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoCelVazio));
    }

    @Test
    void ct6_enderecoNuloOuVazio() {
        CadastraClienteDTO dtoEndNulo = new CadastraClienteDTO("123", "Nome", "123", null, "email@teste.com", "pass");
        CadastraClienteDTO dtoEndVazio = new CadastraClienteDTO("123", "Nome", "123", "  ", "email@teste.com", "pass");

        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoEndNulo));
        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoEndVazio));
    }

    @Test
    void ct7_emailNuloOuVazio() {
        CadastraClienteDTO dtoEmailNulo = new CadastraClienteDTO("123", "Nome", "123", "End", null, "pass");
        CadastraClienteDTO dtoEmailVazio = new CadastraClienteDTO("123", "Nome", "123", "End", " ", "pass");

        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoEmailNulo));
        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoEmailVazio));
    }

    @Test
    void ct8_senhaNulaOuVazia() {
        CadastraClienteDTO dtoSenhaNula = new CadastraClienteDTO("123", "Nome", "123", "End", "email@teste.com", null);
        CadastraClienteDTO dtoSenhaVazia = new CadastraClienteDTO("123", "Nome", "123", "End", "email@teste.com", "  ");

        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoSenhaNula));
        assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dtoSenhaVazia));
    }

    @Test
    void ct9_cpfJaExistente() {
        fakeRepository.salvar(new Cliente("12345678900", "Existente", "519999", "Rua X", "outro@teste.com", "123"));

        CadastraClienteDTO dto = new CadastraClienteDTO(
            "12345678900",
            "Novo",
            "518888",
            "Rua Y",
            "novo@teste.com",
            "pass"
        );

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dto));
        assertTrue(ex.getMessage().contains("CPF informado"));
    }

    @Test
    void ct10_emailJaExistente() {
        fakeRepository.salvar(new Cliente("98765432100", "Existente", "519999", "Rua X", "mesmo@teste.com", "123"));

        CadastraClienteDTO dto = new CadastraClienteDTO(
            "11122233344",
            "Novo",
            "518888",
            "Rua Y",
            "mesmo@teste.com",
            "pass"
        );

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> cadastraClienteUC.run(dto));
        assertTrue(ex.getMessage().contains("e-mail informado"));
    }
}
