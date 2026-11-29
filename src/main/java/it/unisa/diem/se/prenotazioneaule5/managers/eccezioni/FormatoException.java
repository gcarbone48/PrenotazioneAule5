package it.unisa.diem.se.prenotazioneaule5.managers.eccezioni;
/**
 * @class FormatoException
 * @brief Eccezione personalizzata per la gestione di errori relativi al formato dei dati persistiti
 * 
 * Estende PersistenzaException e viene sollevata quando il contenuto del file di salvataggio 
 * non è conforme al formato atteso (es. file corrotto o incompleto) durante il caricamento
 * 
 */

public class FormatoException extends PersistenzaException{
    
    /**
     * @brief Costruttore con messaggio d'errore e causa sottostante.
     * 
     * 
     * @post Viene istanziata una nuova eccezione con il messaggio e la causa specificati.
     * 
     * @param msg messaggio descrittivo dell'errore di formato
     * @param cause l'eccezione originaria (causa radice) che ha provocato l'errore
     * 
     */
    
    
    public FormatoException(String msg, Throwable cause) {
        super(msg, cause);
    }
    
    /**
     * @brief Costruttore con solo messaggio d'errore.
     * 
     * 
     * @post Viene istanziata una nuova eccezione di tipo FormatoException con il messaggio specificato.
     * 
     * @param msg messaggio descrittivo dell'errore di formato
     * 
     */
    
    public FormatoException(String msg) {
        super(msg);
    }
}
