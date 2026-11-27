package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia;

import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.CabecalhoCardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cardapio;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

public interface ICardapioRepository {

    Cardapio recuperaPorId(long id);

    List<CabecalhoCardapio> cardapiosDisponiveis();

    List<Produto> indicacoesDoChef();

    public void salvar(Cardapio cardapio);

    public boolean defineCardapioCorrente(long idCardapio);

}
