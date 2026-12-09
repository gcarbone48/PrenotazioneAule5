/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazione5.test.gestori;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import it.unisa.diem.se.prenotazioneaule5.entities.Prenotazione;
import it.unisa.diem.se.prenotazioneaule5.entities.TipoAttivita;
import it.unisa.diem.se.prenotazioneaule5.gestori.EsitoPrenotazione;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestorePrenotazioni;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Giovanni
 */
public class GestorePrenotazioniTest {
    private GestorePrenotazioni gp;
    private Aula aula1, aula2;
    private Docente doc1, doc2;
    private LocalDate base; // data futura, per evitare prenotazioni scadute
    
    
    @BeforeEach
    public void setup(){
        gp = new GestorePrenotazioni();
        aula1 = new Aula("A01", "Aula P1", "Edificio F", "Piano Terra", 120);
        aula2 = new Aula("A02", "Laboratorio Informatica 1", "Edificio F3", "Primo Piano", 60);
        doc1 = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        doc2 = new Docente("luca.bianchi@unisa.it", "Luca", "Bianchi");
        base = LocalDate.now().plusDays(30);
    }
    
    //AGGIUNTA
    @Test
    public void aggiungiSingola(){
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(12, 30, 0), LocalTime.of(14, 30, 0), false);
        
