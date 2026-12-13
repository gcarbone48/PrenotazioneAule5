package it.unisa.diem.se.prenotazione5.test.gestori;

import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import it.unisa.diem.se.prenotazioneaule5.gestori.EsitoDocente;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestoreDocenti;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Giovanni
 */
public class GestoreDocentiTest {
    private GestoreDocenti gd;
    
    @BeforeEach
    public void setup(){
        gd = new GestoreDocenti();
    }
    
    @Test
    public void aggiuntaValidaTest(){
        Docente d = new Docente("test@unisa.it", "Docente", "Fittizio");
        EsitoDocente e1 = gd.aggiungiDocente(d);
        
        assertEquals(EsitoDocente.DOCENTE_OK, e1);
        assertTrue(gd.listaOrdinata().contains(d));
    }
    
    @Test
    public void aggiuntaNonValidaTest(){
        Docente d = new Docente("test@unisa.it", "Docente", "Fittizio");
        Docente d2 = new Docente("test@unisa.it", "Docente", "Fittizio");
        EsitoDocente e1 = gd.aggiungiDocente(d);
        EsitoDocente e2 = gd.aggiungiDocente(d2);
        
        assertEquals(EsitoDocente.EMAIL_DUPLICATA, e2);
        assertEquals(1, gd.listaOrdinata().size());
        assertTrue(gd.listaOrdinata().contains(d));
    }
    
    @Test
    public void rimozioneValidaTest(){
        Docente d = new Docente("test@unisa.it", "Docente", "Fittizio");
        gd.aggiungiDocente(d);
        
        Docente rimosso = gd.rimuoviDocente(d);
        assertEquals(d, rimosso);
        assertFalse(gd.listaOrdinata().contains(d));
    }
    
    @Test
    public void rimozioneNonValidaTest(){
        Docente d = new Docente("test@unisa.it", "Docente", "Fittizio");
        Docente rimosso = gd.rimuoviDocente(d);
        
        assertNull(rimosso);
    }
    
    @Test
    public void modificaValidaTest(){
        Docente d = new Docente("test@unisa.it", "Docente", "Fittizio");
        gd.aggiungiDocente(d);
        
        Docente d2 = new Docente("test2@unisa.it", "Docente2", "Fittizio");
        EsitoDocente e = gd.modificaDocente(d, "Docente2", "Fittizio", "test2@unisa.it");
        
        assertEquals(EsitoDocente.DOCENTE_OK, e);
        assertEquals(1, gd.listaOrdinata().size());
        assertTrue(gd.listaOrdinata().contains(d2));
        assertFalse(gd.listaOrdinata().contains(new Docente("test@unisa.it", "Docente", "Fittizio")));
    }
    
    @Test
    public void modificaNonValidaTest(){
        Docente d1 = new Docente("mario@unisa.it", "Mario", "Rossi");
        Docente d2 = new Docente("luigi@unisa.it", "Luigi", "Verdi");
        gd.aggiungiDocente(d1);
        gd.aggiungiDocente(d2);

        EsitoDocente e = gd.modificaDocente(d1, "Mario", "Rossi", "luigi@unisa.it");

        assertEquals(EsitoDocente.EMAIL_DUPLICATA, e);
        assertEquals(2, gd.listaOrdinata().size());
        assertEquals("mario@unisa.it", d1.getEmail());
    }
    
    @Test
    public void modificaDocenteNullTest() {
        EsitoDocente e = gd.modificaDocente(null, "Mario", "Rossi", "mario@unisa.it");
        assertEquals(EsitoDocente.DOCENTE_NULL, e);
    }

    @Test
    public void modificaDocenteInesistenteTest() {
        Docente d = new Docente("mario@unisa.it", "Mario", "Rossi");

        EsitoDocente e = gd.modificaDocente(d, "Luigi", "Verdi", "luigi@unisa.it");

        assertEquals(EsitoDocente.DOCENTE_INESISTENTE, e);
        assertTrue(gd.listaOrdinata().isEmpty());
    }

