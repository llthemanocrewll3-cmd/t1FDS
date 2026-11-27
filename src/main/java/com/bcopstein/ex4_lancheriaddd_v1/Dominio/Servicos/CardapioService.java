package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia.ConfiguracaoBDRepository;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.CabecalhoCardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.ICardapioRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IConfiguracao;

@Service
public class CardapioService {
    private ICardapioRepository cardapioRepository;
    private IConfiguracao configuracao;

    @Autowired
    public CardapioService(ICardapioRepository cardapioRepository, IConfiguracao configuracao){
        this.cardapioRepository = cardapioRepository;
        this.configuracao = configuracao;
    }

    public Cardapio recuperaCardapio(long Id){
        return cardapioRepository.recuperaPorId(Id);
    }

    public List<CabecalhoCardapio> recuperaListaDeCardapios(){
        return cardapioRepository.cardapiosDisponiveis();
    }

    public List<Produto> recuperaSugestoesDoChef(){
        return cardapioRepository.indicacoesDoChef();
    }

    public boolean defineCardapioCorrente(long idCardapio) {
        return cardapioRepository.defineCardapioCorrente(idCardapio);
    }
}
