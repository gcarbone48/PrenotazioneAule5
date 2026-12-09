package it.unisa.diem.se.prenotazione5.test.entities;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import it.unisa.diem.se.prenotazioneaule5.entities.Prenotazione;
import it.unisa.diem.se.prenotazioneaule5.entities.TipoAttivita;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.TreeSet;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 *
 * @author antonio.cupo
 */

/**
 * @brief Test di unità per la classe Prenotazione.
 * 
* Verifica del contratto dei metodi equals e hashcode (data, ora di inizio e id serie).
* 
* La gestione dell'identificativo di serie, l'ordinamento naturale per data e ora usato da
* GestorePrenotazioni e il calcolo della scadenza. 
* 
* Le date sono sempre relative ad oggi (LocalDate.now()) e mai fisse, così i test restano
* validi in qualsiasi giorno vengano eseguiti.
*/ 

public class PrenotazioneTest {
    
    private Aula aula;
    private Docente docente;
    private LocalDate domani;
    private final LocalTime dieci = LocalTime.of(10, 0);
    private final LocalTime dodici = LocalTime.of(12, 0);
    
    @BeforeEach
    public void setup(){
        aula = new Aula("AB1234", "Aula Magna", "E2", "1", 100);
        docente = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
        domani =  LocalDate.now().plusDays(1);
    }
    
    private Prenotazione singola(LocalTime inizio, LocalTime fine){
        return new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "analisi", domani, domani, inizio, fine, false);
    }
    
    @Test
    public void equalsStessaDataOraESerieTest(){
        Prenotazione p = singola(dieci, dodici); 
        Prenotazione copia = new Prenotazione(new Aula("ZZ000", "x", "x", "x", 1), new Docente("x@unisa.it", "X", "Y"),
                    TipoAttivita.ALTRO, "altro", domani, domani, dieci, LocalTime.of(11, 0, 0), p.getIdSerie());
        
        assertEquals(p, copia);
        assertEquals(copia, p);
        assertEquals(p.hashCode(), copia.hashCode());       
        
    }

    @Test
    public void equalsStessaSerieGiorniDiversoTest(){
        Prenotazione prima = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "Corso", domani, domani.plusWeeks(1), dieci, dodici, true);
        Prenotazione seconda = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "Corso", 
                domani.plusWeeks(1), domani.plusWeeks(1), dieci, dodici, prima.getIdSerie());
        
        assertNotEquals(prima, seconda);       
        
    }
    
    @Test
    public void equalsStessiDatiSerieDiversaTest(){
        
        assertNotEquals(singola(dieci, dodici), singola(dieci, dodici));       
        
    }
    
    @Test 
    public void compareToPerDataTest(){
        Prenotazione oggiTardi = singola(LocalTime.of(17,0), LocalTime.of(18,0));
        Prenotazione dopodomaniPresto = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "B", 
                domani.plusDays(1), domani.plusDays(1), LocalTime.of(8,30), LocalTime.of(9,0), false);
        
        assertTrue(oggiTardi.compareTo(dopodomaniPresto) < 0);
        assertTrue(dopodomaniPresto.compareTo(oggiTardi) > 0);
    }
    
    @Test 
    public void compareToAParitaDiDataPerOraTest(){
        Prenotazione presto = singola(dieci, dodici);
        Prenotazione tardi = singola(LocalTime.of(14, 0), LocalTime.of(15, 0));
        
        assertTrue(presto.compareTo(tardi) < 0);
        assertTrue(tardi.compareTo(presto) > 0);
        
        
    }
    
    @Test 
    public void compareToCoerenteConEqualsTest(){
        Prenotazione p = singola(dieci, dodici);
        
        assertEquals(0, p.compareTo(p));
        
        Prenotazione altra = singola(dieci, dodici);
        
        assertNotEquals(0, p.compareTo(altra));
   
    }
    
    @Test 
    public void treeSetOrdinaPerOraTest(){
       Prenotazione pomeriggio = singola(LocalTime.of(15, 0), LocalTime.of(16, 0));
       Prenotazione mattina = singola(LocalTime.of(8, 30), LocalTime.of(9, 30));
       Prenotazione mezzogiorno = singola(LocalTime.of(12, 0), LocalTime.of(13, 0));
    
       TreeSet<Prenotazione> giorno = new TreeSet<>();
       giorno.add(pomeriggio);
       giorno.add(mezzogiorno);
       giorno.add(mattina);
       
       assertSame(mattina, giorno.first());
       assertSame(pomeriggio, giorno.last());
       
    }
    
    @Test 
    public void prenotazioneDiIeriScadutaTest(){
       LocalDate ieri = LocalDate.now().minusDays(1);
       Prenotazione p = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "A", ieri, ieri, dieci, dodici, false);
       
       assertTrue(p.isScaduta());
    }
    
    @Test 
    public void prenotazioneDiDomaniNonScadutaTest(){
       
       assertFalse(singola(dieci, dodici).isScaduta());
    }
    
     @Test 
    public void occorrenzaPassataDiUnaSerieScadutaTest(){
       LocalDate ieri = LocalDate.now().minusDays(1);
       Prenotazione occorrenzaPassata = new Prenotazione(aula, docente, TipoAttivita.LEZIONE, "Corso", ieri, domani.plusWeeks(2), dieci, dodici, "test");
       
       assertTrue(occorrenzaPassata.isScaduta());
    }
    
    
}
