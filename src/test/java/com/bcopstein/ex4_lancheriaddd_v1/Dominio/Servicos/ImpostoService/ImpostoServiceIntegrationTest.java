package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ImpostoService;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

/*
 * CASOS DE TESTE - ImpostoService (integracao com o contexto Spring)
 *
 * CTI1 Com imposto.lei=LEI-2026-002 (equivalente a IMPOSTO_LEI no ambiente),
 *      o contexto sobe e o servico injetado usa a lei escalonada.
 * CTI2 Itens = 200,00 -> imposto 20,00 pela lei escalonada.
 * CTI3 listaLeis() contem as duas leis registradas como @Component.
 */
@SpringBootTest
@TestPropertySource(properties = "imposto.lei=LEI-2026-002")
class ImpostoServiceIntegrationTest {

    @Autowired
    private IImpostoService impostoService;

    @Test void cti1() { assertEquals("LEI-2026-002", impostoService.getLeiCorrente()); }
    @Test void cti2() { assertEquals(20.0, impostoService.calculaImposto(200.0), 0.001); }
    @Test void cti3() { assertEquals(2, impostoService.listaLeis().size()); }
}
