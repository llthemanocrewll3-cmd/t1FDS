package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ImpostoService;

import org.springframework.stereotype.Component;

@Component
public class ImpostoLeiEscalonada implements IPoliticaImposto {
    public static final String ID = "LEI-2026-002";
    private static final double LIMITE = 100.0;
    private static final double ALIQUOTA_BASE = 0.08;
    private static final double ALIQUOTA_EXCEDENTE = 0.12;

    @Override
    public String getId() { return ID; }

    @Override
    public String getDescricao() { return "Imposto escalonado: 8% ate R$100 e 12% sobre o excedente"; }

    @Override
    public double calcula(double valorItens) {
        if (valorItens < 0) throw new IllegalArgumentException("Valor dos itens nao pode ser negativo");
        double base = Math.min(valorItens, LIMITE);
        double excedente = Math.max(valorItens - LIMITE, 0);
        double imposto = base * ALIQUOTA_BASE + excedente * ALIQUOTA_EXCEDENTE;
        return Math.round(imposto * 100.0) / 100.0;
    }
}
