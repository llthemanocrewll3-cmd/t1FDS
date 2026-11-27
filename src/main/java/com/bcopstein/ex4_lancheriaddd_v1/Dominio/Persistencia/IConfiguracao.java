package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia.ConfiguracaoBD;

public interface IConfiguracao {
    public void salvarPoliticaSelecionadaId(String id);
    public String getImpostoSelecionadoId();
    public void salvarImpostoSelecionadoId(String id);
    public void definirCardapioCorrenteId(String id);
    public String getCardapioCorrenteId();
    public String getDescontoPadraoId();
    public Object findById(String string);
}
