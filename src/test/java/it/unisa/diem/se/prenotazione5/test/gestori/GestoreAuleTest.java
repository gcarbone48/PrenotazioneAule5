/*
- To change this license header, choose License Headers in Project Properties.
- To change this template file, choose Tools | Templates
- and open the template in the editor.
 */
package it.unisa.diem.se.prenotazione5.test.gestori;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import it.unisa.diem.se.prenotazioneaule5.gestori.EsitoAula;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestoreAule;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @brief Test di unità per la classe GestoreAule.
 *
 * I test sono raggruppati per metodo invece di avere un test per ogni
 * singolo caso: così si evita di ripetere lo stesso setup e in ogni test
 * si vede tutto il comportamento di un metodo (caso valido, null,
 * inesistente, duplicato). Lo svantaggio è che, se un assert fallisce,
 * quelli successivi nello stesso test non vengono eseguiti, ma per la
 * dimensione di questa classe è un compromesso accettabile.
 */

public class GestoreAuleTest {
 
    private GestoreAule ga;
    private Aula a1, a2, a3;

    @BeforeEach
    public void setUp() {
        ga = new GestoreAule();
        a1 = new Aula("AA0001", "Aula P1", "Edificio F", "Piano Terra", 120);
        a2 = new Aula("AA0002", "Aula P2", "Edificio E", "Primo Piano", 70);
        a3 = new Aula("AA0003", "Aula P3", "Edificio A", "Secondo Piano", 100);
    }

    private void aggiungiTutte() {
        ga.aggiungiAula(a1);
        ga.aggiungiAula(a2);
        ga.aggiungiAula(a3);
    }


    @Test
    public void testGestoreNuovoVuoto() {
        assertNotNull(ga.getAule());
        assertTrue(ga.getAule().isEmpty());
    }


    @Test
    public void testAggiungiAulaValida() {
        assertEquals(EsitoAula.AULA_OK, ga.aggiungiAula(a1));
        assertEquals(1, ga.getAule().size());
        assertSame(a1, ga.ricercaId("AA0001"));
    }

    @Test
    public void testAggiungiPiuAule() {
        assertEquals(EsitoAula.AULA_OK, ga.aggiungiAula(a1));
        assertEquals(EsitoAula.AULA_OK, ga.aggiungiAula(a2));
        assertEquals(EsitoAula.AULA_OK, ga.aggiungiAula(a3));
        assertEquals(3, ga.getAule().size());
    }

    @Test
    public void testAggiungiAulaNull() {
        assertEquals(EsitoAula.AULA_NULL, ga.aggiungiAula(null));
        assertTrue(ga.getAule().isEmpty());
    }

    @Test
    public void testAggiungiAulaIdDuplicato() {
        ga.aggiungiAula(a1);
        Aula dup = new Aula("AA0001", "Altra Aula", "Edificio X", "Terra", 30);

        assertEquals(EsitoAula.ID_DUPLICATO, ga.aggiungiAula(dup));
        assertEquals(1, ga.getAule().size());
        assertSame(a1, ga.ricercaId("AA0001"));   
    }

    @Test
    public void testAggiungiStessaIstanzaDueVolte() {
        ga.aggiungiAula(a1);
        assertEquals(EsitoAula.ID_DUPLICATO, ga.aggiungiAula(a1));
        assertEquals(1, ga.getAule().size());
    }

    @Test
    public void testAggiungiDopoRimozioneStessoId() {
        ga.aggiungiAula(a1);
        ga.rimuoviAula("AA0001");
        assertEquals(EsitoAula.AULA_OK, ga.aggiungiAula(a1));  
        assertEquals(1, ga.getAule().size());
    }


    @Test
    public void testModificaStessoIdAggiornaTuttiICampi() {
        ga.aggiungiAula(a1);
        EsitoAula e = ga.modificaAula("AA0001", "AA0001", "Aula Rinnovata", "Edificio G", "Primo Piano", 150);

        assertEquals(EsitoAula.AULA_OK, e);
        Aula m = ga.ricercaId("AA0001");
        assertEquals("AA0001", m.getId());
        assertEquals("Aula Rinnovata", m.getNome());
        assertEquals("Edificio G", m.getEdificio());
        assertEquals("Primo Piano", m.getPiano());
        assertEquals(150, m.getCapienza());
        assertEquals(1, ga.getAule().size());
    }

    @Test
    public void testModificaCambioIdValido() {
        ga.aggiungiAula(a1);
        assertEquals(EsitoAula.AULA_OK,
            ga.modificaAula("AA0001", "AA0004", "Aula Nuova", "Edificio G", "Secondo Piano", 60));

        assertNull(ga.ricercaId("AA0001"));          
        assertNotNull(ga.ricercaId("AA0004"));
        assertEquals(1, ga.getAule().size());       
    }

