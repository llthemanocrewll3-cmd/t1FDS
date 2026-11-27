package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_configuracoes")
//pra ja fazer autoamticamente getter e setter
@Getter @Setter @NoArgsConstructor
public class ConfiguracaoBD {

    @Id
    private String chave = "CONFIG_SISTEMA";

    private String politicaDescontoCorrenteId = "7_OFF3Pedidos";
    private String cardapioCorrenteId = "1";
    private String impostoCorrenteId = "1";

    public ConfiguracaoBD(String politicaDescontoCorrenteId) {
        this.politicaDescontoCorrenteId = politicaDescontoCorrenteId;
    }
}
