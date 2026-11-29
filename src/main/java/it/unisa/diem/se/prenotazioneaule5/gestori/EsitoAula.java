
package it.unisa.diem.se.prenotazioneaule5.gestori;

/**
 * 
 * @enum EsitoAula
 * @brief Enumerazione che definisce i possibili esiti delle operazioni di gestione delle aule
 * 
 * Fornisce codici di stato espliciti associati a un messaggio descrittivo 
 * per tracciare il successo o il fallimento delle operazioni eseguite su GestoreAule
 *
 */

public enum EsitoAula {
    /** @brief Operazione completata con successo */
    AULA_OK("Operazione Riuscita"),
    
    /** @brief Errore: l'aula specificata non è presente nel sistema */
    AULA_INESISTENTE("Aula non presente nel sistema"),
    
    /** @brief Errore: l'identificativo dell'aula risulta già registrato nel sistema */
    ID_DUPLICATO("Id già presente nel sistema"),
    
    /** @brief Errore: l'oggetto aula passato come parametro è nullo */
    AULA_NULL("Null object");
    
    /** @brief Messaggio descrittivo testuale associato all'esito */
    private String messaggio;
    
    
    /**
     * @brief Costruttore dell'enumerazione
     * 
     * @post Viene istanziata una costante di EsitoAula con il messaggio descrittivo associato
     * 
     * @param messaggio stringa descrittiva dell'esito
     */
    private EsitoAula(String messaggio){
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