    @Test
    public void testModificaMantieneLaStessaIstanza() {
        
        ga.aggiungiAula(a1);
        ga.modificaAula("AA0001", "AA0009", "Aula Nuova", "Edificio G", "2", 80);

        assertSame(a1, ga.ricercaId("AA0009"));
        assertEquals("AA0009", a1.getId());
        assertEquals("Aula Nuova", a1.getNome());
        assertEquals(80, a1.getCapienza());
    }

    @Test
    public void testModificaNonToccaLeAltreAule() {
        aggiungiTutte();
        ga.modificaAula("AA0001", "AA0001", "Cambiata", "Edificio F", "Terra", 10);

        assertEquals("Aula P2", ga.ricercaId("AA0002").getNome());
        assertEquals("Aula P3", ga.ricercaId("AA0003").getNome());
        assertEquals(3, ga.getAule().size());
    }

    @Test
    public void testModificaAulaInesistente() {
        ga.aggiungiAula(a1);
        assertEquals(EsitoAula.AULA_INESISTENTE,
            ga.modificaAula("ZZ9999", "ZZ9999", "X", "X", "X", 50));
        assertEquals("Aula P1", ga.ricercaId("AA0001").getNome());
        assertEquals(1, ga.getAule().size());
    }

    @Test
    public void testModificaSuGestoreVuoto() {
        assertEquals(EsitoAula.AULA_INESISTENTE,
            ga.modificaAula("AA0001", "AA0001", "X", "X", "X", 50));
        assertTrue(ga.getAule().isEmpty());
    }

    @Test
    public void testModificaNuovoIdNull() {
        ga.aggiungiAula(a1);
        assertEquals(EsitoAula.AULA_NULL,
            ga.modificaAula("AA0001", null, "X", "X", "X", 50));

        
        assertSame(a1, ga.ricercaId("AA0001"));
        assertEquals("Aula P1", a1.getNome());
        assertEquals(120, a1.getCapienza());
    }

    @Test
    public void testModificaNuovoIdDuplicato() {
        ga.aggiungiAula(a1);
        ga.aggiungiAula(a2);
        assertEquals(EsitoAula.ID_DUPLICATO,
            ga.modificaAula("AA0001", "AA0002", "X", "X", "X", 50));

        assertEquals("Aula P1", ga.ricercaId("AA0001").getNome());
        assertEquals("Aula P2", ga.ricercaId("AA0002").getNome());
        assertEquals(2, ga.getAule().size());
    }



    @Test
    public void testRimuoviPerIdValido() {
        ga.aggiungiAula(a1);
        assertSame(a1, ga.rimuoviAula("AA0001"));
        assertTrue(ga.getAule().isEmpty());
        assertNull(ga.ricercaId("AA0001"));
    }

    @Test
    public void testRimuoviPerIdLasciaLeAltre() {
        aggiungiTutte();
        ga.rimuoviAula("AA0002");
        assertEquals(2, ga.getAule().size());
        assertNotNull(ga.ricercaId("AA0001"));
        assertNotNull(ga.ricercaId("AA0003"));
        assertNull(ga.ricercaId("AA0002"));
    }

    @Test
    public void testRimuoviPerIdInesistente() {
        ga.aggiungiAula(a1);
        assertNull(ga.rimuoviAula("ZZ9999"));
        assertEquals(1, ga.getAule().size());
    }

    @Test
    public void testRimuoviPerIdNull() {
        ga.aggiungiAula(a1);
        assertNull(ga.rimuoviAula((String) null));
        assertEquals(1, ga.getAule().size());
    }

    @Test
    public void testRimuoviDueVolteStessoId() {
        ga.aggiungiAula(a1);
        ga.rimuoviAula("AA0001");
        assertNull(ga.rimuoviAula("AA0001"));
    }


    @Test
    public void testRimuoviPerOggettoValido() {
        ga.aggiungiAula(a1);
        assertSame(a1, ga.rimuoviAula(a1));
        assertTrue(ga.getAule().isEmpty());
    }

    @Test
    public void testRimuoviPerOggettoNull() {
        ga.aggiungiAula(a1);
        assertNull(ga.rimuoviAula((Aula) null));
        assertEquals(1, ga.getAule().size());
    }

    @Test
    public void testRimuoviPerOggettoNonPresente() {
        ga.aggiungiAula(a1);
        assertNull(ga.rimuoviAula(a2));
        assertEquals(1, ga.getAule().size());
    }


