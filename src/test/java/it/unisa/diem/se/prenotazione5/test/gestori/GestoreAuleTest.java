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
    public void aggiungiAulaNullTest(){
        EsitoAula esito = ga.aggiungiAula(null);
    
        assertEquals(EsitoAula.AULA_NULL, esito);
        assertTrue(ga.getAule().isEmpty());
    }
    
    @Test
    public void aggiungiAulaIdDuplicatoTest(){
        ga.aggiungiAula(a1);
        
        Aula duplicata = new Aula("AA0001", "Aula P1", "Edificio F", "Piano Terra", 120);
        EsitoAula esito = ga.aggiungiAula(duplicata);
        
        assertEquals(EsitoAula.ID_DUPLICATO, esito);
        assertEquals(1, ga.getAule().size());
        assertEquals("Aula P1", ga.ricercaId("AA0001").getNome());
    }
    
     @Test
    public void ModificaAulaStessoIdTest(){
        ga.aggiungiAula(a1);
        EsitoAula esito = ga.modificaAula("AA0001", "AA0001", "Aula P1 Rinnovata", "Edificio F", "Primo Piano", 150);
        
        assertEquals(EsitoAula.AULA_OK, esito);
        assertEquals(1, ga.getAule().size());
        Aula modificata = ga.ricercaId("AA0001");
        assertNotNull(modificata);
        assertEquals("Aula P1 Rinnovata", modificata.getNome());
        assertEquals("Primo Piano", modificata.getPiano());
        assertEquals(150, modificata.getCapienza());
        
    }
    
    @Test
    public void ModificaAulaCambioIdValidoTest(){
        ga.aggiungiAula(a1);
        EsitoAula esito = ga.modificaAula("AA0001", "AA0004", "Aula Nuova", "Edificio G", "Secondo Piano", 60);
        
        assertEquals(EsitoAula.AULA_OK, esito);
        assertEquals(1, ga.getAule().size());
        assertNull(ga.ricercaId("AA0001"));
        assertNotNull(ga.ricercaId("AA0004"));
        assertEquals("Aula Nuova", ga.ricercaId("AA0004").getNome());
    }
    
    @Test
    public void ModificaAulaInesistenteTest(){
        EsitoAula esito = ga.modificaAula("ZZ9999", "ZZ9999", "Aula X", "Edificio X", "Terra", 50);
    
        assertEquals(EsitoAula.AULA_INESISTENTE, esito);
        assertTrue(ga.getAule().isEmpty());
    }
    
     @Test
     public void ModificaAulaNuovoIdNullTest(){
         ga.aggiungiAula(a1);
         EsitoAula esito = ga.modificaAula("AA0001", null, "Aula P1 Rinnovata", "Edificio F", "Primo Piano", 150);
         
         assertEquals(EsitoAula.AULA_NULL, esito);
         assertEquals(1, ga.getAule().size());
         assertNotNull(ga.ricercaId("AA0001"));
     }
     
    @Test
     public void ModificaAulaNuovoIdDuplcatoTest(){
         ga.aggiungiAula(a1);
         ga.aggiungiAula(a2);
         
         EsitoAula esito = ga.modificaAula("AA0001", "AA0002", "Aula P1 Rinnovata", "Edificio F", "Primo Piano", 150);
         
         assertEquals(EsitoAula.ID_DUPLICATO, esito);
         assertEquals(2, ga.getAule().size());
         assertEquals("Aula P1", ga.ricercaId("AA0001").getNome());
         assertEquals("Aula P2", ga.ricercaId("AA0002").getNome());
         
     } 
     
     @Test
     public void RimuoviAlulaPerIdValidoTest(){
         ga.aggiungiAula(a1);
         Aula rimossa = ga.rimuoviAula("AA0001");
         
         assertEquals(a1, rimossa);
         assertTrue(ga.getAule().isEmpty());
         assertNull(ga.ricercaId("AA0001"));
     }
    
     @Test
     public void RimuoviAlulaPerIdInesistenteTest(){
         ga.aggiungiAula(a1);
         Aula rimossa = ga.rimuoviAula("ZZ9999");
         
         assertNull(rimossa);
         assertEquals(1, ga.getAule().size());
     }
    
     @Test
     public void RimuoviAlulaPerIdNullTest(){
         ga.aggiungiAula(a1);
         
         assertNull(ga.rimuoviAula((String) null));
         assertEquals(1, ga.getAule().size());
     }
     
     @Test
     public void RimuoviAlulaPerOggettoValidoTest(){
         ga.aggiungiAula(a1);
         Aula rimossa = ga.rimuoviAula(a1);
         
         assertEquals(a1, rimossa);
         assertTrue(ga.getAule().isEmpty());
     }
     
     @Test
     public void RimuoviAlulaPerOggettoNullTest(){
         ga.aggiungiAula(a1);
         
         assertNull(ga.rimuoviAula((Aula) null));
         assertEquals(1, ga.getAule().size());
     }
     
     @Test
     public void ricercaIdTest(){
         ga.aggiungiAula(a1);
         
         assertEquals(a1, ga.ricercaId("AA0001"));
         assertNull(ga.ricercaId("ZZ0000"));
         assertNull(ga.ricercaId(null));
     }
     
     @Test
     public void getAuleVuotoEPienoTest(){
         assertNotNull(ga.getAule());
         assertTrue(ga.getAule().isEmpty());
         
         ga.aggiungiAula(a1);
         ga.aggiungiAula(a2);
         
         List<Aula> lista = ga.getAule();
         
         assertEquals(2, lista.size());
         assertTrue(lista.contains(a1));
         assertTrue(lista.contains(a2));
     } 
    
    @Test
    public void filtraNomeCaseInsensitive() {
        ga.aggiungiAula(a1);
        ga.aggiungiAula(a2);
        ga.aggiungiAula(a3);

        List<Aula> risultati = ga.filtraNome("aUlA");

        assertEquals(3, risultati.size());
    }

    @Test
    public void filtraNomeCorrispondenzaParziale() {
        ga.aggiungiAula(a1);
        ga.aggiungiAula(a2);
        ga.aggiungiAula(a3);

        List<Aula> risultati = ga.filtraNome("p 3");  

        assertEquals(1, risultati.size());
        assertTrue(risultati.contains(a3));
    }
     
     @Test
     public void filtraNomeNullENessunRisultatoTest(){
         ga.aggiungiAula(a1);
         
         List <Aula> risultatiNull = ga.filtraNome(null);
         
         assertNotNull(risultatiNull);
         assertTrue(risultatiNull.isEmpty());
         
         List <Aula> risultatiInesistente = ga.filtraNome("Inesistente");
         assertNotNull(risultatiInesistente);
         assertTrue(risultatiInesistente.isEmpty());
     }
     
     @Test
     public void filtraCodiceCaseInsensitiveEParzialeTest(){
         ga.aggiungiAula(a1);
         ga.aggiungiAula(a2);
         ga.aggiungiAula(a3);
         
         List <Aula> risultati = ga.filtraCodice("aa");
         
         assertEquals(3, risultati.size());
         
         List <Aula> parziale = ga.filtraCodice("aa 0003");
         assertEquals(1, parziale.size());
         assertTrue(parziale.contains(a3));
         
         
     }
     
     @Test
     public void filtraCodiceNullENessunRisultatoTest(){
         ga.aggiungiAula(a1);
         
         assertTrue(ga.filtraCodice(null).isEmpty());
         assertTrue(ga.filtraCodice("XY9999").isEmpty());
         
     }
     
     @Test
     public void filtraCapienzaTest(){
         ga.aggiungiAula(a1);
         ga.aggiungiAula(a2);
         ga.aggiungiAula(a3);
         
         List <Aula> risultati = ga.filtraCapienza(100);
         
         assertEquals(2, risultati.size());
         assertTrue(risultati.contains(a1));
         assertTrue(risultati.contains(a3));
         
         List <Aula> nessuno = ga.filtraCapienza(400);
         assertNotNull(nessuno);
         assertTrue(nessuno.isEmpty());
     }
     
     @Test
     public void modificaAulaAggiornaLaStessaIstanzaTest(){
         //RNF3: le prenotazioni referenziano l'oggetto Aula, che deve restare lo stesso
         ga.aggiungiAula(a1);
         
         assertEquals(EsitoAula.AULA_OK, ga.modificaAula("AA0001", "AA0009", "Aula Nuova", "Edificio G", "2", 80));
         assertSame(a1, ga.ricercaId("AA0009"));
         assertEquals("AA0009", a1.getId());
         assertEquals("Aula Nuova", a1.getNome());
         assertEquals(80, a1.getCapienza());
           
     }
     
     @Test
     public void toStringTest(){
         assertNotNull(ga.toString());
     }
}