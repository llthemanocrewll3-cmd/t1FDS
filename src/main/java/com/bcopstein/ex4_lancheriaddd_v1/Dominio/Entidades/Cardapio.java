package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades;

import java.util.List;

public class Cardapio {
    private CabecalhoCardapio cabecalhoCardapio;
    private List<Produto> produtos;
    private List<Produto> sugestoesDoChef;

    public Cardapio(CabecalhoCardapio cabecalhoCardapio, List<Produto> produtos, List<Produto> sugestoesDoChef) {
        this.cabecalhoCardapio = cabecalhoCardapio;
        this.produtos = produtos;
        this.sugestoesDoChef = sugestoesDoChef;
    }
    public CabecalhoCardapio getCabecalhoCardapio(){ return cabecalhoCardapio; }
    public List<Produto> getProdutos() { return produtos; }
    public List<Produto> getSugestoesDoChef() { return sugestoesDoChef; }

    public void setProdutos(List<Produto> produtos){this.produtos = produtos;}

}