    @Test
    public void testRicercaIdEsistente() {
        aggiungiTutte();
        assertSame(a2, ga.ricercaId("AA0002"));
    }

    @Test
    public void testRicercaIdInesistente() {
        aggiungiTutte();
        assertNull(ga.ricercaId("ZZ0000"));
    }

    @Test
    public void testRicercaIdNull() {
        aggiungiTutte();
        assertNull(ga.ricercaId(null));
    }

    @Test
    public void testRicercaSuGestoreVuoto() {
        assertNull(ga.ricercaId("AA0001"));
    }

    @Test
    public void testGetAuleContieneTutte() {
        aggiungiTutte();
        List<Aula> lista = ga.getAule();
        assertEquals(3, lista.size());
        assertTrue(lista.contains(a1));
        assertTrue(lista.contains(a2));
        assertTrue(lista.contains(a3));
    }


    @Test
    public void testFiltraNomeCaseInsensitive() {
        aggiungiTutte();
        assertEquals(3, ga.filtraNome("aUlA").size());
    }

    @Test
    public void testFiltraNomeParziale() {
        aggiungiTutte();
        List<Aula> r = ga.filtraNome("p 3");
        assertEquals(1, r.size());
        assertTrue(r.contains(a3));
    }

    @Test
    public void testFiltraNomeCorrispondenzaEsatta() {
        aggiungiTutte();
        List<Aula> r = ga.filtraNome("Aula P2");
        assertEquals(1, r.size());
        assertTrue(r.contains(a2));
    }

    @Test
    public void testFiltraNomeNull() {
        aggiungiTutte();
        assertNotNull(ga.filtraNome(null));
        assertTrue(ga.filtraNome(null).isEmpty());
    }

    @Test
    public void testFiltraNomeNessunRisultato() {
        aggiungiTutte();
        assertTrue(ga.filtraNome("Inesistente").isEmpty());
    }

    @Test
    public void testFiltraNomeSuGestoreVuoto() {
        assertTrue(ga.filtraNome("Aula").isEmpty());
    }

    @Test
    public void testFiltraCodiceCaseInsensitive() {
        aggiungiTutte();
        assertEquals(3, ga.filtraCodice("aa").size());
    }

    @Test
    public void testFiltraCodiceParziale() {
        aggiungiTutte();
        List<Aula> r = ga.filtraCodice("aa 0003");
        assertEquals(1, r.size());
        assertTrue(r.contains(a3));
    }

    @Test
    public void testFiltraCodiceEsatto() {
        aggiungiTutte();
        List<Aula> r = ga.filtraCodice("AA0001");
        assertEquals(1, r.size());
        assertTrue(r.contains(a1));
    }

    @Test
    public void testFiltraCodiceNull() {
        aggiungiTutte();
        assertNotNull(ga.filtraCodice(null));
        assertTrue(ga.filtraCodice(null).isEmpty());
    }

    @Test
    public void testFiltraCodiceNessunRisultato() {
        aggiungiTutte();
        assertTrue(ga.filtraCodice("XY9999").isEmpty());
    }

    @Test
    public void testFiltraCapienzaSogliaEsatta() {
        aggiungiTutte();
        List<Aula> r = ga.filtraCapienza(100);     
        assertEquals(2, r.size());
        assertTrue(r.contains(a1));
        assertTrue(r.contains(a3));
    }

    @Test
    public void testFiltraCapienzaSopraSoglia() {
        aggiungiTutte();
        List<Aula> r = ga.filtraCapienza(101);   
        assertEquals(1, r.size());
        assertTrue(r.contains(a1));
    }

    @Test
    public void testFiltraCapienzaSottoSoglia() {
        aggiungiTutte();
        assertEquals(2, ga.filtraCapienza(99).size());
    }

    @Test
    public void testFiltraCapienzaMinimaRestituisceTutte() {
        aggiungiTutte();
        assertEquals(3, ga.filtraCapienza(0).size());
    }

    @Test
    public void testFiltraCapienzaTroppoAlta() {
        aggiungiTutte();
        List<Aula> r = ga.filtraCapienza(400);
        assertNotNull(r);
        assertTrue(r.isEmpty());
    }

    @Test
    public void testFiltraCapienzaDopoModifica() {
        aggiungiTutte();
        ga.modificaAula("AA0002", "AA0002", "Aula P2", "Edificio E", "Primo Piano", 200);
        assertTrue(ga.filtraCapienza(150).contains(a2));
    }


    @Test
    public void testToStringNonNullo() {
        aggiungiTutte();
        assertNotNull(ga.toString());
    }
}   
    
