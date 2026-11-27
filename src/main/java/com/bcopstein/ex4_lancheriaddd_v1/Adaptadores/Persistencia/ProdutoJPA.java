package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.stream.Collectors;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Produto;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IProdutoRepository;
import java.util.LinkedList;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;



@Repository
public class ProdutoJPA implements IProdutoRepository {

    private final ProdutoBDRepository produtoBDRepository;

    public ProdutoJPA(ProdutoBDRepository produtoBDRepository) {
        this.produtoBDRepository = produtoBDRepository;
    }

    @Override
    public List<Produto> recuperaProdutosCardapio(long cardapioId) {
        List<ProdutoBD> produtosBanco = produtoBDRepository.findAll();
        return produtosBanco.stream()
                .map(ProdutoBD::paraDominio)
                .collect(Collectors.toList());
    }

    @Override
    public Produto recuperaProdutoPorid(long id) {
        return produtoBDRepository.findById(id)
                .map(ProdutoBD::paraDominio)
                .orElse(null);
    }

    @Override
    public void salvar(Produto produto) {

        ProdutoBD espelho = produtoParaProdutoBD(produto);

        produtoBDRepository.save(espelho);
    }

    private ProdutoBD produtoParaProdutoBD(Produto p) {
        if (p == null) {
            return null;
        }

        ReceitaBD receitaBD = null;
        if (p.getReceita() != null) {
            //podia usar o do ReceitaJPA mas seria mais um bean para algo simples

            List<IngredienteBD> ingredientes = new LinkedList();

            for (Ingrediente in : (p.getReceita().getIngredientes())) {
                IngredienteBD ingredienteBD = new IngredienteBD(in.getId(), in.getDescricao());
                ingredientes.add(ingredienteBD);
            }
            receitaBD = new ReceitaBD(p.getReceita().getId(), p.getReceita().getTitulo(), ingredientes);
        }

        return new ProdutoBD(
            p.getId(),
            p.getDescricao(),
            receitaBD,
            p.getPreco()
        );
    }

}
