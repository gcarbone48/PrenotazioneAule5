package it.unisa.diem.se.prenotazioneaule5.managers.eccezioni;

/**
 * @class ScritturaException
 * @brief Eccezione personalizzata per la gestione di errori durante la scrittura dei dati persistiti.
 * 
 * Estende PersistenzaException e viene sollevata quando il file di salvataggio non può essere scritto 
 * o aggiornato durante il salvataggio.
 */

public class ScritturaException extends PersistenzaException{

    /**
     * @brief Costruttore con messaggio d'errore e causa sottostante.
     * 
     * @post Viene istanziata una nuova eccezione di tipo ScritturaException con il messaggio e la causa specificati.
     * 
     * @param msg messaggio descrittivo dell'errore di scrittura
     * @param cause l'eccezione originaria (causa radice) che ha provocato l'errore
     */
    
    public ScritturaException(String msg, Throwable cause) {
        super(msg, cause);
    }

    /**
     * @brief Costruttore con solo messaggio d'errore.
     * 
     * @post Viene istanziata una nuova eccezione di tipo ScritturaException con il messaggio specificato.
     * 
     * @param msg messaggio descrittivo dell'errore di scrittura
     */
    
    public ScritturaException(String msg) {
        super(msg);
    }
}
