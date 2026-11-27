package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "clientes")
//nome pra bater com o insert do data.sql ja
public class ClienteBD {
    @Id
    private String cpf;
    private String nome;
    private String celular;
    private String endereco;
    @Column(unique = true)
    private String email;
    private String senha;

    //preciso ter um construtor vazio
    public ClienteBD() {

    }

    public ClienteBD(String cpf, String nome, String celular, String endereco, String email, String senha) {
        this.cpf = cpf;
        this.nome = nome;
        this.celular = celular;
        this.endereco = endereco;
        this.email = email;
        this.senha = senha;
    }

    public ClienteBD(String cpf, String nome, String celular, String endereco, String email) {
        this(cpf, nome, celular, endereco, email, null);
    }

    public String getCpf() { return cpf; }
    public String getNome() { return nome; }
    public String getCelular() { return celular; }
    public String getEndereco() { return endereco; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }
}
