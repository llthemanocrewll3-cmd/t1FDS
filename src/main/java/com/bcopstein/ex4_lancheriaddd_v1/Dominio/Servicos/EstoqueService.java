package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Ingrediente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IEstoqueRepository;

@Service
public class EstoqueService {

    IEstoqueRepository estoqueRepository;

    @Autowired
    public EstoqueService(IEstoqueRepository estoqueRepository){
        this.estoqueRepository = estoqueRepository;
    }

    public void armazena(Ingrediente ingrediente, int quantidade){
        estoqueRepository.incrementar(ingrediente.getId(), quantidade);
    }

    public int retornaQuantidade(long idIngrediente){
        int quantidadeDisponivel = estoqueRepository.getQuantidade(idIngrediente);
        return quantidadeDisponivel;
    }

    public void retira(Ingrediente ingrediente, int quantidade){
        estoqueRepository.decrementar(ingrediente.getId(), quantidade);
    }

    public void insere(Ingrediente ingrediente, int quantidade){
        estoqueRepository.incrementar(ingrediente.getId(), quantidade);
    }

    //no caso de cancelar pedido
    public synchronized void devolveItens(List<ItemPedido> itens) {
        for (ItemPedido item : itens) {
            int quantidadePizzas = item.getQuantidade();
            for (Ingrediente ingrediente : item.getItem().getReceita().getIngredientes()) {
                insere(ingrediente, quantidadePizzas);
            }
        }
    }

    //Para os métodos de disponibilidade é retornada a lista do que falta pois
    //retornar false nao indicaria quais dos itens faltam para poder retornar no submetePedidoUC
    //é possivel mandar o ingrediente e a quantidade ou logo a lista dos itens pedido

    public List<Long> verificaDisponibilidadeLista(List<Long> ingredienteIds, List<Integer> quantidadesNecessarias) {
        return estoqueRepository.verificaDisponibilidadeLista(ingredienteIds, quantidadesNecessarias);
    }

    public List<Long> verificaDisponibilidadePedido(List<ItemPedido> itensPedido) {
        // 1. Mapeia: ID do Ingrediente -> Quantidade total exigida pelo pedido inteiro
        Map<Long, Integer> demandaIngredientes = new HashMap<>();

        for (ItemPedido item : itensPedido) {
            int qtdItem = item.getQuantidade();

            for (Ingrediente ing : item.getItem().getReceita().getIngredientes()) {
                // Soma a quantidade de itens ao consumo acumulado daquele ingrediente
                demandaIngredientes.merge(ing.getId(), qtdItem, Integer::sum);
            }
        }

        List<Long> ingredienteIds = new ArrayList<>(demandaIngredientes.keySet());
        List<Integer> quantidadesNecessarias = new ArrayList<>(demandaIngredientes.values());

        return verificaDisponibilidadeLista(ingredienteIds, quantidadesNecessarias);
    }

}
