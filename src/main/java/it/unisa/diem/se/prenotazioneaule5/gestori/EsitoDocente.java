
package it.unisa.diem.se.prenotazioneaule5.gestori;

/**
 * @enum EsitoDocente
 * @brief Enumerazione che definisce i possibili esiti delle operazioni di gestione dei docenti
 * 
 * Fornisce codici di stato espliciti associati a un messaggio descrittivo 
 * per tracciare il successo o il fallimento delle operazioni eseguite su GestoreDocenti
 */


public enum EsitoDocente {
    /** @brief Operazione completata con successo */
    DOCENTE_OK("Operazione Riuscita"),
    
    /** @brief Errore: il docente specificato non è presente nel sistema */
    DOCENTE_INESISTENTE("Docente non presente nel sistema"),
    
    /** @brief Errore: l'indirizzo email del docente risulta già registrato nel sistema */
    EMAIL_DUPLICATA("Email già presente nel sistema"),
    
    /** @brief Errore: l'oggetto docente passato come parametro è nullo */
    DOCENTE_NULL("Null object");
    
    
    /** @brief Messaggio descrittivo testuale associato all'esito */
    private String messaggio;
    
    
    /**
     * @brief Costruttore dell'enumerazione
     * 
     * @post Viene istanziata una costante di EsitoDocente con il messaggio descrittivo associato
     * 
     * @param messaggio stringa descrittiva dell'esito
     */
    
    private EsitoDocente(String messaggio){
        this.messaggio = messaggio;
    }
    
    /**
     * @brief Restituisce il messaggio descrittivo associato all'esito
     * 
     * @post Lo stato corrente rimane invariato
     * 
     * @return la stringa contenente il messaggio descrittivo
     */
    
    public String getMessaggio(){
        return messaggio;
    }
}
