package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Receita;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IReceitasRepository;

@Repository
public class ReceitaJPA implements IReceitasRepository {

    private final ReceitaBDRepository receitaBDRepository;

    public ReceitaJPA(ReceitaBDRepository receitaBDRepository) {
        this.receitaBDRepository = receitaBDRepository;
    }

    @Override
    public Receita recuperaReceita(long id) {
        return receitaBDRepository.findById(id)
                .map(ReceitaBD::paraDominio)
                .orElse(null);
    }

    @Override
    public void salvar(Receita receita) {
        ReceitaBD espelho = receitaParaReceitaBD(receita);

        receitaBDRepository.save(espelho);
    }

    private ReceitaBD receitaParaReceitaBD(Receita r) {
        if (r == null) {
            return null;
        }

        List<IngredienteBD> ingredientes = new LinkedList();

        for (Ingrediente in : r.getIngredientes()) {
            ingredientes.add(new IngredienteBD(in.getId(), in.getDescricao()));
        }

        return new ReceitaBD(r.getId(), r.getTitulo(), ingredientes);
    }
}
