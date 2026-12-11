/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazione5.test.mangers;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import it.unisa.diem.se.prenotazioneaule5.entities.Prenotazione;
import it.unisa.diem.se.prenotazioneaule5.entities.TipoAttivita;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestoreAule;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestoreDocenti;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestorePrenotazioni;
import it.unisa.diem.se.prenotazioneaule5.managers.FileManager;
import it.unisa.diem.se.prenotazioneaule5.managers.eccezioni.LetturaException;
import it.unisa.diem.se.prenotazioneaule5.managers.eccezioni.ScritturaException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author Giovanni
 */
public class FileManagerTest {
       
    @TempDir
    Path dir; //directory temporanea gestita da JUnit

    private String base;      // percorso base passato al FileManager
    private FileManager fm;

    private Aula a1, a2;
    private Docente d1, d2;
    private LocalDate data;   // data futura: le prenotazioni non risultano scadute
    
    
    @BeforeEach
    public void setup(){
        base = dir.resolve("archivio").toString();
        fm = new FileManager(base);

        a1 = new Aula("AA0001", "Aula P1", "Edificio F", "Piano Terra", 120);
        a2 = new Aula("AA0002", "Aula P2", "Edificio E", "Primo Piano", 70);
        d1 = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        d2 = new Docente("luca.bianchi@unisa.it", "Luca", "Bianchi");

        data = LocalDate.now().plusDays(30);
    }
    
