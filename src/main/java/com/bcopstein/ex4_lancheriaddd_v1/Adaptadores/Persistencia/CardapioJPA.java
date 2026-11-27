package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Objects;
import java.util.stream.Collectors;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.CabecalhoCardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.ICardapioRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IProdutoRepository;

@Repository
public class CardapioJPA implements ICardapioRepository {

    private final CardapioBDRepository cardapioBDRepository;
    private final IProdutoRepository produtoRepository;
    private final ConfiguracaoBDRepository configuracaoBDRepository;
    private final ConfiguracaoJPA configuracao;
    private final ProdutoBDRepository produtoBDRepository;

    public CardapioJPA(CardapioBDRepository cardapioBDRepository, IProdutoRepository produtoRepository, ConfiguracaoBDRepository configuracaoBDRepository, ProdutoBDRepository produtoBDRepository, ConfiguracaoJPA configuracao) {
        this.cardapioBDRepository = cardapioBDRepository;
        this.produtoRepository = produtoRepository;
        this.configuracaoBDRepository = configuracaoBDRepository;
        this.produtoBDRepository = produtoBDRepository;
        this.configuracao = configuracao;
    }

    @Override
    public Cardapio recuperaPorId(long id) {
        CardapioBD bd = cardapioBDRepository.findById(id).orElse(null);
        if (bd == null) {
            return null;
        }

        List<Produto> sugestoesDoChef = new LinkedList<>();

        for (Long produtoID : bd.getSugestoesDoChefIds()) {
            ProdutoBD produtoBD = produtoBDRepository.findById(produtoID).orElse(null);
            if (produtoBD != null) {
                Produto produtoNaoBD = produtoBD.paraDominio();
                sugestoesDoChef.add(produtoNaoBD);
            }
            Produto produtoNaoBD = produtoBD.paraDominio();
            sugestoesDoChef.add(produtoNaoBD);
        }

        CabecalhoCardapio cabecalho = new CabecalhoCardapio(bd.getId(), bd.getTitulo());
        Cardapio cardapio = new Cardapio(cabecalho, new LinkedList<>(), sugestoesDoChef);

        if (bd.getProdutoIds() != null) {
            List<Produto> produtos = bd.getProdutoIds().stream()
                    .map(produtoRepository::recuperaProdutoPorid)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            cardapio.setProdutos(produtos);
        }

        return cardapio;
    }

    @Override
    public void salvar(Cardapio cardapio) {
        CardapioBD espelho = cardapioParaCardapioBD(cardapio);
        cardapioBDRepository.save(espelho);
    }

    @Override
    public List<Produto> indicacoesDoChef() {
        List<Produto> sugestoesDoChef = new LinkedList<>();

        ConfiguracaoBD config = configuracaoBDRepository.findById("CONFIG_SISTEMA").orElse(null);

        long idCardapioCorrente = 1L;
        if (config != null && config.getCardapioCorrenteId() != null) {
            idCardapioCorrente = Long.parseLong(config.getCardapioCorrenteId()); //
        }

        CardapioBD cardapio = cardapioBDRepository.findById(idCardapioCorrente).orElse(null);

        for (Long produtoID : cardapio.getSugestoesDoChefIds()) {
            ProdutoBD produtoBD = produtoBDRepository.findById(produtoID).orElse(null);
            Produto produtoNaoBD = produtoBD.paraDominio();
            sugestoesDoChef.add(produtoNaoBD);
        }


        return sugestoesDoChef;
    }

    @Override
    public List<CabecalhoCardapio> cardapiosDisponiveis() {
        List<CardapioBD> todos = cardapioBDRepository.findAll();
        return todos.stream()
                .map(bd -> new CabecalhoCardapio(bd.getId(), bd.getTitulo()))
                .collect(Collectors.toList());
    }


    private CardapioBD cardapioParaCardapioBD(Cardapio c) {
        if (c == null) {
            return null;
        }


        List<Long> ids = new LinkedList<>();
        if (c.getProdutos() != null) {
            ids = c.getProdutos().stream()
                    .map(Produto::getId)
                    .collect(Collectors.toList());
        }

        List<Long> idsSugestoes = new LinkedList<>();
        if (c.getSugestoesDoChef() != null) {
            ids = c.getSugestoesDoChef().stream()
                    .map(Produto::getId)
                    .collect(Collectors.toList());
        }


        return new CardapioBD(c.getCabecalhoCardapio().id(), c.getCabecalhoCardapio().titulo(), ids, idsSugestoes);
    }

    @Override
    public boolean defineCardapioCorrente(long idCardapio) {
        CardapioBD cardapioBD = cardapioBDRepository.findById(idCardapio).orElse(null);

        if (cardapioBD == null)
            return false;

        configuracao.definirCardapioCorrenteId(String.valueOf(idCardapio));
        return true;

    }
}
