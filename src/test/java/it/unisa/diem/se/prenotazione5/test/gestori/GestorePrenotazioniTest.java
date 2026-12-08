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
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
    
    public void aggiungiFasceAdiacenti(){
        Prenotazione p = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(12, 30, 0), LocalTime.of(14, 30, 0), false);
        gp.aggiungiPrenotazione(p);
        Prenotazione p2 = new Prenotazione(aula1, doc1, TipoAttivita.LEZIONE, "SE", base, base, LocalTime.of(14, 30, 0), LocalTime.of(16, 30, 0), false);

        assertEquals(EsitoPrenotazione.PRENOTAZIONE_OK, gp.aggiungiPrenotazione(p2));
        assertEquals(1, gp.visualizzaPrenotazioniDefault().size());
    }
    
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
    
    
    
}
