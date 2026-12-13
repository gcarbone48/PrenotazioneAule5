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
import it.unisa.diem.se.prenotazioneaule5.managers.EsitoTm;
import it.unisa.diem.se.prenotazioneaule5.managers.TaskManager;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.nio.file.Path;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.io.TempDir;

/**
 *
 * @author Giovanni
 */
public class TaskManagerTest {
    @TempDir
    Path dir; //cartella temporanea gestita da JUnit

    private Path cartellaDati;
    private String percorso;
    private TaskManager tm;

    private Aula a1, a2, a3;
    private Docente d1, d2, d3;
    private LocalDate base;
    
    @BeforeEach
    public void setup() throws IOException{
        cartellaDati = dir.resolve("dati");
        Files.createDirectory(cartellaDati);
        percorso = cartellaDati.resolve("archivio.dat").toString();
        tm = new TaskManager(percorso);
        a1 = new Aula("AA0001", "Aula P1", "Edificio F", "Piano Terra", 120);
        a2 = new Aula("AA0002", "Aula P2", "Edificio E", "Primo Piano", 70);
        a3 = new Aula("AA0003", "Aula P3", "Edificio A", "Secondo Piano", 100);

        d1 = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        d2 = new Docente("luca.bianchi@unisa.it", "Luca", "Bianchi");
        d3 = new Docente("anna.bianchi@unisa.it", "Anna", "Bianchi");

        base = LocalDate.now().plusDays(30);
    }
    
    /*
    In questo package di test è necessario implementare dei metodi helper
    per simulare errori quali scrittura fallita su file e simili...
    */
    
    //metodo che blocca la scrittura sul file del taskManager
    private TaskManager taskManagerNonScrive() throws IOException {
        Path file = Files.createFile(dir.resolve("file.txt"));
        return new TaskManager(file.resolve("archivio.dat").toString());
    }
    
    //metodo che rompe i salvataggi
    private void rompiSalvataggio() throws IOException {
        try (Stream<Path> s = Files.walk(cartellaDati)) {
            s.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        }
        Files.createFile(cartellaDati);
    }
    
    //aggiungi aula
    @Test
    public void aggiungiAulaTmTest(){
        assertEquals(EsitoTm.SUCCESS, tm.aggiungiAulaTm(a1));
        assertEquals(1, tm.getListaAule().size());
        
        assertTrue(tm.getListaAule().contains(a1));
    }
    
