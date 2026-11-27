package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ImpostoService;

import java.util.List;

public interface IImpostoService {
    double calculaImposto(double valorItens);
    String getLeiCorrente();
    List<String> listaLeis();
}
