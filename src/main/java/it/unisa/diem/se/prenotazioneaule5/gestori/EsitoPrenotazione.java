
package it.unisa.diem.se.prenotazioneaule5.gestori;

/**
 * @enum EsitoPrenotazione
 * @brief Enumerazione che definisce i possibili esiti delle operazioni di gestione delle prenotazioni
 * 
 * Fornisce codici di stato espliciti associati a un messaggio descrittivo 
 * per tracciare il successo o il fallimento delle operazioni eseguite su GestorePrenotazioni
 */

public enum EsitoPrenotazione {
    /** @brief Operazione completata con successo */
    PRENOTAZIONE_OK("Operazione Riuscita"),
    
    /** @brief Errore: l'aula risulta già occupata nella fascia oraria richiesta */
    AULA_OCCUPATA("Aula occupata nella fascia oraria richiesta"),
    
    /** @brief Errore: il docente risulta già impegnato in un'altra prenotazione nella fascia oraria richiesta */
    DOCENTE_OCCUPATO("Docente occupato nella fascia oraria richiesta"),
    
    /** @brief Errore: la prenotazione specificata non è presente nel sistema */
    PRENOTAZIONE_INESISTENTE("La prenotazione richiesta non è presente nel sistema");
    
    
    /** @brief Messaggio descrittivo testuale associato all'esito */
    private String messaggio;
    
    
    /**
     * @brief Costruttore dell'enumerazione
     * 
     * @post Viene istanziata una costante di EsitoPrenotazione con il messaggio descrittivo associato
     * 
     * @param messaggio stringa descrittiva dell'esito
     */
    
    private EsitoPrenotazione(String messaggio){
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