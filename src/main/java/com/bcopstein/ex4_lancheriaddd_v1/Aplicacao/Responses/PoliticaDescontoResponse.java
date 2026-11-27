package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses;

import java.util.LinkedList;
import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService.IPoliticaDesconto;

public class PoliticaDescontoResponse {
    private List<IPoliticaDesconto> listaPoliticas;
    private String idPoliticaSelecionada;

    public PoliticaDescontoResponse(String idPoliticaSelecionada) {
        listaPoliticas = new LinkedList<>();
        this.idPoliticaSelecionada = idPoliticaSelecionada;
    }

    public PoliticaDescontoResponse(String idPoliticaSelecionada, IPoliticaDesconto politica) {
        listaPoliticas = new LinkedList<>();
        listaPoliticas.add(politica);
        this.idPoliticaSelecionada = idPoliticaSelecionada;
    }

    public void adicionaTodas(List<IPoliticaDesconto> todasPoliticas) {
        for (IPoliticaDesconto politica : todasPoliticas) {
            listaPoliticas.add(politica);
        }
    }

    //retorna nome, id e descricao de cada politica pra lista-las no endpoint
    public List<String> getPoliticas() {
        List<String> politicas = new LinkedList<>();

        politicas.add("Política selecionada: "+idPoliticaSelecionada);
        for (IPoliticaDesconto pol : listaPoliticas) {
            politicas.add(pol.toString());
        }

        return politicas;
    }
}