    @Test
    public void modificaSoloNomeCognomeStessaEmailTest() {
        Docente d = new Docente("mario@unisa.it", "Mario", "Rossi");
        gd.aggiungiDocente(d);

        EsitoDocente e = gd.modificaDocente(d, "Mario Alberto", "Rossi Bianchi", "MARIO@UNISA.IT");

        assertEquals(EsitoDocente.DOCENTE_OK, e);
        assertEquals("Mario Alberto", d.getNome());
        assertEquals("Rossi Bianchi", d.getCognome());
        assertEquals("MARIO@UNISA.IT", d.getEmail());
        assertEquals(1, gd.listaOrdinata().size());
    }

    @Test
    public void modificaEmailDuplicataCaseInsensitiveTest() {
        Docente d1 = new Docente("mario@unisa.it", "Mario", "Rossi");
        Docente d2 = new Docente("luigi@unisa.it", "Luigi", "Verdi");
        gd.aggiungiDocente(d1);
        gd.aggiungiDocente(d2);

        EsitoDocente e = gd.modificaDocente(d1, "Mario", "Rossi", "LUIGI@UNISA.IT");

        assertEquals(EsitoDocente.EMAIL_DUPLICATA, e);
        assertEquals("mario@unisa.it", d1.getEmail());
        assertEquals(2, gd.listaOrdinata().size());
    }

    @Test
    public void modificaConSpaziTrimTest() {
        Docente d = new Docente("mario@unisa.it", "Mario", "Rossi");
        gd.aggiungiDocente(d);

        EsitoDocente e = gd.modificaDocente(d, "  Marco  ", "  Neri  ", "  marco@unisa.it  ");

        assertEquals(EsitoDocente.DOCENTE_OK, e);
        assertEquals("Marco", d.getNome());
        assertEquals("Neri", d.getCognome());
        assertEquals("marco@unisa.it", d.getEmail());
    }
    
    @Test
    public void ricercaDocenteQueryNullTest() {
        Docente d = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        gd.aggiungiDocente(d);

        List<Docente> risultati = gd.ricercaDocente(null);

        assertNotNull(risultati);
        assertEquals(1, risultati.size());
    }

    @Test
    public void ricercaDocenteQueryVuotaOSoloSpaziTest() {
        Docente d = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        gd.aggiungiDocente(d);

        List<Docente> risultati = gd.ricercaDocente("   ");

        assertNotNull(risultati);
        assertEquals(1, risultati.size());
    }

    @Test
    public void ricercaDocentePerCognomeCaseInsensitiveTest() {
        Docente d1 = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        Docente d2 = new Docente("luigi.verdi@unisa.it", "Luigi", "Verdi");
        gd.aggiungiDocente(d1);
        gd.aggiungiDocente(d2);

        List<Docente> risultati = gd.ricercaDocente("  rOsS  ");

        assertEquals(1, risultati.size());
        assertTrue(risultati.contains(d1));
    }

    @Test
    public void ricercaDocentePerEmailParzialeTest() {
        Docente d1 = new Docente("m.rossi@unisa.it", "Mario", "Rossi");
        Docente d2 = new Docente("l.verdi@gmail.com", "Luigi", "Verdi");
        gd.aggiungiDocente(d1);
        gd.aggiungiDocente(d2);

        List<Docente> risultati = gd.ricercaDocente("@UNISA.IT");

        assertEquals(1, risultati.size());
        assertTrue(risultati.contains(d1));
    }

    @Test
    public void ricercaDocenteMatchMultipliTraCognomeEdEmailTest() {
        Docente d1 = new Docente("m.docente@unisa.it", "Mario", "Bianchi");
        Docente d2 = new Docente("a.bianchi@unisa.it", "Anna", "Neri");
        Docente d3 = new Docente("l.verdi@unisa.it", "Luigi", "Verdi");
        gd.aggiungiDocente(d1);
        gd.aggiungiDocente(d2);
        gd.aggiungiDocente(d3);

        List<Docente> risultati = gd.ricercaDocente("bianchi");

        assertEquals(2, risultati.size());
        assertTrue(risultati.contains(d1));
        assertTrue(risultati.contains(d2));
        assertFalse(risultati.contains(d3));
    }

    @Test
    public void ricercaDocenteNessunRisultatoTest() {
        Docente d1 = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        gd.aggiungiDocente(d1);

        List<Docente> risultati = gd.ricercaDocente("Esposito");

        assertNotNull(risultati);
        assertTrue(risultati.isEmpty());
    }
    
    @Test
    public void toStringTest(){
        assertNotNull(gd.toString());
    }
}
