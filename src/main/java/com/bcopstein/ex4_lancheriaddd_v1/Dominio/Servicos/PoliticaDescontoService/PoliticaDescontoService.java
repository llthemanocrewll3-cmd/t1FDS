package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PoliticaDescontoService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.mapping.Map;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia.ConfiguracaoBDRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IConfiguracao;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia.ConfiguracaoBD;

@Service
public class PoliticaDescontoService {

    private final ConfiguracaoBDRepository configuracaoBDRepository; // Injeta o repositório nativo do Spring
    private final IConfiguracao configuracao;
    private IPoliticaDesconto descontoCorrente;
    private final String idDescontoPadrao = "15_OFFSexta";

    public PoliticaDescontoService(ConfiguracaoBDRepository configuracaoBDRepository, IConfiguracao configuracao) {

        this.configuracaoBDRepository = configuracaoBDRepository;
        this.configuracao = configuracao;

    }

    /*
    Caso o desconto corrente já tenha sido carregado, retorna-o.
    Caso contrário, é procurado no banco o id e com o id aquele
    é o desconto corrente, ou o padrão caso não haja. */
    public IPoliticaDesconto carregaDescontoCorrente() {
        if (descontoCorrente == null) {
            descontoCorrente = retornaDescontoPorID(configuracao.getDescontoPadraoId());
        }

        return descontoCorrente;
    }

    public double calculaDesconto(Cliente cli,Pedido ped){
        return carregaDescontoCorrente().calculaDesconto(cli,ped);
    }

    public String getPoliticaSelecionadaId() {
        return carregaDescontoCorrente().getId();
    }

    public boolean selecionaPolitica(String id) {

        HashMap<String,IPoliticaDesconto> mapaPoliticas = new HashMap(PoliticaDescontoFactory.getInstance().getTabDescontos());

        if (!(mapaPoliticas.containsKey(id))) {
            return false;
        }

        //parte para salvar a config
        ConfiguracaoBD config = configuracaoBDRepository.findById("CONFIG_SISTEMA")
                .orElse(new ConfiguracaoBD());

        config.setPoliticaDescontoCorrenteId(id);
        configuracaoBDRepository.save(config);

        descontoCorrente = PoliticaDescontoFactory.getInstance().getDesconto(id);

        return true;
    }

    public IPoliticaDesconto retornaDescontoPorID(String id) {
        IPoliticaDesconto politica = PoliticaDescontoFactory.getInstance().getDesconto(id);
        if (politica == null)
            throw new IllegalArgumentException("Política de desconto não encontrada para o ID: " + id);

        return politica;
    }

    public List<String> retornaTodosDescontos() {
        // Retorna a lista de descrições dos descontos
        List<String> retorno = new LinkedList<>(PoliticaDescontoFactory.getInstance().getDescontos());
        retorno.addFirst("Id selecionado: " + getPoliticaSelecionadaId());
        return retorno;
    }


}
