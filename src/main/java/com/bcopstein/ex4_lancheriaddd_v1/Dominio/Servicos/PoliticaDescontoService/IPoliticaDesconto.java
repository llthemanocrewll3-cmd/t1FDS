package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService;

import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IIngredientesRepository;

//*
// O cálculo do custo compreende
// somar o custo dos itens individuais,
// aplicar o desconto - se for o caso
// - e calcular os impostos.
// Esta classe é a entidade dos descontos */

public interface IPoliticaDesconto {

    public String getId();

    //descricao da politica
    public String toString();

    //ve os itens pedidos e diz o preco antes dos impostos
    public double calculaDesconto(Cliente cliente, Pedido pedido);

}
