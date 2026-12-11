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

        a1 = new Aula("A1", "Aula P1", "Edificio F", "Piano Terra", 120);
        a2 = new Aula("A2", "Aula P2", "Edificio E", "Primo Piano", 70);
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

}
