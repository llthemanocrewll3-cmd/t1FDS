package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

import org.hibernate.mapping.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.CardapioResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Receita;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.CardapioService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PedidoService;

@Component
public class RecuperarCardapioUC {
    private CardapioService cardapioService;
    private PedidoService pedidoService;

    @Autowired
    public RecuperarCardapioUC(CardapioService cardapioService, PedidoService pedidoService){
        this.cardapioService = cardapioService;
        this.pedidoService = pedidoService;
    }

    public CardapioResponse run(long idCardapio){
        Cardapio cardapio = cardapioService.recuperaCardapio(idCardapio);
        List<Produto> sugestoes = cardapioService.recuperaSugestoesDoChef();

        HashSet<Produto> faltantes = new HashSet<>(pedidoService.calculaProdutosIndisponiveis(cardapio.getProdutos()));
        if (faltantes.isEmpty()) {
            return new CardapioResponse(cardapio,sugestoes);
        }
        List<Produto> produtosComAviso = new LinkedList<>();

        for (Produto p : cardapio.getProdutos()) {
            if (faltantes.contains(p)) {
                Produto produtoComAviso = new Produto(p.getId(), p.getDescricao() + " -- indisponível no momento.", p.getReceita(), p.getPreco());
                produtosComAviso.add(produtoComAviso);
            } else {
                produtosComAviso.add(p);
            }

        }


        Cardapio cardapioCopia = new Cardapio(cardapio.getCabecalhoCardapio(), produtosComAviso, sugestoes);
        return new CardapioResponse(cardapioCopia,sugestoes);
    }
}
