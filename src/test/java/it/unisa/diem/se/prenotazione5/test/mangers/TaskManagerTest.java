/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazione5.test.mangers;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import it.unisa.diem.se.prenotazioneaule5.managers.EsitoTm;
import it.unisa.diem.se.prenotazioneaule5.managers.TaskManager;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.nio.file.Path;
import java.util.Comparator;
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
        Aula stessoId = new Aula("A1", "Altra aula", "Edificio X", "Piano Terra", 30);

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
}