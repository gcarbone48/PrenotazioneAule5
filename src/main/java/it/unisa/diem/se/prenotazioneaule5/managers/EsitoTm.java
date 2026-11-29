/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazioneaule5.managers;

/**
 * @enum EsitoTm
 * @brief Enumerazione che definisce i possibili esiti delle operazioni gestite da TaskManager
 * 
 * Fornisce codici di stato espliciti associati a un messaggio descrittivo 
 * per tracciare il successo, gli errori di I/O, i problemi di persistenza o la validità dei dati
 */

public enum EsitoTm {
    
    /** @brief Operazione completata con successo */
    SUCCESS("Operazione completata con successo."),
    
    /** @brief Errore: si è verificato un errore di I/O durante l'accesso al file */
    ERRORE_IO("Errore di I/O durante l'accesso al file."),
    
    /** @brief Errore: si è verificato un errore durante il salvataggio dei dati */
    ERRORE_SALVATAGGIO("Errore durante il salvataggio dei dati."),
    
    /** @brief Errore: si è verificato un errore durante il caricamento dei dati */
    ERRORE_CARICAMENTO("Errore durante il caricamento dei dati."),
    
    /** @brief Errore: i dati forniti non sono validi */
    DATI_NON_VALIDI("I dati forniti non sono validi.");
    
    /** @brief Messaggio descrittivo testuale associato all'esito */
    private final String messaggio;

   
    
    /**
     * @brief Costruttore dell'enumerazione
     * 
     * @post Viene istanziata una costante di @c EsitoTm con il messaggio descrittivo associato
     * 
     * @param messaggio stringa descrittiva dell'esito
     */
    private EsitoTm(String messaggio) {
        this.messaggio = messaggio;
    }

    
    /**
     * @brief Restituisce il messaggio descrittivo associato all'esito
     * 
     * @post Lo stato corrente rimane invariato
     * 
     * @return la stringa contenente il messaggio descrittivo
     */
    
    public String getMessaggio() {
        return messaggio;
    }
}

