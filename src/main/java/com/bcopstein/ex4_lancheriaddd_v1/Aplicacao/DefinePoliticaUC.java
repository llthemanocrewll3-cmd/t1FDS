package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService.PoliticaDescontoService;

@Component
public class DefinePoliticaUC {
    private final PoliticaDescontoService politicaDescontoService;

    public DefinePoliticaUC(PoliticaDescontoService politicaDescontoService) {
        this.politicaDescontoService = politicaDescontoService;
    }

    public boolean run(String nome) {

        return politicaDescontoService.selecionaPolitica(nome);

    }

}
