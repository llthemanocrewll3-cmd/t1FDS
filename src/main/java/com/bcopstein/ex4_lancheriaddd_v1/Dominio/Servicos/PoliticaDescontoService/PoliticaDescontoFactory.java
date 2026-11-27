package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PoliticaDescontoFactory {
    private static PoliticaDescontoFactory df;
    private Map<String,IPoliticaDesconto> tabDescontos;

    public static PoliticaDescontoFactory getInstance(){
        if (df == null){
            df = new PoliticaDescontoFactory();
        }
        return df;
    }

    public PoliticaDescontoFactory(){
        tabDescontos = new HashMap<>();
        tabDescontos.put("15_OFFSexta",new PoliticaDescontoSextaFeira());
        tabDescontos.put("10_OFFCem",new PoliticaDescontoCemReais());
        tabDescontos.put("7_OFF3Pedidos",new PoliticaDescontoFidelidade());

    }

    public IPoliticaDesconto getDesconto(String id){
        if (tabDescontos.keySet().contains(id)){
            return tabDescontos.get(id);
        }else {
            return tabDescontos.get("7_OFF3Pedidos");
        }
    }

    public List<String> getDescontos(){
        return tabDescontos.values().stream()
            .map(IPoliticaDesconto -> IPoliticaDesconto.getId()+ " : " + IPoliticaDesconto.toString())
            .toList();
    }

    public Map<String,IPoliticaDesconto> getTabDescontos() {
        return this.tabDescontos;
    }

}
