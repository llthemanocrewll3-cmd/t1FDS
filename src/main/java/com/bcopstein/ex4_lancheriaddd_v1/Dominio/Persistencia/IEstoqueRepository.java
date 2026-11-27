package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia;

import java.util.List;

public interface IEstoqueRepository {
    public boolean decrementar(long ingredienteId, int quantidade);
    public boolean incrementar(long ingredienteId, int quantidade);
    public boolean verificaDisponibilidade(long ingredienteId, int quantidade);

    //Retorna lista dos ingredientes não disponíveis na quantidade requisitada
    public List<Long> verificaDisponibilidadeLista(List<Long> ingredienteIds, List<Integer> quantidades);
    int getQuantidade(long ingredienteId);
}