    @Test
    public void aggiungiAulaNull(){
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.aggiungiAulaTm(null));
        assertTrue(tm.getListaAule().isEmpty());
    }
    
    @Test
    public void aggiungiAulaIdDuplicato(){
        tm.aggiungiAulaTm(a1);
        Aula stessoId = new Aula("AA0001", "Altra aula", "Edificio X", "Piano Terra", 30);

        assertEquals(EsitoTm.ID_DUPLICATO, tm.aggiungiAulaTm(stessoId));
        assertEquals(1, tm.getListaAule().size());
    }
    
    @Test
    public void aggiungiAulaErroreScrittura() throws Exception{
        TaskManager errore = taskManagerNonScrive();

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, errore.aggiungiAulaTm(a1));
        assertTrue(errore.getListaAule().isEmpty());
    }
    
    //modifica aula
    @Test
    public void modificaAulaTmTest(){
        tm.aggiungiAulaTm(a1);
        Aula nuova = new Aula("AA0001", "Aula nuova", "Edificio G", "1", 100);
        
        assertEquals(EsitoTm.SUCCESS, tm.modificaAulaTm("AA0001", nuova));
        assertEquals(1, tm.getListaAule().size());
        assertEquals("Aula nuova", tm.getListaAule().get(0).getNome());
    }
    
    
    @Test
    public void modificaAulaCambioId(){
        tm.aggiungiAulaTm(a1);
        Aula nuova = new Aula("AB0001", "Aula nuova", "Edificio G", "1", 100);
        
        assertEquals(EsitoTm.SUCCESS, tm.modificaAulaTm(a1.getId(), nuova));
        assertEquals(1, tm.getListaAule().size());
        assertEquals("AB0001", tm.getListaAule().get(0).getId());
    }
    
    @Test
    public void modificaAulaInesistente(){
        Aula nuova = new Aula("AB0001", "Aula nuova", "Edificio G", "1", 100);
        
        assertEquals(EsitoTm.NON_TROVATO, tm.modificaAulaTm(a1.getId(), nuova));
    }
    
    @Test
    public void modificaAulaIdDuplicato(){
        tm.aggiungiAulaTm(a1);
        tm.aggiungiAulaTm(a2);
        
        Aula nuova = new Aula("AA0002", "Aula nuova", "Edificio G", "1", 100);
        
        assertEquals(EsitoTm.ID_DUPLICATO, tm.modificaAulaTm(a1.getId(), nuova));
        assertEquals(1, tm.filtraAuleCodice("AA0001").size());
        assertEquals("Aula P1", tm.filtraAuleCodice("AA0001").get(0).getNome());
    }
    
    @Test
    public void modificaAulaParametriNull() {
        tm.aggiungiAulaTm(a1);
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.modificaAulaTm(null, a1));
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.modificaAulaTm("AA0001", null));
    }
    
    @Test
    public void modificaAulaFallimentoRollback() throws Exception{
        tm.aggiungiAulaTm(a1);
        rompiSalvataggio();
        Aula nuova = new Aula("AB0001", "Aula Nuova", "Edificio G", "Primo Piano", 80);

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, tm.modificaAulaTm("AA0001", nuova));

        assertTrue(tm.filtraAuleCodice("AB0001").isEmpty());
        List<Aula> ripristinata = tm.filtraAuleCodice("AA0001");
        assertEquals(1, ripristinata.size());
        assertEquals("Aula P1", ripristinata.get(0).getNome());
        assertEquals(120, ripristinata.get(0).getCapienza());
    }
    
    //hardCancel aule
    @Test
    public void hardCancelAulaTest(){
        tm.aggiungiAulaTm(a1);
        tm.aggiungiAulaTm(a2);
        tm.aggiungiDocenteTm(d1);
        Prenotazione pa1 = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        Prenotazione pa2 = new Prenotazione(a2, d2, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        
        tm.aggiungiPrenotazioneTm(pa1);
        tm.aggiungiPrenotazioneTm(pa2);
        
        assertEquals(EsitoTm.SUCCESS, tm.hardCancelAula(a1));
        assertEquals(1, tm.getListaAule().size());
        assertTrue(tm.getListaAule().contains(a2));
        
        List<Prenotazione> rimaste = tm.getListaPrenotazioniAttive();
        assertEquals(1, rimaste.size());
        assertTrue(rimaste.contains(pa2));
    }
    
    @Test
    public void hardCancelAulaNull(){
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.hardCancelAula(null));
    }
    
    @Test
    public void hardCancelAulaAssente(){
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.hardCancelAula(a1));
    }
    
    @Test
    public void hardCancelRollback() throws Exception{
        tm.aggiungiAulaTm(a1);
        tm.aggiungiDocenteTm(d1);
        Prenotazione p = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        tm.aggiungiPrenotazioneTm(p);
        rompiSalvataggio();

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, tm.hardCancelAula(a1));

        assertEquals(1, tm.getListaAule().size());
        assertEquals(1, tm.getListaPrenotazioniAttive().size());
        assertTrue(tm.getListaPrenotazioniAttive().contains(p));
    }
    
    //docenti
    
    //aggiunta
    @Test
    public void aggiungiDocenteTmTest(){
        assertEquals(EsitoTm.SUCCESS, tm.aggiungiDocenteTm(d1));
        assertEquals(1, tm.getListaDocenti().size());
        assertTrue(tm.getListaDocenti().contains(d1));
    }
    
    @Test
    public void aggiungiDocenteNull(){
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.aggiungiDocenteTm(null));
    }
    
    @Test
    public void aggiungiDocenteMailDuplicata(){
        tm.aggiungiDocenteTm(d1);
        Docente stessaEmail = new Docente( "mario.rossi@unisa.it", "Altro", "Nome");

        assertEquals(EsitoTm.EMAIL_DUPLICATA, tm.aggiungiDocenteTm(stessaEmail));
        assertEquals(1, tm.getListaDocenti().size());
    }
    
    @Test
    public void aggiungiDocenteMailDuplicataCI(){
        tm.aggiungiDocenteTm(d1);
        Docente stessaEmail = new Docente( "MARIO.ROSSI@unisa.it", "Altro", "Nome");

        assertEquals(EsitoTm.EMAIL_DUPLICATA, tm.aggiungiDocenteTm(stessaEmail));
        assertEquals(1, tm.getListaDocenti().size());
    }
    
    @Test
    public void aggiungiDocenteErroreScrittura() throws Exception{
        TaskManager rotto = taskManagerNonScrive();
        
        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, rotto.aggiungiDocenteTm(d1));
        assertTrue(rotto.getListaDocenti().isEmpty());
    }
    
    //modifica docenti
    @Test
    public void modificaDocenteTest() {
        tm.aggiungiDocenteTm(d1);
        Docente nuovo = new Docente("mario.rossi@unisa.it", "Mario", "Verdi");

        assertEquals(EsitoTm.SUCCESS, tm.modificaDocenteTm(d1, nuovo));

        assertEquals(1, tm.getListaDocenti().size());
        assertEquals(1, tm.cercaDocenti("verdi").size());
    }
    
    @Test
    public void modificaDocenteEmail(){
        tm.aggiungiDocenteTm(d1);
        Docente nuovo = new Docente("mario.verdi@unisa.it", "Mario", "Verdi");
        
        assertEquals(EsitoTm.SUCCESS, tm.modificaDocenteTm(d1, nuovo));
        assertEquals(1, tm.getListaDocenti().size());
        assertEquals(1, tm.cercaDocenti("verdi").size());
    }
    
    @Test
    public void modificaDocenteInesistente(){
        Docente nuovo = new Docente("mario.verdi@unisa.it", "Mario", "Verdi");
        assertEquals(EsitoTm.NON_TROVATO, tm.modificaDocenteTm(d1, nuovo));
    }
    
    @Test
    public void modificaDocenteNull(){
        tm.aggiungiDocenteTm(d1);
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.modificaDocenteTm(null, d1));
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.modificaDocenteTm(d1, null));
    }
    
    @Test
    public void modificaDocenteEmailDuplicata(){
        tm.aggiungiDocenteTm(d1);
        tm.aggiungiDocenteTm(d2);
        Docente maild2 = new Docente("luca.bianchi@unisa.it", "Mario", "Rossi");
        
        assertEquals(EsitoTm.EMAIL_DUPLICATA, tm.modificaDocenteTm(d1, maild2));
        assertEquals(1, tm.cercaDocenti("mario.rossi@unisa.it").size());
        assertEquals(1, tm.cercaDocenti("luca.bianchi@unisa.it").size());
    }
    
    @Test
    public void modificaDocenteErroreScrittura() throws IOException {
        tm.aggiungiDocenteTm(d1);
        rompiSalvataggio();
        Docente nuovo = new Docente("mario.verdi@unisa.it", "Mario", "Verdi");

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, tm.modificaDocenteTm(d1, nuovo));

        assertTrue(tm.cercaDocenti("verdi").isEmpty());
        assertEquals(1, tm.cercaDocenti("rossi").size());
        assertEquals("mario.rossi@unisa.it", tm.cercaDocenti("rossi").get(0).getEmail());
    }
    
    //hardCancel docenti
    @Test
    public void hardCancelDocentiTest(){
        tm.aggiungiDocenteTm(d1);
        tm.aggiungiDocenteTm(d2);
        tm.aggiungiAulaTm(a1);
        
        Prenotazione pd1 = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        Prenotazione pd2 = new Prenotazione(a1, d2, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(1), base.plusDays(1),LocalTime.of(9,0) , LocalTime.of(11,0), false);
        tm.aggiungiPrenotazioneTm(pd1);
        tm.aggiungiPrenotazioneTm(pd2);

        assertEquals(EsitoTm.SUCCESS, tm.hardCancelDocente(d1));

        assertEquals(1, tm.getListaDocenti().size());
        assertTrue(tm.getListaDocenti().contains(d2));
        assertEquals(1, tm.getListaPrenotazioniAttive().size());
        assertTrue(tm.getListaPrenotazioniAttive().contains(pd2));
    }
    
    @Test
    public void hardCancelDocenteNull() {
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.hardCancelDocente(null));
    }
    
    @Test
    public void hardCancelDocenteInesistente() {
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.hardCancelDocente(d1));
    }
    
    @Test
    public void hardCancelDocenteErroreScrittura() throws IOException {
        tm.aggiungiAulaTm(a1);
        tm.aggiungiDocenteTm(d1);
        Prenotazione p = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(9,0), false);
        tm.aggiungiPrenotazioneTm(p);
        rompiSalvataggio();

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, tm.hardCancelDocente(d1));

        assertEquals(1, tm.getListaDocenti().size());
        assertEquals(1, tm.getListaPrenotazioniAttive().size());
        assertTrue(tm.getListaPrenotazioniAttive().contains(p));
    }
    
    @Test
    public void getListaDocentiOrdinata() {
        tm.aggiungiDocenteTm(d1); // Rossi Mario
        tm.aggiungiDocenteTm(d2); // Bianchi Luca
        tm.aggiungiDocenteTm(d3); // Bianchi Anna

        List<Docente> docenti = new LinkedList<>();
        
        docenti.add(d3);
        docenti.add(d2);
        docenti.add(d1);
        
        assertEquals(docenti, tm.getListaDocenti());
    }
    
    //cerca docenti
    
    @Test
    public void cercaDocentiNull() {
        tm.aggiungiDocenteTm(d1);
        tm.aggiungiDocenteTm(d2);

        assertEquals(2, tm.cercaDocenti(null).size());
    }
    
    @Test
    public void cercaDocentiCognome() {
        tm.aggiungiDocenteTm(d1);
        tm.aggiungiDocenteTm(d2);
        tm.aggiungiDocenteTm(d3);

        assertEquals(2, tm.cercaDocenti("bianchi").size());
        assertEquals(1, tm.cercaDocenti("rossi").size());
        assertTrue(tm.cercaDocenti("zzz").isEmpty());
    }
    
    //prenotazioni
    
    //aggiungi prenotazione

    @Test
    public void aggiungiPrenotazioneTest() {
        Prenotazione p = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9, 0), LocalTime.of(11,0), false);

        assertEquals(EsitoTm.SUCCESS, tm.aggiungiPrenotazioneTm(p));
        assertEquals(1, tm.getListaPrenotazioniAttive().size());
        assertTrue(tm.getListaPrenotazioniAttive().contains(p));
    }
    
    @Test
    public void aggiungiPrenotazioneNull() {
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.aggiungiPrenotazioneTm(null));
    }
    
    @Test
    public void aggiungiPrenotazioneAulaOccupata() {
        Prenotazione p1 = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        Prenotazione p2 = new Prenotazione(a1, d2, TipoAttivita.LEZIONE, "Altro",
                base, base, LocalTime.of(10,0), LocalTime.of(12,0), false);
        tm.aggiungiPrenotazioneTm(p1);

        assertEquals(EsitoTm.AULA_OCCUPATA, tm.aggiungiPrenotazioneTm(p2));
        assertEquals(1, tm.getListaPrenotazioniAttive().size());
    }
    
    @Test
    public void aggiungiPrenotazioneDocenteOccupato() {
        Prenotazione p1 = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        Prenotazione p2 = new Prenotazione(a2, d1, TipoAttivita.LEZIONE, "Altro",
                base, base, LocalTime.of(10, 0), LocalTime.of(12,0), false);
        tm.aggiungiPrenotazioneTm(p1);

        assertEquals(EsitoTm.DOCENTE_OCCUPATO, tm.aggiungiPrenotazioneTm(p2));
        assertEquals(1, tm.getListaPrenotazioniAttive().size());
    }
    
    @Test
    public void aggiungiPrenotazioneRicorrente() {
        Prenotazione serie = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(14), LocalTime.of(9,0), LocalTime.of(11,0), true);

        assertEquals(EsitoTm.SUCCESS, tm.aggiungiPrenotazioneTm(serie));
        assertEquals(3, tm.getListaPrenotazioniAttive().size());
    }
    
    @Test
    public void aggiungiPrenotazioneSingolaRollback() throws IOException {
        TaskManager rotto = taskManagerNonScrive();
        Prenotazione p = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, rotto.aggiungiPrenotazioneTm(p));
        assertTrue(rotto.getListaPrenotazioniAttive().isEmpty());
    }

    @Test
    public void aggiungiPrenotazioneRicorrenteRollback() throws IOException {
        TaskManager rotto = taskManagerNonScrive();
        Prenotazione serie = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(14), LocalTime.of(9,0), LocalTime.of(11,0), true);

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, rotto.aggiungiPrenotazioneTm(serie));
        assertTrue(rotto.getListaPrenotazioniAttive().isEmpty());
    }
    
    //rimuovi prenotazione

    @Test
    public void rimuoviPrenotazione_singolaOk() {
        Prenotazione p = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        tm.aggiungiPrenotazioneTm(p);

        assertEquals(EsitoTm.SUCCESS, tm.rimuoviPrenotazioneTm(p, false));
        assertTrue(tm.getListaPrenotazioniAttive().isEmpty());
    }
    
    @Test
    public void rimuoviPrenotazioneNull() {
        assertEquals(EsitoTm.DATI_NON_VALIDI, tm.rimuoviPrenotazioneTm(null, false));
    }
    
    @Test
    public void rimuoviPrenotazioneInesistente() {
        Prenotazione presente = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        Prenotazione nonPresente = new Prenotazione(a2, d2, TipoAttivita.LEZIONE, "Altro",
                base.plusDays(1), base.plusDays(1),  LocalTime.of(9,0), LocalTime.of(11,0), false);
        tm.aggiungiPrenotazioneTm(presente);

        assertEquals(EsitoTm.NON_TROVATO, tm.rimuoviPrenotazioneTm(nonPresente, false));
        assertEquals(1, tm.getListaPrenotazioniAttive().size());
    }
    
    @Test
    public void rimuoviPrenotazioneSingolaOccorrenza() {
        Prenotazione serie = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(14), LocalTime.of(9,0), LocalTime.of(11,0), true);
        tm.aggiungiPrenotazioneTm(serie);
        Prenotazione seconda = tm.getListaPrenotazioniAttive().get(1);

        assertEquals(EsitoTm.SUCCESS, tm.rimuoviPrenotazioneTm(seconda, false));
        assertEquals(2, tm.getListaPrenotazioniAttive().size());
    }
    
    @Test
    public void rimuoviPrenotazioneOccorrenzeSuccessive() {
        Prenotazione serie = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(21), LocalTime.of(9,0), LocalTime.of(11,0), true);
        tm.aggiungiPrenotazioneTm(serie);
        Prenotazione seconda = tm.getListaPrenotazioniAttive().get(1);

        assertEquals(EsitoTm.SUCCESS, tm.rimuoviPrenotazioneTm(seconda, true));

        List<Prenotazione> rimaste = tm.getListaPrenotazioniAttive();
        assertEquals(1, rimaste.size());
        assertEquals(base, rimaste.get(0).getDataInizio());
    }
    
    @Test
    public void rimuoviPrenotazioneSingolaErroreScrittura() throws IOException {
        Prenotazione p = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        tm.aggiungiPrenotazioneTm(p);
        rompiSalvataggio();

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, tm.rimuoviPrenotazioneTm(p, false));

        assertEquals(1, tm.getListaPrenotazioniAttive().size());
        assertTrue(tm.getListaPrenotazioniAttive().contains(p));
    }
    
    @Test
    public void rimuoviPrenotazioneSingolaSerieErroreScrittura() throws IOException {
        Prenotazione serie = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(14), LocalTime.of(9,0), LocalTime.of(11,0), true);
        tm.aggiungiPrenotazioneTm(serie);
        Prenotazione seconda = tm.getListaPrenotazioniAttive().get(1);
        rompiSalvataggio();

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, tm.rimuoviPrenotazioneTm(seconda, false));

        assertEquals(3, tm.getListaPrenotazioniAttive().size());
    }

    @Test
    public void rimuoviPrenotazioneSerieErroreScrittura() throws IOException {
        Prenotazione serie = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base.plusDays(14), LocalTime.of(9,0), LocalTime.of(11,0), true);
        tm.aggiungiPrenotazioneTm(serie);
        Prenotazione prima = tm.getListaPrenotazioniAttive().get(0);
        rompiSalvataggio();

        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, tm.rimuoviPrenotazioneTm(prima, true));

        assertEquals(3, tm.getListaPrenotazioniAttive().size());
    }
    
    @Test
    public void getListaPrenotazioniAttiveTest() {
        Prenotazione p3 = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(1), base.plusDays(1),LocalTime.of(9,0), LocalTime.of(11,0), false);
        Prenotazione p2 = new Prenotazione(a2, d2, TipoAttivita.LEZIONE, "Corso",
                base, base,LocalTime.of(14,0), LocalTime.of(16,0), false);
        Prenotazione p1 = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(10,0), false);
        tm.aggiungiPrenotazioneTm(p3);
        tm.aggiungiPrenotazioneTm(p2);
        tm.aggiungiPrenotazioneTm(p1);

        List<Prenotazione> list = new LinkedList<>();
        list.add(p1);
        list.add(p2);
        list.add(p3);
        
        assertEquals(list, tm.getListaPrenotazioniAttive());
    }
    
    @Test
    public void filtraPrenotazioni_perAulaPerDocenteEntrambiENessuno() {
        Prenotazione p1 = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        Prenotazione p2 = new Prenotazione(a2, d2, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        Prenotazione p3 = new Prenotazione(a1, d2, TipoAttivita.LEZIONE, "Corso",
                base.plusDays(1), base.plusDays(1), LocalTime.of(9,0), LocalTime.of(11,0), false);
        tm.aggiungiPrenotazioneTm(p1);
        tm.aggiungiPrenotazioneTm(p2);
        tm.aggiungiPrenotazioneTm(p3);

        List<Prenotazione> l1 = new LinkedList<>();
        
        l1.add(p1);
        l1.add(p3);
        
        List<Prenotazione> l2 = new LinkedList<>();
        
        l2.add(p2);
        l2.add(p3);
        
        List<Prenotazione> l3 = new LinkedList<>();
        
        l3.add(p1);
        
        assertEquals(l1, tm.filtraPrenotazioniTm(a1, null));
        assertEquals(l2, tm.filtraPrenotazioniTm(null, d2));
        assertEquals(l3, tm.filtraPrenotazioniTm(a1, d1));
        assertEquals(3, tm.filtraPrenotazioniTm(null, null).size());
    }
    
    //ricerca aule

    
    @Test
    public void cercaAuleDisponibiliTest() {
        tm.aggiungiAulaTm(a1);
        tm.aggiungiAulaTm(a2);
        tm.aggiungiAulaTm(a3);
        tm.aggiungiDocenteTm(d1);
        tm.aggiungiPrenotazioneTm(new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false));

        List<Aula> disponibili = tm.cercaAuleDisponibili(base, LocalTime.of(10,0), 
                LocalTime.of(12,0));

        assertEquals(2, disponibili.size());
        assertFalse(disponibili.contains(a1));
        assertTrue(disponibili.contains(a2));
        assertTrue(disponibili.contains(a3));
    }
    
    @Test
    public void cercaAuleDisponibiliFasciaAdiacente() {
        tm.aggiungiAulaTm(a1);
        tm.aggiungiAulaTm(a2);
        tm.aggiungiDocenteTm(d1);
        tm.aggiungiPrenotazioneTm(new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false));

        //libere a1 e a2
        assertEquals(2, tm.cercaAuleDisponibili(base, LocalTime.of(11,0), 
                LocalTime.of(13,0)).size());
    }
    
    @Test
    public void cercaAuleDisponibiliTutte() {
        tm.aggiungiAulaTm(a1);
        tm.aggiungiAulaTm(a2);

        assertEquals(2, tm.cercaAuleDisponibili(base,LocalTime.of(9,0), LocalTime.of(11,0)).size());
    }
    
    @Test
    public void cercaAuleDisponibileInvalidParam(){
        
        assertNull(tm.cercaAuleDisponibili(null, LocalTime.of(9,0), LocalTime.of(11,0)));
        assertNull(tm.cercaAuleDisponibili(base, null, LocalTime.of(11,0)));
        assertNull(tm.cercaAuleDisponibili(base, LocalTime.of(9,0), null));
        assertNull(tm.cercaAuleDisponibili(base, LocalTime.of(11,0), LocalTime.of(9,0))); 
        assertNull(tm.cercaAuleDisponibili(base, LocalTime.of(9,0), LocalTime.of(9,0)));  
    }
    
    //filtra aule 

    @Test
    public void filtraAuleNome() {
        tm.aggiungiAulaTm(a1);
        tm.aggiungiAulaTm(a2);
        tm.aggiungiAulaTm(a3);

        assertEquals(3, tm.filtraAuleNome("aUlA").size());
        List<Aula> trovate = tm.filtraAuleNome("p3");
        assertEquals(1, trovate.size());
        assertTrue(trovate.contains(a3));
        assertTrue(tm.filtraAuleNome("xyz").isEmpty());
    }
    
    @Test
    public void filtraAuleNomeNull() {
        assertNull(tm.filtraAuleNome(null));
    }
    
    @Test
    public void filtraAuleCodice() {
        tm.aggiungiAulaTm(a1);
        tm.aggiungiAulaTm(a2);
        tm.aggiungiAulaTm(a3);

        List<Aula> trovate = tm.filtraAuleCodice("aa0002");
        assertEquals(1, trovate.size());
        assertTrue(trovate.contains(a2));
        assertTrue(tm.filtraAuleCodice("Z9").isEmpty());
    }
    
    @Test
    public void filtraAuleCodiceNull() {
        assertNull(tm.filtraAuleCodice(null));
    }
    
    @Test
    public void filtraAuleCapienza() {
        tm.aggiungiAulaTm(a1); // 120
        tm.aggiungiAulaTm(a2); // 70
        tm.aggiungiAulaTm(a3); // 100

        List<Aula> trovate = tm.filtraAuleCapienza(100);
        assertEquals(2, trovate.size());
        assertTrue(trovate.contains(a1));
        assertTrue(trovate.contains(a3));
        assertTrue(tm.filtraAuleCapienza(500).isEmpty());
    }

    @Test
    public void filtraAuleCapienzaNonPositiva() {
        assertNull(tm.filtraAuleCapienza(0));
        assertNull(tm.filtraAuleCapienza(-5));
    }
    
    @Test
    public void salvaTest() {
        tm.aggiungiAulaTm(a1);
        assertEquals(EsitoTm.SUCCESS, tm.salva());
    }

    @Test
    public void salvaErrore() throws IOException {
        TaskManager rotto = taskManagerNonScrive();
        assertEquals(EsitoTm.ERRORE_SALVATAGGIO, rotto.salva());
    }

    @Test
    public void salvaECarica_ripristinaAuleDocentiEPrenotazioni() {
        tm.aggiungiAulaTm(a1);
        tm.aggiungiAulaTm(a2);
        tm.aggiungiDocenteTm(d1);
        tm.aggiungiDocenteTm(d2);
        Prenotazione singola = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        Prenotazione serie = new Prenotazione(a2, d2, TipoAttivita.LEZIONE, "Seminario",
                base, base.plusDays(14), LocalTime.of(14,0), LocalTime.of(16,0), true); // 3 occorrenze
        tm.aggiungiPrenotazioneTm(singola);
        tm.aggiungiPrenotazioneTm(serie);
        assertEquals(EsitoTm.SUCCESS, tm.salva());

        TaskManager caricato = new TaskManager(percorso);
        assertEquals(EsitoTm.SUCCESS, caricato.carica());

        assertEquals(2, caricato.getListaAule().size());
        assertEquals(2, caricato.getListaDocenti().size());
        assertEquals(4, caricato.getListaPrenotazioniAttive().size());
        assertEquals(1, caricato.filtraPrenotazioniTm(a1, null).size());
        assertEquals(3, caricato.filtraPrenotazioniTm(a2, d2).size());
    }

    @Test
    public void carica_prenotazioniRicollegateAiDocentiEAule() {
        tm.aggiungiAulaTm(a1);
        tm.aggiungiDocenteTm(d1);
        tm.aggiungiPrenotazioneTm(new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Corso",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false));

        TaskManager caricato = new TaskManager(percorso);
        caricato.carica();

        // se il ricollegamento funziona, il filtro per aula/docente (basato su equals)
        // trova la prenotazione, e non e' possibile prenotare la stessa aula nella stessa fascia
        assertEquals(1, caricato.filtraPrenotazioniTm(a1, d1).size());
        Prenotazione conflitto = new Prenotazione(a1, d2, TipoAttivita.LEZIONE, "Altro",
                base, base, LocalTime.of(10,0), LocalTime.of(12,0), false);
        assertEquals(EsitoTm.AULA_OCCUPATA, caricato.aggiungiPrenotazioneTm(conflitto));
    }

    @Test
    public void carica_nonScartaPrenotazioniScaduteMaLeRimuove() {
        // una prenotazione di ieri non deve comparire dopo il caricamento
        tm.aggiungiAulaTm(a1);
        tm.aggiungiDocenteTm(d1);
        LocalDate ieri = LocalDate.now().minusDays(1);
        tm.aggiungiPrenotazioneTm(new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Passata",
                ieri, ieri, LocalTime.of(9,0), LocalTime.of(11,0), false));
        Prenotazione futura = new Prenotazione(a1, d1, TipoAttivita.LEZIONE, "Futura",
                base, base, LocalTime.of(9,0), LocalTime.of(11,0), false);
        tm.aggiungiPrenotazioneTm(futura);

        TaskManager caricato = new TaskManager(percorso);
        assertEquals(EsitoTm.SUCCESS, caricato.carica());

        assertEquals(1, caricato.filtraPrenotazioniTm(a1, null).size());
    }
}