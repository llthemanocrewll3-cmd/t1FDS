package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ImpostoService;

import org.springframework.stereotype.Component;

@Component
public class ImpostoLei10Percent implements IPoliticaImposto {
    public static final String ID = "LEI-2026-001";
    private static final double ALIQUOTA = 0.10;

    @Override
    public String getId() { return ID; }

    @Override
    public String getDescricao() { return "Imposto unico de 10% sobre o valor dos itens"; }

    @Override
    public double calcula(double valorItens) {
        if (valorItens < 0) throw new IllegalArgumentException("Valor dos itens nao pode ser negativo");
        return Math.round(valorItens * ALIQUOTA * 100.0) / 100.0;
    }
}
