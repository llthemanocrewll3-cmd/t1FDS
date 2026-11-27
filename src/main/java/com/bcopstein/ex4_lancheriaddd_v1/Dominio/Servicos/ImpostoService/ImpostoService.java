package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ImpostoService;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ImpostoService implements IImpostoService {

    private final Map<String, IPoliticaImposto> politicas;
    private final IPoliticaImposto leiCorrente;

    public ImpostoService(List<IPoliticaImposto> politicas,
            @Value("${imposto.lei:" + ImpostoLei10Percent.ID + "}") String idLeiCorrente) {
        this.politicas = politicas.stream()
                .collect(Collectors.toMap(IPoliticaImposto::getId, Function.identity()));
        this.leiCorrente = this.politicas.get(idLeiCorrente);
        if (this.leiCorrente == null) {
            throw new IllegalStateException("Lei de imposto desconhecida: '" + idLeiCorrente
                    + "'. Leis disponiveis: " + this.politicas.keySet());
        }
    }

    @Override
    public double calculaImposto(double valorItens) {
        return leiCorrente.calcula(valorItens);
    }

    @Override
    public String getLeiCorrente() {
        return leiCorrente.getId();
    }

    @Override
    public List<String> listaLeis() {
        return politicas.values().stream()
                .map(p -> p.getId() + " : " + p.getDescricao())
                .sorted()
                .toList();
    }
}
