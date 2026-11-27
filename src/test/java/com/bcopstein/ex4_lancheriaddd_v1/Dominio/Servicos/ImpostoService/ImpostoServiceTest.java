package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ImpostoService;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

/*
 * CASOS DE TESTE - ImpostoService (unitario) e estrategias de imposto
 *
 * CT1  Lei 10% com itens = 100,00           -> imposto 10,00
 * CT2  Lei 10% com itens = 250,50           -> imposto 25,05
 * CT3  Lei 10% com itens = 0                -> imposto 0
 * CT4  Lei escalonada com itens = 50,00     -> 4,00   (8% de 50)
 * CT5  Lei escalonada com itens = 100,00    -> 8,00   (limite da faixa)
 * CT6  Lei escalonada com itens = 200,00    -> 20,00  (8,00 + 12% de 100)
 * CT7  Valor negativo em qualquer lei       -> IllegalArgumentException
 * CT8  Servico configurado com LEI-2026-001 -> delega para a lei de 10%
 * CT9  Servico configurado com LEI-2026-002 -> delega para a lei escalonada
 * CT10 Servico configurado com lei inexistente -> IllegalStateException
 * CT11 listaLeis() retorna todas as leis registradas
 */
class ImpostoServiceTest {

    private static final double DELTA = 0.001;

    private final IPoliticaImposto lei10 = new ImpostoLei10Percent();
    private final IPoliticaImposto escalonada = new ImpostoLeiEscalonada();

    private ImpostoService servico(String lei) {
        return new ImpostoService(List.of(lei10, escalonada), lei);
    }

    @Test void ct1() { assertEquals(10.00, lei10.calcula(100.0), DELTA); }
    @Test void ct2() { assertEquals(25.05, lei10.calcula(250.50), DELTA); }
    @Test void ct3() { assertEquals(0.0, lei10.calcula(0), DELTA); }
    @Test void ct4() { assertEquals(4.00, escalonada.calcula(50.0), DELTA); }
    @Test void ct5() { assertEquals(8.00, escalonada.calcula(100.0), DELTA); }
    @Test void ct6() { assertEquals(20.00, escalonada.calcula(200.0), DELTA); }

    @Test void ct7() {
        assertThrows(IllegalArgumentException.class, () -> lei10.calcula(-1));
        assertThrows(IllegalArgumentException.class, () -> escalonada.calcula(-1));
    }

    @Test void ct8() {
        ImpostoService s = servico(ImpostoLei10Percent.ID);
        assertEquals(ImpostoLei10Percent.ID, s.getLeiCorrente());
        assertEquals(20.0, s.calculaImposto(200.0), DELTA);
    }

    @Test void ct9() {
        ImpostoService s = servico(ImpostoLeiEscalonada.ID);
        assertEquals(ImpostoLeiEscalonada.ID, s.getLeiCorrente());
        assertEquals(20.0, s.calculaImposto(200.0), DELTA);
        assertEquals(4.0, s.calculaImposto(50.0), DELTA);
    }

    @Test void ct10() {
        assertThrows(IllegalStateException.class, () -> servico("LEI-INEXISTENTE"));
    }

    @Test void ct11() {
        List<String> leis = servico(ImpostoLei10Percent.ID).listaLeis();
        assertEquals(2, leis.size());
        assertTrue(leis.get(0).startsWith(ImpostoLei10Percent.ID));
        assertTrue(leis.get(1).startsWith(ImpostoLeiEscalonada.ID));
    }
}
