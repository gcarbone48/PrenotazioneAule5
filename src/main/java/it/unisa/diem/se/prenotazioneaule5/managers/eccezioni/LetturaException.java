
package it.unisa.diem.se.prenotazioneaule5.managers.eccezioni;

/**
 * @class LetturaException
 * @brief Eccezione personalizzata per la gestione di errori durante la lettura dei dati persistiti
 * 
 * Estende PersistenzaException e viene sollevata quando il file di salvataggio non può essere letto 
 * (errore di I/O, file non accessibile o illeggibile)
 */


public class LetturaException extends PersistenzaException{

    /**
     * @brief Costruttore con messaggio d'errore e causa sottostante.
     * 
     * 
     * @post Viene istanziata una nuova eccezione di tipo LetturaException con il messaggio e la causa specificati.
     * 
     * @param msg messaggio descrittivo dell'errore di lettura
     * @param cause l'eccezione originaria (causa radice) che ha provocato l'errore
     */ 
    
    public LetturaException(String msg, Throwable cause) {
        super(msg, cause);
    }
    
    /**
     * @brief Costruttore con solo messaggio d'errore.
     * 
     * 
     * @post Viene istanziata una nuova eccezione di tipo LetturaException con il messaggio specificato
     * 
     * @param msg messaggio descrittivo dell'errore di lettura
     */

    public LetturaException(String msg) {
        super(msg);
    }
}
