package it.unisa.diem.se.prenotazioneaule5.managers;

import it.unisa.diem.se.prenotazioneaule5.gestori.GestoreAule;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestoreDocenti;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestorePrenotazioni;
import it.unisa.diem.se.prenotazioneaule5.managers.eccezioni.LetturaException;
import it.unisa.diem.se.prenotazioneaule5.managers.eccezioni.ScritturaException;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * @brief Gestisce la persistenza dei dati del sistema.
 * Si occupa esclusivamente del caricamento e scaricamento su tre file distinti per docenti,
 * aule e prenotazioni.
 * 
 * @invariant pathAule != null
 * @invariant pathPrenotazioni != null
 * @invariant pathDocenti != null
 * @author giuse
 */
public class FileManager{
    /** rappresenta il percorso che porta al file di persistenza dati delle Aule*/
    private final String pathAule;
    /** rappresenta il percorso che porta al file di persistenza dati delle Prenotazioni*/
    private final String pathPrenotazioni;
    /** rappresenta il percorso che porta al file di persistenza dati dei Docenti*/    
    private final String pathDocenti;
    
    /**
     * @brief Costruisce un oggetto FileManager passando come parametro il percorso file path
     * 
     * @param path percorso file del sistema
     * 
     * @pre path != null
     * 
     * @post this.pathAule = path + "_aule.ser";
     * @post this.pathDocenti = path + "_docenti.ser";
     * @post this.pathPrenotazioni = path + "_prenotazioni.ser";
     */
    public FileManager(String path) {
        
        if (path == null) {
            throw new IllegalArgumentException("Il percorso base non può essere null!");
        }
        this.pathAule = path + "_aule.ser"; 
        this.pathDocenti = path + "_docenti.ser"; 
        this.pathPrenotazioni = path + "_prenotazioni.ser"; 
    }
    
