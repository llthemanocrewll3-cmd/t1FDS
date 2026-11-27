package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao;

import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.DefinePoliticaUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperaListaCardapiosUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperaListaPoliticaDescontoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.PoliticaDescontoResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService.IPoliticaDesconto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService.PoliticaDescontoService;

@RestController
@RequestMapping("/politicas")
public class ControllerPoliticas {



    RecuperaListaPoliticaDescontoUC recuperaListaPoliticasDescontoUC;

    DefinePoliticaUC definePoliticaUC;

    public ControllerPoliticas( RecuperaListaPoliticaDescontoUC recuperaListaPoliticaDescontoUC, DefinePoliticaUC definePoliticaUC) {
        this.recuperaListaPoliticasDescontoUC = recuperaListaPoliticaDescontoUC;
        this.definePoliticaUC = definePoliticaUC;
    }

    @GetMapping("")
    @CrossOrigin("*")
    public String welcomeMessage() {
        return "/definePolitica/{id} \n /listaPoliticas";
    }

    @GetMapping("/definePolitica/{id}")
    @CrossOrigin("*")
    public boolean definePolitica(@PathVariable(value="id") String id){
        return definePoliticaUC.run(id);
    }

    @GetMapping("/listaPoliticas")
    @CrossOrigin("*")
    public List<String> listaPoliticas(){
        return recuperaListaPoliticasDescontoUC.run();

    }
}