    //anche in questo caso servono dei metodi per simulare problemi di lettura
    
    
    /** Scrive un oggetto serializzato nel file indicato
     Serve a costruire file non leggibili
     */
    private void scriviOggetto(String percorsoFile, Object oggetto) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(percorsoFile))) {
            oos.writeObject(oggetto);
        }
    }
    
    //test costruttore e lancio delle eccezioni

    @Test
    public void costruttorePathNull() {
        assertThrows(IllegalArgumentException.class, () -> new FileManager(null));
    }

    @Test
    public void salvaAuleNull() {
        assertThrows(IllegalArgumentException.class, () -> fm.salvaAule(null));
    }

    @Test
    public void salvaDocentiNull() {
        assertThrows(IllegalArgumentException.class, () -> fm.salvaDocenti(null));
    }

    @Test
    public void salvaPrenotazioniNull() {
        assertThrows(IllegalArgumentException.class, () -> fm.salvaPrenotazioni(null));
    }

    @Test
    public void salvaTuttoGANull() {
        assertThrows(IllegalArgumentException.class,
                () -> fm.salvaTutto(null, new GestoreDocenti(), new GestorePrenotazioni()));
    }

    @Test
    public void salvaTuttoGDNull() {
        assertThrows(IllegalArgumentException.class,
                () -> fm.salvaTutto(new GestoreAule(), null, new GestorePrenotazioni()));
    }

    @Test
    public void salvaTuttoGPNull() {
        assertThrows(IllegalArgumentException.class,
                () -> fm.salvaTutto(new GestoreAule(), new GestoreDocenti(), null));
    }
    
    //caricamento file inesistenti

    @Test
    public void caricaAuleFileInesistente() throws Exception {
        GestoreAule ga = fm.caricaAule();

        assertNotNull(ga);
        assertTrue(ga.getAule().isEmpty());
    }
    
    @Test
    public void caricaDocentiFileInesistente() throws Exception {
        GestoreDocenti gd = fm.caricaDocenti();

        assertNotNull(gd);
        assertTrue(gd.listaOrdinata().isEmpty());
    }
    
    @Test
    public void caricaPrenotazioniFileInesistente() throws Exception {
        GestorePrenotazioni gp = fm.caricaPrenotazioni();

        assertNotNull(gp);
        assertTrue(gp.visualizzaPrenotazioniDefault().isEmpty());
    }
    
    /*salvataggio e caricamento
    questi metodi non sono molto granulari, ma scrittura e lettura vanno
    testati necessariamente insieme
    */
    
    //aule
    @Test
    public void salvaCaricaAuleTest() throws Exception{
        GestoreAule ga = new GestoreAule();
        ga.aggiungiAula(a1);
        ga.aggiungiAula(a2);

        fm.salvaAule(ga);
        GestoreAule caricato = fm.caricaAule();

        assertEquals(2, caricato.getAule().size());
        Aula letta = caricato.ricercaId("AA0001");
        assertNotNull(letta);
        assertEquals("Aula P1", letta.getNome());
        assertEquals("Edificio F", letta.getEdificio());
        assertEquals("Piano Terra", letta.getPiano());
        assertEquals(120, letta.getCapienza());
        assertNotNull(caricato.ricercaId("AA0002"));
    }
    
    @Test
    public void salvaCaricaAuleVuoto() throws Exception{
        fm.salvaAule(new GestoreAule());
        
        assertTrue(fm.caricaAule().getAule().isEmpty());
    }
    
    //docenti

    @Test
    public void salvaCaricaDocentiTest() throws Exception{
        GestoreDocenti gd = new GestoreDocenti();
        gd.aggiungiDocente(d1);
        gd.aggiungiDocente(d2);

        fm.salvaDocenti(gd);
        GestoreDocenti caricato = fm.caricaDocenti();

        List<Docente> lista = caricato.listaOrdinata();
        assertEquals(2, lista.size());
        // ordinati per cognome: Bianchi prima di Rossi
        assertEquals("luca.bianchi@unisa.it", lista.get(0).getEmail());
        assertEquals("Luca", lista.get(0).getNome());
        assertEquals("Bianchi", lista.get(0).getCognome());
        assertEquals("mario.rossi@unisa.it", lista.get(1).getEmail());
    }
    
    @Test
    public void salvaCaricaDocentiVuoto() throws Exception{
        fm.salvaDocenti(new GestoreDocenti());
        
        assertTrue(fm.caricaDocenti().listaOrdinata().isEmpty());
    }
    
    //prenotazioni
    
    @Test
    public void salvaCaricaPrenotazioniSingola() throws Exception {
        GestorePrenotazioni gp = new GestorePrenotazioni();
        Prenotazione singola = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                data, data, LocalTime.of(9,0), LocalTime.of(11,0), false);
        gp.aggiungiPrenotazione(singola);

        fm.salvaPrenotazioni(gp);
        List<Prenotazione> lette = fm.caricaPrenotazioni().visualizzaPrenotazioniDefault();

        assertEquals(1, lette.size());
        Prenotazione letta = lette.get(0);
        assertEquals(data, letta.getDataInizio());
        assertEquals(LocalTime.of(9,0), letta.getOraInizio());
        assertEquals(LocalTime.of(11,0), letta.getOraFine());
        assertEquals("Corso", letta.getNomeAttivita());
        assertEquals("AA0001", letta.getAula().getId());
        assertEquals("mario.rossi@unisa.it", letta.getDocente().getEmail());
        assertFalse(letta.isRicorrente());
        assertEquals(singola.getIdSerie(), letta.getIdSerie());
    }
    
    @Test
    public void salvaCaricaPrenotazioniSerie() throws Exception {
        GestorePrenotazioni gp = new GestorePrenotazioni();
        Prenotazione serie = new Prenotazione(a2, d2, TipoAttivita.LEZIONE, "Seminario",
                data, data.plusDays(14), LocalTime.of(14, 0), LocalTime.of(16, 0), true); // 3 occorrenze
        gp.aggiungiPrenotazione(serie);

        fm.salvaPrenotazioni(gp);
        List<Prenotazione> lette = fm.caricaPrenotazioni().visualizzaPrenotazioniDefault();

        assertEquals(3, lette.size());
        assertEquals(data, lette.get(0).getDataInizio());
        assertEquals(data.plusWeeks(1), lette.get(1).getDataInizio());
        assertEquals(data.plusWeeks(2), lette.get(2).getDataInizio());
        for (Prenotazione letta : lette) {
            assertTrue(letta.isRicorrente());
            assertEquals(serie.getIdSerie(), letta.getIdSerie());
        }
    }
    
    @Test
    public void salvaCaricaPrenotazioniVuoto() throws Exception {
        fm.salvaPrenotazioni(new GestorePrenotazioni());

        assertTrue(fm.caricaPrenotazioni().visualizzaPrenotazioniDefault().isEmpty());
    }
    
    
}