    /**
     * @brief Salva sul file pathAule la struttura dati del GestoreAule passato come
     * parametro.
     * 
     * @param ga Responsabile della struttura dati contenente le aule
     * 
     * @pre ga != null
     * 
     * @post il file adibito alla persistenza dati delle aule aggiorna il suo stato con
     * le nuove modifiche
     * 
     * @throws ScritturaException lanciata in caso di errore di scrittura
     */
    public void salvaAule(GestoreAule ga) throws ScritturaException {
        if(ga == null)
            throw new IllegalArgumentException("GestoreAule non può essere null!");
        
        // qui gestisce il file, se non esiste la directory la crea let's go!!
        File file = new File(pathAule);
        File parentDir = file.getParentFile();
        if(parentDir != null && !parentDir.exists())
            parentDir.mkdirs();
        
        try(ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(file)))){
            oos.writeObject(ga);
        }catch(IOException e){
            throw new ScritturaException("Errore durante il salvataggio delle aule: " + e.getMessage());
        }
        
    }
    
    /**
     * @brief Salva sul file pathDocenti la struttura dati del GestoreDocenti passato come
     * parametro.
     * 
     * @param gd Responsabile della struttura dati contenente i docenti
     * 
     * @pre gd != null
     * 
     * @post il file adibito alla persistenza dati dei docenti aggiorna il suo stato con
     * le nuove modifiche
     * 
     * @throws ScritturaException lanciata in caso di errore di scrittura
     */    
    public void salvaDocenti(GestoreDocenti gd) throws ScritturaException {
        if(gd == null)
            throw new IllegalArgumentException("GestoreDocenti non può essere null!");
        
        File file = new File(pathDocenti);
        File parentDir = file.getParentFile();
        if(parentDir != null && !parentDir.exists())
            parentDir.mkdirs();
        
        try(ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(file)))){
            oos.writeObject(gd);
        }catch(IOException e){
            throw new ScritturaException("Errore durante il salvataggio dei docenti: " + e.getMessage());
        }
        
    }
       
    /**
     * @brief Salva sul file pathPrenotazioni la struttura dati del GestorePrenotazioni passato come
     * parametro.
     * 
     * @param gp Responsabile della struttura dati contenente le prenotazioni
     * 
     * @pre gp != null
     * 
     * @post il file adibito alla persistenza dati delle prenotazioni aggiorna il suo stato con
     * le nuove modifiche
     * 
     * @throws ScritturaException lanciata in caso di errore di scrittura
     */    
    public void salvaPrenotazioni(GestorePrenotazioni gp) throws ScritturaException {
        if(gp == null)
            throw new IllegalArgumentException("GestorePrenotazioni non può essere null!");
        
        File file = new File(pathPrenotazioni);
        File parentDir = file.getParentFile();
        if(parentDir != null && !parentDir.exists())
            parentDir.mkdirs();
        
        try(ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(file)))){
            oos.writeObject(gp);
        }catch(IOException e){
            throw new ScritturaException("Errore durante il salvataggio delle prenotazioni: " + e.getMessage());
        }
    }
    
    /**
     * @brief Salva contemporaneamente su tutti i file. 
     * 
     * @param ga Responsabile della struttura dati contenente le Aule
     * @param gd Responsabile della struttura dati contenente i Docenti
     * @param gp Responsabile della struttura dati contenente le Prenotazioni
     * 
     * @pre ga != null
     * @pre gd != null
     * @pre gp != null
     * 
     * @post i file adibiti alla persistenza dati dei tre gestori aggiornano il proprio stato con
     * le nuove modifiche
     * 
     * @throws ScritturaException lanciata in caso di errore di scrittura
     */
    public void salvaTutto(GestoreAule ga, GestoreDocenti gd, GestorePrenotazioni gp) throws ScritturaException {
        salvaAule(ga);
        salvaDocenti(gd);
        salvaPrenotazioni(gp);
        return;
    }
    
    /**
     * @brief Caricamento da file della struttura dati contenente le Aule
     * 
     * @return Istanza di GestoreAule popolata dai dati letti dal file pathAule (oppure vuota)
     * 
     * @post Lo stato corrente di FileManager rimane invariato.
     * @throws LetturaException lanciata in caso di errore di lettura
     */
    public GestoreAule caricaAule() throws LetturaException {
        File file = new File(pathAule);
        if(!file.exists())
            return new GestoreAule();
        
        try(FileInputStream fis = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(fis);
            ObjectInputStream ois = new ObjectInputStream(bis)){
            GestoreAule ga = (GestoreAule) ois.readObject();
            
            if(ga == null)
                throw new LetturaException("Il file " + pathAule + " è vuoto.");
            return ga;
        }catch(IOException | ClassNotFoundException | ClassCastException e){
            throw new LetturaException("Errore in fase di lettura delle Aule: " + e.getMessage());
        } 
        
    }

    /**
     * @brief Caricamento da file della struttura dati contenente i Docenti
     * 
     * @return Istanza di GestoreDocenti popolata dai dati letti dal file pathDocenti (oppure vuota)
     * 
     * @post Lo stato corrente di FileManager rimane invariato.
     * @throws LetturaException lanciata in caso di errore di lettura
     */    
    public GestoreDocenti caricaDocenti() throws LetturaException {
        File file = new File(pathDocenti);
        if(!file.exists())
            return new GestoreDocenti();
        
        try(FileInputStream fis = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(fis);
            ObjectInputStream ois = new ObjectInputStream(bis)){
            GestoreDocenti gd = (GestoreDocenti) ois.readObject();
            
            if(gd == null)
                throw new LetturaException("Il file " + pathDocenti + " è vuoto.");
            return gd;
        }catch(IOException | ClassNotFoundException | ClassCastException e){
            throw new LetturaException("Errore in fase di lettura dei Docenti: " + e.getMessage());
        } 
        
    }
    
    /**
     * @brief Caricamento da file della struttura dati contenente le Prenotazioni
     * 
     * @return Istanza di GestorePrenotazioni popolata dai dati letti dal file pathPrenotazioni (oppure vuota)
     * 
     * @post Lo stato corrente di FileManager rimane invariato.
     * @throws LetturaException lanciata in caso di errore di lettura
     */
    public GestorePrenotazioni caricaPrenotazioni() throws LetturaException {
        File file = new File(pathPrenotazioni);
        if(!file.exists())
            return new GestorePrenotazioni();
        
        try(FileInputStream fis = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(fis);
            ObjectInputStream ois = new ObjectInputStream(bis)){
            GestorePrenotazioni gp = (GestorePrenotazioni) ois.readObject();
            
            if(gp == null)
                throw new LetturaException("Il file " + pathPrenotazioni + " è vuoto.");
            
            gp.rimuoviPrenotazioniScadute();
            return gp;
        }catch(IOException | ClassNotFoundException | ClassCastException e){
            throw new LetturaException("Errore in fase di lettura delle Prenotazioni: " + e.getMessage());
        } 
        
    }
    
    
}
