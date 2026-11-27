package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Receita;

public interface IReceitasRepository {
    public Receita recuperaReceita(long id);
    public void salvar(Receita receita);
}
