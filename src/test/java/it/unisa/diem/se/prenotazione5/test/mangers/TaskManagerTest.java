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
        a1 = new Aula("A1", "Aula P1", "Edificio F", "Piano Terra", 120);
        a2 = new Aula("A2", "Aula P2", "Edificio E", "Primo Piano", 70);
        a3 = new Aula("A3", "Aula P3", "Edificio A", "Secondo Piano", 100);

        d1 = new Docente("mario.rossi@unisa.it", "Mario", "Rossi");
        d2 = new Docente("luca.bianchi@unisa.it", "Luca", "Bianchi");
        d3 = new Docente("anna.bianchi@unisa.it", "Anna", "Bianchi");

        base = LocalDate.now().plusDays(30);
    }
    
    /*
    In questo package di test è necessario implementare dei metodi helper
    per simulare errori quali scrittura fallita su file e simili...
    */
    
    private TaskManager taskManagerNonScrivibile() throws IOException {
        Path file = Files.createFile(dir.resolve("file.txt"));
        return new TaskManager(file.resolve("archivio.dat").toString());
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
}