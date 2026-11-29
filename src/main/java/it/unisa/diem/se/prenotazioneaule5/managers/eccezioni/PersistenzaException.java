package it.unisa.diem.se.prenotazioneaule5.managers.eccezioni;
/**
 * @class PersistenzaException
 * @brief Classe base per la gestione delle eccezioni relative alla persistenza dei dati
 * 
 * Rappresenta l'eccezione padre per tutti gli errori che si verificano durante 
 * le operazioni di I/O, salvataggio, caricamento o formato dei file di sistema
 * E' un'eccezione controllata poichè estende Exception: chi la invoca deve gestirla o dichiararla
 */


public class PersistenzaException extends Exception{

    /**
     * @brief Costruttore con solo messaggio d'errore.
     * 
     * @post Viene istanziata una nuova eccezione di tipo PersistenzaException con il messaggio specificato
     * 
     * @param msg messaggio descrittivo dell'errore di persistenza
     */
    
    public PersistenzaException(String msg) {
        super(msg);
    }
    
    /**
     * @brief Costruttore con messaggio d'errore e causa sottostante.
     * 
     * @post Viene istanziata una nuova eccezione di tipo PersistenzaException con il messaggio e la causa specificati
     * 
     * @param msg messaggio descrittivo dell'errore di persistenza
     * @param cause l'eccezione originaria (causa radice) che ha provocato l'errore
     */
    
    public PersistenzaException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
