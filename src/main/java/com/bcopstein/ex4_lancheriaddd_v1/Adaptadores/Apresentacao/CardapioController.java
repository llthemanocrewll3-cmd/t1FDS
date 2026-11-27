package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.CabecalhoCardapioPresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.CardapioPresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.DefinirCardapioCorrenteUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperaListaCardapiosUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperarCardapioCorrenteUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperarCardapioUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.CardapioResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

@RestController
@RequestMapping("/cardapio")
public class CardapioController {
    private RecuperarCardapioUC recuperaCardapioUC;
    private RecuperaListaCardapiosUC recuperaListaCardapioUC;
    private DefinirCardapioCorrenteUC definirCardapioCorrenteUC;
    private RecuperarCardapioCorrenteUC recuperaCardapioCorrenteUC;

    public CardapioController(RecuperarCardapioUC recuperaCardapioUC,
                              RecuperaListaCardapiosUC recuperaListaCardapioUC,
                              DefinirCardapioCorrenteUC definirCardapioCorrenteUC, RecuperarCardapioCorrenteUC recuperaCardapioCorrenteUC) {
        this.recuperaCardapioUC = recuperaCardapioUC;
        this.recuperaListaCardapioUC = recuperaListaCardapioUC;
        this.definirCardapioCorrenteUC = definirCardapioCorrenteUC;
        this.recuperaCardapioCorrenteUC = recuperaCardapioCorrenteUC;
    }

    @GetMapping("")
    @CrossOrigin("*")
    public String welcomeMessage() {
        return "/corrente \n /definirCorrente/{id} \n /{id} \n /lista ";
    }

    @GetMapping("/corrente")
    @CrossOrigin("*")
    public ResponseEntity<?> recuperaCardapioCorrente(){
        CardapioResponse cardapioResponse = recuperaCardapioCorrenteUC.run();
        if (cardapioResponse == null || cardapioResponse.getCardapio() == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Nenhum cardápio corrente encontrado no banco.");

        }
        return ResponseEntity.ok(montaCardapioPresenter(cardapioResponse));
    }

    @GetMapping("/definirCorrente/{id}")
    @CrossOrigin("*")
    public String definirCardapioCorrente(@PathVariable(value="id") long id){
        return definirCardapioCorrenteUC.run(id);

    }

    @GetMapping("/{id}")
    @CrossOrigin("*")
    public CardapioPresenter recuperaCardapio(@PathVariable(value="id") long id){
        CardapioResponse cardapioResponse = recuperaCardapioUC.run(id);
        return montaCardapioPresenter(cardapioResponse);
    }

    @GetMapping("/lista")
    @CrossOrigin("*")
    public List<CabecalhoCardapioPresenter> recuperaListaCardapios(){
        List<CabecalhoCardapioPresenter> lstCardapios =
            recuperaListaCardapioUC.run().cabecalhos().stream()
            .map(cabCar -> new CabecalhoCardapioPresenter(cabCar.id(), cabCar.titulo()))
            .toList();
        return lstCardapios;
    }

    private CardapioPresenter montaCardapioPresenter(CardapioResponse cardapioResponse) {
        Set<Long> conjIdSugestoes = new HashSet<>(cardapioResponse.getSugestoesDoChef().stream()
            .map(produto -> produto.getId())
            .toList());
        CardapioPresenter cardapioPresenter = new CardapioPresenter(cardapioResponse.getCardapio().getCabecalhoCardapio().titulo());
        for(Produto produto : cardapioResponse.getCardapio().getProdutos()){
            boolean sugestao = conjIdSugestoes.contains(produto.getId());
            cardapioPresenter.insereItem(produto.getId(), produto.getDescricao(), produto.getPreco(), sugestao);
        }
        return cardapioPresenter;
    }
}
