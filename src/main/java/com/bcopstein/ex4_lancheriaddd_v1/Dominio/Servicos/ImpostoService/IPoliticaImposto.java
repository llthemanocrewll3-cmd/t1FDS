package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ImpostoService;

/**
 * Estratégia de cálculo de imposto. Cada implementação representa uma lei
 * e é identificada pela String do número da lei.
 */
public interface IPoliticaImposto {

    /** Número da lei (identificador único da estratégia). */
    String getId();

    String getDescricao();

    /**
     * @param valorItens somatório do custo dos itens do pedido (antes do desconto)
     * @return valor do imposto, arredondado em 2 casas
     */
    double calcula(double valorItens);
}
