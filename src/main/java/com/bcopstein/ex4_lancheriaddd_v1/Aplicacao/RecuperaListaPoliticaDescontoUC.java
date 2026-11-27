package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.CardapioResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.PoliticaDescontoResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService.IPoliticaDesconto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService.PoliticaDescontoService;

@Component
public class RecuperaListaPoliticaDescontoUC {

    private final PoliticaDescontoService politicaDescontoService;

    @Autowired
    public RecuperaListaPoliticaDescontoUC(PoliticaDescontoService politicaDescontoService) {
        this.politicaDescontoService = politicaDescontoService;
    }

    //parte copiada do RecuperaarCardapioUC
    public List<String> run(){

        return politicaDescontoService.retornaTodosDescontos();

    }


}
