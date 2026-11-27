package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia;

import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;

public interface IProdutoRepository {
    public void salvar(Produto produto);
    Produto recuperaProdutoPorid(long id);
    List<Produto> recuperaProdutosCardapio(long id);
}