        assertEquals(EsitoPrenotazione.PRENOTAZIONE_OK, gp.aggiungiPrenotazione(p));
        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
        assertTrue(gp.visualizzaPrenotazioniDefault().contains(p));
    }
    
    @Test
    public void aggiungiAulaOccupata() {
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(12, 30, 0), LocalTime.of(14, 30, 0), false);
        gp.aggiungiPrenotazione(p);
        Prenotazione conflitto = new Prenotazione(aula1, doc2, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(13, 30, 0), LocalTime.of(14, 30, 0), false);

        assertEquals(EsitoPrenotazione.AULA_OCCUPATA, gp.aggiungiPrenotazione(conflitto));
        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void aggiungiDocenteOccupata() {
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(12, 30, 0), LocalTime.of(14, 30, 0), false);
        gp.aggiungiPrenotazione(p);
        Prenotazione conflitto = new Prenotazione(aula2, doc1, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(13, 30, 0), LocalTime.of(14, 30, 0), false);

        assertEquals(EsitoPrenotazione.DOCENTE_OCCUPATO, gp.aggiungiPrenotazione(conflitto));
        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void aggiungiFasceAdiacenti(){
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(12, 30, 0), LocalTime.of(14, 30, 0), false);
        gp.aggiungiPrenotazione(p);
        Prenotazione p2 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(14, 30, 0), LocalTime.of(16, 30, 0), false);

        assertEquals(EsitoPrenotazione.PRENOTAZIONE_OK, gp.aggiungiPrenotazione(p2));
        assertEquals(2, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void aggiungiOrarioUgualeDocentiDiversi(){
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(12, 30, 0), LocalTime.of(14, 30, 0), false);
        gp.aggiungiPrenotazione(p);
        Prenotazione p2 = new Prenotazione(aula2, doc2, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(12, 30, 0), LocalTime.of(14, 30, 0), false);
        
        assertEquals(EsitoPrenotazione.PRENOTAZIONE_OK, gp.aggiungiPrenotazione(p2));
        assertEquals(2, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void aggiungiRicorrente() {
        Prenotazione serie = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE",
                base, base.plusDays(14), LocalTime.of(9, 0), LocalTime.of(11, 0), true);

        assertEquals(EsitoPrenotazione.PRENOTAZIONE_OK, gp.aggiungiPrenotazione(serie));

        List<Prenotazione> lista = gp.visualizzaPrenotazioniDefault();
        assertEquals(3, lista.size());
        assertEquals(base, lista.get(0).getDataInizio());
        assertEquals(base.plusWeeks(1), lista.get(1).getDataInizio());
        assertEquals(base.plusWeeks(2), lista.get(2).getDataInizio());
    }
    
    @Test
    public void aggiungiRicorrenteSettimanaIncompleta() {
        Prenotazione serie = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE",
                base, base.plusDays(10), LocalTime.of(9, 0), LocalTime.of(11, 0), true);

        gp.aggiungiPrenotazione(serie);

        assertEquals(2, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void aggiungiRicorrenteConflitto() {
        Prenotazione esistente = new Prenotazione(aula1, doc2, TipoAttivita.LEZIONE, "OOP",
                base.plusWeeks(2), base.plusWeeks(2), LocalTime.of(10, 0), LocalTime.of(12, 0), false);
        gp.aggiungiPrenotazione(esistente);

        Prenotazione serie = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE",
                base, base.plusDays(14), LocalTime.of(9, 0), LocalTime.of(11, 0), true);

        assertEquals(EsitoPrenotazione.AULA_OCCUPATA, gp.aggiungiPrenotazione(serie));
        // resta solo la prenotazione preesistente
        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
    //RIMOZIONE
    @Test
    public void rimuoviPrenotazioneTest() {
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(p);

        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(p, false);

        assertEquals(1, rimosse.size());
        assertTrue(rimosse.contains(p));
        assertTrue(gp.visualizzaPrenotazioniDefault().isEmpty());
    }
    
    @Test
    public void rimuoviNonPresente() {
        Prenotazione presente = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        Prenotazione nonPresente = new Prenotazione(aula2, doc2, TipoAttivita.LEZIONE, "Altro",
                base.plusDays(1), base.plusDays(1), LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(presente);

        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(nonPresente, false);

        assertNotNull(rimosse);
        assertTrue(rimosse.isEmpty());
        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void rimuoviRicorrenteSingolaOccorrenza(){
        
        Prenotazione serie = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(14), LocalTime.of(9, 0), LocalTime.of(11, 0), true);
        gp.aggiungiPrenotazione(serie);
        Prenotazione seconda = gp.visualizzaPrenotazioniDefault().get(1);

        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(seconda, false);

        assertEquals(1, rimosse.size());
        assertEquals(2, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void rimuoviRicorrenzeSuccessive(){
        Prenotazione serie = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(21), LocalTime.of(9, 0), LocalTime.of(11, 0), true);
        gp.aggiungiPrenotazione(serie);
        Prenotazione seconda = gp.visualizzaPrenotazioniDefault().get(1);

        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(seconda, true);

        assertEquals(3, rimosse.size());
        List<Prenotazione> rimaste = gp.visualizzaPrenotazioniDefault();
        assertEquals(1, rimaste.size());
        assertEquals(base, rimaste.get(0).getDataInizio());
    }
    
    @Test
    public void rimuoviTutteOccorrenze(){
        Prenotazione serie = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(21), LocalTime.of(9, 0), LocalTime.of(11, 0), true);
        gp.aggiungiPrenotazione(serie);
        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(serie, true);
        assertEquals(4, rimosse.size());
        assertTrue(gp.visualizzaPrenotazioniDefault().isEmpty());
    }
    
    @Test
    public void rimuoviUltimaOccorrenza(){
        Prenotazione serie = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(21), LocalTime.of(9, 0), LocalTime.of(11, 0), true);
        gp.aggiungiPrenotazione(serie); 
        Prenotazione ultima = gp.visualizzaPrenotazioniDefault().get(3);
        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(ultima, true);
        
        assertEquals(1, rimosse.size());
        assertEquals(3, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void rimuoviSingolaTrue(){
        Prenotazione serie = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(serie); 
        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(serie, true);
        
        assertEquals(1, rimosse.size());
        assertTrue(gp.visualizzaPrenotazioniDefault().isEmpty());
    }
    
    @Test
    public void rimuoviDueSerie(){
        Prenotazione serieA = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(21), LocalTime.of(9, 0), LocalTime.of(11, 0), true);
        gp.aggiungiPrenotazione(serieA);
        Prenotazione serieB = new Prenotazione(aula2, doc2, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(21), LocalTime.of(9, 0), LocalTime.of(11, 0), true);
        gp.aggiungiPrenotazione(serieB);
        
        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(serieA, true);
        assertEquals(4, rimosse.size());
        assertEquals(4, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void rimuoviPrenotazioniAulaTest(){
        Prenotazione a = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        Prenotazione b = new Prenotazione(aula1, doc2, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(1), base.plusDays(1), LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        Prenotazione altra = new Prenotazione(aula2, doc1, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(2), base.plusDays(2), LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(a);
        gp.aggiungiPrenotazione(b);
        gp.aggiungiPrenotazione(altra);

        List<Prenotazione> rimosse = gp.rimuoviPrenotazioniAula(aula1);

        assertEquals(2, rimosse.size()); //a e b
        List<Prenotazione> rimaste = gp.visualizzaPrenotazioniDefault();
        assertEquals(1, rimaste.size()); //altra
        assertTrue(rimaste.contains(altra));
    }
    
    @Test
    public void rimuoviPrenotazioniAulaNessuna(){
        Prenotazione a = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(a);
        
        List<Prenotazione> rimosse = gp.rimuoviPrenotazioniAula(aula2);
        assertTrue(rimosse.isEmpty());
        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void rimuoviPrenotazioneDocenteTest(){
        Prenotazione a = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        Prenotazione b = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(1), base.plusDays(1), LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        Prenotazione altra = new Prenotazione(aula1, doc2, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(2), base.plusDays(2), LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(a);
        gp.aggiungiPrenotazione(b);
        gp.aggiungiPrenotazione(altra);
        
        List<Prenotazione> rimosse = gp.rimuoviPrenotazioniDocente(doc1);
        assertEquals(2, rimosse.size());
        List<Prenotazione> rimaste = gp.visualizzaPrenotazioniDefault();
        assertEquals(1, rimaste.size());
        assertTrue(rimaste.contains(altra));    
    }
    
    @Test
    public void rimuoviDocenteNull(){
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(p);

        assertTrue(gp.rimuoviPrenotazioniDocente(null).isEmpty());
        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
    //RIMOZIONE SCADUTE
    @Test
    public void rimuoviPrenotazioniScaduteTest(){
        LocalDate ieri = LocalDate.now().minusDays(2);
        Prenotazione passata = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                ieri, ieri, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        Prenotazione futura = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(passata);
        gp.aggiungiPrenotazione(futura);

        gp.rimuoviPrenotazioniScadute();

        List<Prenotazione> rimaste = gp.filtraPrenotazioni(aula1, null);
        assertEquals(1, rimaste.size());
        assertTrue(rimaste.contains(futura));
    }
    
    @Test
    public void rimuoviNessunaScaduta(){
        Prenotazione p1 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        Prenotazione p2 = new Prenotazione(aula2, doc2, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(3), base.plusDays(3), LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(p1);
        gp.aggiungiPrenotazione(p2);

        gp.rimuoviPrenotazioniScadute();

        assertEquals(2, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void rimuoviPrenotazioneBreve(){

        Assumptions.assumeTrue(LocalTime.now().isAfter(LocalTime.of(0, 30))
                && LocalTime.now().isBefore(LocalTime.of(23, 58)));

        LocalDate oggi = LocalDate.now();
        Prenotazione lunga = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                oggi, oggi, LocalTime.of(0, 0), LocalTime.of(23, 59), false);
        Prenotazione breve = new Prenotazione(aula2, doc2, TipoAttivita.LEZIONE, "Corso",
                oggi, oggi, LocalTime.of(0, 10), LocalTime.of(0, 20), false);
        gp.aggiungiPrenotazione(lunga);
        gp.aggiungiPrenotazione(breve);

        gp.rimuoviPrenotazioniScadute();

        assertEquals(1, gp.filtraPrenotazioni(aula1, null).size());
        assertTrue(gp.filtraPrenotazioni(aula2, null).isEmpty());
    }
    
    //AULA DISPONIBILE
    @Test
    public void isAulaDisponibileTest(){
        assertTrue(gp.isAulaDisponibile(aula1, base, LocalTime.of(9,0), LocalTime.of(11, 0)));
    }
    
    @Test
    public void isAulaDisponibileSovrapposizione() {
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));

        assertFalse(gp.isAulaDisponibile(aula1, base, LocalTime.of(10, 0), LocalTime.of(12, 0)));
        assertFalse(gp.isAulaDisponibile(aula1, base, LocalTime.of(8, 0), LocalTime.of(10, 0)));
    }
    
    @Test
    public void isAulaDisponibileAdiacenti() {
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));

        assertTrue(gp.isAulaDisponibile(aula1, base, LocalTime.of(11, 0), LocalTime.of(13, 0)));
        assertTrue(gp.isAulaDisponibile(aula1, base, LocalTime.of(7, 0), LocalTime.of(9, 0)));
    }
    
    @Test
    public void isAulaDisponibileAltra() {
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));

        assertTrue(gp.isAulaDisponibile(aula2, base, LocalTime.of(9, 0), LocalTime.of(11, 0)));
        assertTrue(gp.isAulaDisponibile(aula1, base.plusDays(1), LocalTime.of(9, 0), LocalTime.of(11, 0)));
    }
    
    //DOCENTE DISPONIBILE
    @Test
    public void isDocenteDisponibileTest(){
        assertTrue(gp.isDocenteDisponibile(doc1, base, LocalTime.of(9,0), LocalTime.of(11, 0)));
    }
    
    @Test
    public void isDocenteDisponibileSovrapposizione() {
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));

        assertFalse(gp.isDocenteDisponibile(doc1, base, LocalTime.of(10, 0), LocalTime.of(12, 0)));
        assertFalse(gp.isDocenteDisponibile(doc1, base, LocalTime.of(8, 0), LocalTime.of(10, 0)));
        assertFalse(gp.isDocenteDisponibile(doc1, base, LocalTime.of(9, 0), LocalTime.of(11, 0)));
    }

    @Test
    public void isDocenteDisponibileAdiacenti() {
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));

        assertTrue(gp.isDocenteDisponibile(doc1, base, LocalTime.of(11, 0), LocalTime.of(13, 0)));
        assertTrue(gp.isDocenteDisponibile(doc1, base, LocalTime.of(7, 0), LocalTime.of(9, 0)));
    }

    @Test
    public void isDocenteDisponibileAltro() {
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));

        assertTrue(gp.isDocenteDisponibile(doc2, base, LocalTime.of(9, 0), LocalTime.of(11, 0)));
        assertTrue(gp.isDocenteDisponibile(doc1, base.plusDays(1), LocalTime.of(9, 0), LocalTime.of(11, 0)));
    }
    
    //RIPRISTINA PRENOTAZIONI
    @Test
    public void ripristinaPrenotazioniTest() {
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));

        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void ripristinaDopoRimozione() {
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(p);
        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(p, false);
        assertTrue(gp.visualizzaPrenotazioniDefault().isEmpty());

        gp.ripristinaPrenotazioni(rimosse);

        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
        assertTrue(gp.visualizzaPrenotazioniDefault().contains(p));
    }
    
    @Test
    public void ripristinaRimozioneSerie() {
        Prenotazione serie = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(14), LocalTime.of(9, 0), LocalTime.of(11, 0), true);
        gp.aggiungiPrenotazione(serie);
        List<Prenotazione> prima = new LinkedList<>(gp.visualizzaPrenotazioniDefault());
        List<Prenotazione> rimosse = gp.rimuoviPrenotazione(serie, true);

        gp.ripristinaPrenotazioni(rimosse);

        assertEquals(prima, gp.visualizzaPrenotazioniDefault());
    }
    
    @Test
    public void ripristinaRimozioneAula(){
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc2, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(1), base.plusDays(1), LocalTime.of(9, 0), LocalTime.of(11, 0), false));
        List<Prenotazione> iniziale = gp.visualizzaPrenotazioniDefault();
        List<Prenotazione> rimosse = gp.rimuoviPrenotazioniAula(aula1);

        gp.ripristinaPrenotazioni(rimosse);

        assertEquals(iniziale, gp.visualizzaPrenotazioniDefault());
        assertEquals(2, gp.visualizzaPrenotazioniDefault().size());
    }
    
    @Test
    public void ripristinaRimozioneDocenti(){
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(1), base.plusDays(1), LocalTime.of(9, 0), LocalTime.of(11, 0), false));
        List<Prenotazione> iniziale = gp.visualizzaPrenotazioniDefault();
        List<Prenotazione> rimosse = gp.rimuoviPrenotazioniDocente(doc1);

        gp.ripristinaPrenotazioni(rimosse);

        assertEquals(iniziale, gp.visualizzaPrenotazioniDefault());
        assertEquals(2, gp.visualizzaPrenotazioniDefault().size()); 
    }
    
    @Test
    public void ripristinaNull(){
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        List<Prenotazione> lista = new LinkedList<>();
        lista.add(null);
        lista.add(p);

        gp.ripristinaPrenotazioni(lista);

        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
    //VISUALIZZA PRENOTAZIONI
    @Test
    public void visualizzaPrenotazioniOrdinate(){
        Prenotazione p1 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(8, 0), LocalTime.of(9, 0), false);
        Prenotazione p2 = new Prenotazione(aula2, doc2, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(14, 0), LocalTime.of(15, 0), false);
        Prenotazione p3 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(1), base.plusDays(1), LocalTime.of(9, 0), LocalTime.of(10, 0), false);
        
        gp.aggiungiPrenotazione(p3);
        gp.aggiungiPrenotazione(p2);
        gp.aggiungiPrenotazione(p1);

        List<Prenotazione> list = new LinkedList<>();
        list.add(p1);
        list.add(p2);
        list.add(p3);
        
        assertEquals(list, gp.visualizzaPrenotazioniDefault());
    }
    
    @Test
    public void visualizzaNoGiorniPassati() {
        LocalDate ieri = LocalDate.now().minusDays(1);
        Prenotazione passata = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                ieri, ieri, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        Prenotazione futura = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        gp.aggiungiPrenotazione(passata);
        gp.aggiungiPrenotazione(futura);

        List<Prenotazione> lista = gp.visualizzaPrenotazioniDefault();
        assertEquals(1, lista.size());
        assertTrue(lista.contains(futura));
    }
    
    @Test
    public void visualizzaModificaLista(){
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));

        gp.visualizzaPrenotazioniDefault().clear();

        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
    //FILTRA
    @Test
    public void filtraNullTest(){
        
        gp.aggiungiPrenotazione(new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));
        
        gp.aggiungiPrenotazione(new Prenotazione(aula2, doc2, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false));
        
        List<Prenotazione> filtered = gp.filtraPrenotazioni(null, null);
        
        assertEquals(2, filtered.size());
        assertEquals(gp.visualizzaPrenotazioniDefault(), filtered);
    }
    
    @Test
    public void filtraAula(){
        
        Prenotazione p1 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        
        Prenotazione p2 = new Prenotazione(aula2, doc2, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        
        gp.aggiungiPrenotazione(p1);
        
        gp.aggiungiPrenotazione(p2);
        
        List<Prenotazione> filtered = gp.filtraPrenotazioni(null, doc1);
        
        assertEquals(1, filtered.size());
        assertEquals(filtered.get(0), p1);
    }
    
    @Test
    public void filtraAulaDocente(){
        Prenotazione p1 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        
        Prenotazione p2 = new Prenotazione(aula2, doc2, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        
        Prenotazione p3 = new Prenotazione(aula1, doc2, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(1), base.plusDays(1), LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        
        gp.aggiungiPrenotazione(p1);
        
        gp.aggiungiPrenotazione(p2);
        
        gp.aggiungiPrenotazione(p3);
        
        List<Prenotazione> filtered = gp.filtraPrenotazioni(aula1, doc1);
        
        assertEquals(1, filtered.size());
        assertEquals(p1, filtered.get(0));
    }
    
    @Test
    public void filtraNoRisultati(){
        Prenotazione p1 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11, 0), false);
        
        gp.aggiungiPrenotazione(p1);
        
        assertTrue(gp.filtraPrenotazioni(aula2, null).isEmpty());
        assertTrue(gp.filtraPrenotazioni(null, doc2).isEmpty());
        assertTrue(gp.filtraPrenotazioni(aula2, doc2).isEmpty());
    }
    
    @Test
    public void filtraOrdinamento(){
        
        Prenotazione p1 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(8, 0), LocalTime.of(9, 0), false);
        Prenotazione p2 = new Prenotazione(aula1, doc2, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(14, 0), LocalTime.of(15, 0), false);
        Prenotazione p3 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(2), base.plusDays(2), LocalTime.of(9, 0), LocalTime.of(10, 0), false);
        gp.aggiungiPrenotazione(p3);
        gp.aggiungiPrenotazione(p2);
        gp.aggiungiPrenotazione(p1);

        List<Prenotazione> list = new LinkedList<>();
        
        list.add(p1);
        list.add(p2);
        list.add(p3);
        
        assertEquals(list, gp.filtraPrenotazioni(aula1, null));
    }
    
    //toString
    @Test
    public void toStringTest(){
        assertNotNull(gp.toString());
    }
    
}

