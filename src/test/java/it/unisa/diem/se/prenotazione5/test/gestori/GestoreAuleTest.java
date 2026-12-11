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
    private Aula a1;
    private Aula a2;
    private Aula a3;
    
    @BeforeEach
    public void setup(){
        ga = new GestoreAule();
        a1 = new Aula("AA0001", "Aula P1", "Edificio F", "Piano Terra", 120);
        a2 = new Aula("AA0002", "Aula P2", "Edificio E", "Primo Piano", 70);
        a3 = new Aula("AA0003", "Aula P3", "Edificio A", "Secondo Piano", 100);
    }
    
    @Test
    public void aggiungiAulaValidaTest(){
        EsitoAula esito = ga.aggiungiAula(a1);
        
        assertEquals(EsitoAula.AULA_OK, esito);
        assertEquals(1, ga.getAule().size());
        assertEquals(a1, ga.ricercaId("AA0001"));
    
    }
    
    @Test
    public void aggiungiAulaTest(){
        
        assertEquals(EsitoAula.AULA_OK, ga.aggiungiAula(a1));
        assertEquals(a1, ga.ricercaId("AA0001"));
        assertEquals(EsitoAula.AULA_NULL, ga.aggiungiAula(null));
        
        Aula duplicata = new Aula("AA0001", "Altra", "Edificio x", "Terra", 50);
        assertEquals(EsitoAula.ID_DUPLICATO, ga.aggiungiAula(duplicata));
        assertEquals(1, ga.getAule().size());
    }
    
    
     @Test
    public void ModificaAulaStessoIdTest(){
        ga.aggiungiAula(a1);
        EsitoAula esito = ga.modificaAula("AA0001", "AA0001", "Aula P1 Rinnovata", "Edificio F", "Primo Piano", 150);
        
        assertEquals(EsitoAula.AULA_OK, esito);
        assertEquals(1, ga.getAule().size());
        
        Aula modificata = ga.ricercaId("AA0001");
        assertEquals("Aula P1 Rinnovata", modificata.getNome());
        assertEquals(150, modificata.getCapienza());
        
    }
    
    @Test
    public void ModificaAulaCambioIdTest(){
        ga.aggiungiAula(a1);
        EsitoAula esito = ga.modificaAula("AA0001", "AA0004", "Aula Nuova", "Edificio G", "Secondo Piano", 60);
        
        assertEquals(EsitoAula.AULA_OK, esito);
        assertEquals(1, ga.getAule().size());
        assertNull(ga.ricercaId("AA0001"));
        assertNotNull(ga.ricercaId("AA0004"));
    }
    
    @Test
    public void ModificaAulaErroriTest(){
        
        ga.aggiungiAula(a1);
        ga.aggiungiAula(a2);
         
        EsitoAula esito = ga.modificaAula("ZZ9999", "ZZ9999", "Aula X", "Edificio X", "Terra", 50);
    
        assertEquals(EsitoAula.AULA_INESISTENTE, esito);
        assertEquals(EsitoAula.AULA_NULL, ga.modificaAula("AA0001", null, "X", "Y", "Z", 50));
        assertEquals(EsitoAula.ID_DUPLICATO, ga.modificaAula("AA0001", "AA0002", "X", "Y", "Z", 50));
        
        assertEquals("Aula P1", ga.ricercaId("AA0001").getNome());
        assertEquals(2, ga.getAule().size());
    }
    
    
     @Test
     public void RimuoviAulaPerId(){
         ga.aggiungiAula(a1);
         
         assertNull(ga.rimuoviAula("ZZ9999"));
         assertNull(ga.rimuoviAula((String) null));
         assertEquals(a1, ga.rimuoviAula("AA0001"));
         assertTrue(ga.getAule().isEmpty());
     }
     
     
     @Test
     public void RimuoviAlulaPerOggettoTest(){
         ga.aggiungiAula(a1);
         
         assertNull(ga.rimuoviAula((Aula) null));
         assertEquals(a1, ga.rimuoviAula(a1));
         assertTrue(ga.getAule().isEmpty());
     }
    
     @Test
     public void RicercaEGetAuleTest(){
         assertTrue(ga.getAule().isEmpty());
         ga.aggiungiAula(a1);
         ga.aggiungiAula(a2);
          
         assertEquals(a1, ga.ricercaId("AA0001"));
         assertNull(ga.ricercaId("ZZ0000"));
         assertNull(ga.ricercaId(null));
         assertEquals(2, ga.getAule().size());
          
     }
    
     @Test
     public void FiltraNomeTest(){
        ga.aggiungiAula(a1);
        ga.aggiungiAula(a2);
        ga.aggiungiAula(a3);
        
        assertEquals(3, ga.filtraNome("aUlA").size());
        
        List<Aula> l = ga.filtraNome("p 3");
        
        assertEquals(1, l.size());
        assertTrue(l.contains(a3));
        assertTrue(ga.filtraNome(null).isEmpty());
        assertTrue(ga.filtraNome("Inesistente").isEmpty());
     }
     
     @Test
     public void FiltraCodiceTest(){
        ga.aggiungiAula(a1);
        ga.aggiungiAula(a2);
        ga.aggiungiAula(a3);
        
        assertEquals(3, ga.filtraCodice("aa").size());
        assertTrue(ga.filtraCodice("aa0003").contains(a3));
        assertTrue(ga.filtraCodice(null).isEmpty());
        assertTrue(ga.filtraCodice("XY9999").isEmpty());
     }
     
     @Test
     public void FiltraCapienzaTest(){
        ga.aggiungiAula(a1);
        ga.aggiungiAula(a2);
        ga.aggiungiAula(a3);
        
        assertEquals(2, ga.filtraCapienza(100).size());
        assertEquals(1, ga.filtraCapienza(101).size());
        assertTrue(ga.filtraCapienza(400).isEmpty());
     }
    
}