package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import org.springframework.stereotype.Repository;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IEstoqueRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EstoqueJPA implements IEstoqueRepository {

    private final EstoqueBDRepository estoqueBDRepository;

    public EstoqueJPA(EstoqueBDRepository estoqueBDRepository) {
        this.estoqueBDRepository = estoqueBDRepository;
    }

    @Override
    public boolean decrementar(long ingredienteId, int quantidade) {
        EstoqueBD estoque = estoqueBDRepository.findById(ingredienteId).orElse(null);

        if (estoque == null || quantidade <= 0) {
            return false; //suponho que quem tenha tentado tirar 0 o colocou por engano
        }

        int quantidadeNoEstoque = estoque.getQuantidade();
        if (quantidadeNoEstoque < quantidade)
            return false;

        estoque.setQuantidade(quantidadeNoEstoque - quantidade);

        estoqueBDRepository.save(estoque);

        return true;
    }

    @Override
    public boolean incrementar(long ingredienteId, int quantidade) {
        EstoqueBD estoque = estoqueBDRepository.findById(ingredienteId).orElse(null);

        if (estoque == null || quantidade <= 0) {
            return false;
        }

        estoque.setQuantidade(estoque.getQuantidade() + quantidade);

        estoqueBDRepository.save(estoque);

        return true;
    }

    @Override
    public int getQuantidade(long ingredienteId) {
        EstoqueBD estoque = estoqueBDRepository.findById(ingredienteId).orElse(null);

        if (estoque == null) {
            return 0;
        }

        return estoque.getQuantidade();
    }

    @Override
    public boolean verificaDisponibilidade(long ingredienteId, int quantidade) {
        EstoqueBD estoque = estoqueBDRepository.findById(ingredienteId).orElse(null);

        if (estoque == null || quantidade <= 0) {
            return false;
        }

        return estoque.getQuantidade() >= quantidade;
    }

    @Override
    public List<Long> verificaDisponibilidadeLista(List<Long> ingredienteIds, List<Integer> quantidades) {

        if (ingredienteIds.size() != quantidades.size() || ingredienteIds.isEmpty()) {
            return new ArrayList<>(ingredienteIds);
        }

        List<Long> ingredientesCQuantidadeInsuficiente = new ArrayList<>();

        for (int i = 0; i < ingredienteIds.size(); i++) {
            if (!(verificaDisponibilidade(ingredienteIds.get(i), quantidades.get(i))))
                ingredientesCQuantidadeInsuficiente.add(ingredienteIds.get(i));
        }

        return ingredientesCQuantidadeInsuficiente;
    }

    //nao precisa de passar e tirar de dominio pois nao tem nenhuma entidade de dominio
}
