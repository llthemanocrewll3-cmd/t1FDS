package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.stream.Collectors;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IIngredientesRepository;

@Repository
public class IngredientesJPA implements IIngredientesRepository {

    private final IngredienteBDRepository ingredienteBDRepository;
    private final ReceitaBDRepository receitaBDRepository;


    public IngredientesJPA(IngredienteBDRepository ingredienteBDRepository, ReceitaBDRepository receitaBDRepository) {
        this.ingredienteBDRepository = ingredienteBDRepository;
        this.receitaBDRepository = receitaBDRepository;
    }

    @Override
    public List<Ingrediente> recuperaTodos() {
        List<IngredienteBD> todos = ingredienteBDRepository.findAll();
        return todos.stream()
                .map(IngredienteBD::paraDominio)
                .collect(Collectors.toList());
    }

    @Override
    public List<Ingrediente> recuperaIngredientesReceita(long id) {
        List<IngredienteBD> ingredientesBanco = ingredienteBDRepository.findAll();

        return ingredientesBanco.stream()
                .map(IngredienteBD::paraDominio)
                .collect(Collectors.toList());
    }

    @Override
    public void salvar(Ingrediente ingrediente) {
        IngredienteBD espelho = ingredienteParaIngredienteBD(ingrediente);

        ingredienteBDRepository.save(espelho);
    }

    private IngredienteBD ingredienteParaIngredienteBD(Ingrediente i) {
        if (i == null) {
            return null;
        }

        return new IngredienteBD(
            i.getId(),
            i.getDescricao()
        );
    }

}
