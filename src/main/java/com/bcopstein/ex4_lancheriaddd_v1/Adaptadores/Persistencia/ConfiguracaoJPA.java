package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import org.springframework.stereotype.Repository;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Persistencia.IConfiguracao;



@Repository
public class ConfiguracaoJPA implements IConfiguracao {

    private final ConfiguracaoBDRepository configuracaoBDRepository;
    private final String idDescontoPadrao = "7_OFF3Pedidos";

    public ConfiguracaoJPA(ConfiguracaoBDRepository configuracaoBDRepository) {
        this.configuracaoBDRepository = configuracaoBDRepository;
    }


    @Override
    public String getDescontoPadraoId() {
        ConfiguracaoBD configuracao = configuracaoBDRepository.findById("CONFIG_SISTEMA").orElse(null);

        return (configuracao == null) ? idDescontoPadrao : configuracao.getPoliticaDescontoCorrenteId();
    }

    @Override
    public String getCardapioCorrenteId() {
        return configuracaoBDRepository.findById("CONFIG_SISTEMA")
                .map(ConfiguracaoBD::getCardapioCorrenteId)
                .orElse("1");
    }

    @Override
    public void definirCardapioCorrenteId(String id) {
        ConfiguracaoBD config = configuracaoBDRepository.findById("CONFIG_SISTEMA")
                .orElse(new ConfiguracaoBD());
        config.setCardapioCorrenteId(id);
        configuracaoBDRepository.save(config);
    }

    @Override
    public void salvarPoliticaSelecionadaId(String id) {
        ConfiguracaoBD config = configuracaoBDRepository.findById("CONFIG_SISTEMA")
                .orElse(new ConfiguracaoBD());
        config.setPoliticaDescontoCorrenteId(id);
        configuracaoBDRepository.save(config);
    }

    @Override
    public String getImpostoSelecionadoId() {
        return configuracaoBDRepository.findById("CONFIG_SISTEMA")
                .map(ConfiguracaoBD::getImpostoCorrenteId)
                .orElse("1");
    }


    @Override
    public void salvarImpostoSelecionadoId(String id) {
        ConfiguracaoBD config = configuracaoBDRepository.findById("CONFIG_SISTEMA")
                .orElse(new ConfiguracaoBD());
        config.setImpostoCorrenteId(id);
        configuracaoBDRepository.save(config);
    }

    @Override
    public Object findById(String string) {
        return configuracaoBDRepository.findById(string);
    }
}
