package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.CadastraClienteUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.CadastraClienteUC.CadastraClienteDTO;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final CadastraClienteUC cadastraClienteUC;

    public ClienteController(CadastraClienteUC cadastraClienteUC) {
        this.cadastraClienteUC = cadastraClienteUC;
    }

    @GetMapping("")
    @CrossOrigin("*")
    public String boasVindas() {
        return "Central de Clientes: Para cadastrar cliente envie POST para /clientes ou /clientes/cadastrar";
    }

    /*
    Exemplo de JSON para cadastro de cliente:
    {
        "cpf": "12345678900",
        "nome": "Fulano da Silva",
        "celular": "51988887777",
        "endereco": "Rua Exemplo, 123",
        "email": "fulano@email.com",
        "senha": "minhasenhaforte"
    }
    */
    @PostMapping("/cadastrar")
    @CrossOrigin("*")
    public ResponseEntity<?> cadastrarCliente(@RequestBody CadastraClienteDTO dto) {
        try {
            var response = cadastraClienteUC.run(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro interno ao cadastrar cliente: " + e.getMessage());
        }
    }

    @PostMapping("")
    @CrossOrigin("*")
    public ResponseEntity<?> cadastrarClientePadrao(@RequestBody CadastraClienteDTO dto) {
        return cadastrarCliente(dto);
    }
}
