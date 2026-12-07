package it.unisa.diem.se.prenotazioneaule5.gestori;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

   /**
    * @brief Gestisce la collezione delle aule registrate nel sistema.
    *
    * Fornisce le operazioni di aggiunta, modifica, rimozione, ricerca e
    * filtraggio delle aule, indicizzate tramite il loro id univoco.
    * Implementa Serializable per la persistenza su file.
    *
    * @invariant aule != null
    * @invariant per ogni coppia (k, a) in aule: a != null && k.equals(a.getId())
    */
public class GestoreAule implements Serializable {
   /** aule registrate, indicizzate per id univoco */
    private Map<String, Aula> aule;

    /**
     * @brief Costruisce un gestore con collezione vuota.
     *
     * @pre Nessuna
     * @post aule != null && aule.isEmpty()
     */
    public GestoreAule(){
        aule = new HashMap<>();
        
    }
 
    /**
     * @brief Aggiunge un'aula al sistema.
     *
     * @pre Nessuna
     *
     * @post Se l'esito è AULA_OK: aule.get(aula.getId()) == aula e la
     *       dimensione della collezione aumenta di 1
     * @post Altrimenti la collezione resta invariata
     * @return esito dell'operazione, con relativo messaggio testuale
     * 
     */
    public EsitoAula aggiungiAula(Aula aula) {
    
    if (aula == null) {
        return EsitoAula.AULA_NULL;
    }
    if (this.aule.containsKey(aula.getId())) {
        return EsitoAula.ID_DUPLICATO; 
    }
    this.aule.put(aula.getId(), aula);
    
    return EsitoAula.AULA_OK;
}

    /**
     * @brief Modifica i dati di un'aula già presente nel sistema.
     *
     * L'aula è individuata tramite vecchioId. Se nuovoId differisce da
     * vecchioId, la vecchia chiave viene sostituita da quella nuova, dopo aver
     * verificato che non sia già usata da un'altra aula.
     * 
     * @pre Nessuna
     * 
     * @post Se l'esito dell'operazione è AULA_OK, non esiste più la chiave
     * vecchioId (se diversa da nuovoId), aule.get(nuovoId) ha i nuovi valori;
     * altrimenti la collezione rimane invariata
     * @post La dimensione della collezione è inalterata
     * 
     * @param vecchioId il codice identificativo associato all'aula da modificare
     * @param nuovoId il codice identificativo da associare all'aula modificata
     * @param nome nuovo nome associato all'aula
     * @param edificio nuovo edificio associato all'aula
     * @param piano nuovo piano associato all'aula
     * @param capienza nuova capienza associata all'aula.
     * 
     * @return esito dell'operazione, con relativo messaggio testuale
     * 
     */
    public EsitoAula modificaAula(String vecchioId, String nuovoId, String nome, 
            String edificio, String piano, int capienza){
       
        if (!this.aule.containsKey(vecchioId)) {
             return EsitoAula.AULA_INESISTENTE;
        }
    
        if (nuovoId == null) {
             return EsitoAula.AULA_NULL;
         }
    
        if (!nuovoId.equals(vecchioId) && this.aule.containsKey(nuovoId)) {
             return EsitoAula.ID_DUPLICATO;
        }

    
        this.aule.remove(vecchioId);
        Aula newAula = new Aula(nuovoId, nome, edificio, piano, capienza);
        this.aule.put(nuovoId, newAula);
    
        return EsitoAula.AULA_OK;
    
    }
    
    /**
     * @brief Rimuove dal sistema l'aula associata all'ID 
     * @pre Nessuna
     * @post Se l'esito è AULA_OK: aule non contiene più la chiave id e la 
     * dimensione diminuisce di 1
     * @post Altrimenti la collezione resta invariata
     * 
     * @param id il codice identificativo associato all'aula da rimuovere
     * 
     * @return esito dell'operazione, con relativo messaggio testuale
     * 
     */
    public EsitoAula rimuoviAula(String id){
    
    if (id == null)
        return EsitoAula.AULA_NULL;
    
    
    if (!this.aule.containsKey(id))
        return EsitoAula.AULA_INESISTENTE;
    
   
    this.aule.remove(id);
    
    return EsitoAula.AULA_OK;
}
    
    /**
     * @brief Rimuove dal sistema l'aula specificata
     * 
     * @pre Nessuna: il caso di a == null è gestito con un valore di ritorno
     * @post Se l'esito è AULA_OK la coppia (a.getId(), aula) viene rimossa 
     * dalla collezione; la dimensione di aule decrementa di 1
     * @post Altrimenti la collezione resta invariata
     * 
     * @param a l'istanza di Aula da rimuovere
     * 
     * @return esito dell'operazione, con relativo messaggio testuale
     */    
    public EsitoAula rimuoviAula(Aula a){
        if (a == null) {
             return EsitoAula.AULA_NULL;
         }
    
   
        if (!this.aule.containsKey(a.getId())) {
               return EsitoAula.AULA_INESISTENTE;
         }
    
    
        this.aule.remove(a.getId());
    
        return EsitoAula.AULA_OK;
    }
    
    /**
     * @brief Ricerca un'aula nel sistema tramite identificativo univoco.
     * 
     * @pre Nessuna
     * 
     * @post restituisce aule.get(id) o null se id è null o non è presente come
     * chiave della collezione
     * @post lo stato della collezione rimane invariato
     * 
     * @param id l'identificativo associato all'aula da cercare.
     * 
     * @return l'istanza di Aula corrispondente all'id;
     *         null nel caso in cui id sia null oppure se non corrisponda a nessuna aula nel sistema.
     */
    public Aula ricercaId(String id){
        
        if (id == null) {
              return null;
         }
    
    
         return this.aule.get(id);
    }
 
    /**
     * @brief Restituisce la lista delle aule attualmente presenti nel sistema
     * @pre Nessuna
     * @post Risultato contiene tutte e sole le aule presenti nel gestore
     * @post Lo stato del gestore rimane invariato
     * @post Se non ci sono aule, restituisce una lista vuota
     * @return lista delle aule
     */    
    public List<Aula> getAule(){
        return new ArrayList<>(this.aule.values());
    }
    
    /**
     * @brief restituisce la lista delle aule filtrate per nome, con corrispondenza
     * parziale e case insensitive
     * @pre Nessuna
     * @post per ogni aula a presente nella lista, a.getNome().toLowerCase() 
     * contiene nome.toLowerCase()
     * @post se nessuna aula rispecchia il criterio passato, viene restituita
     * una lista vuota
     * @post Lo stato del gestore rimane inalterato
     * @param nome parametro su cui filtrare 
     * @return lista delle aule
     */
    public List<Aula> filtraNome(String nome){
        List<Aula> risultato = new ArrayList<>();
    
        if (nome == null) {
            return risultato;
         }
    
        String filtro = nome.toLowerCase();
    
        for (Aula aula : this.aule.values()) {
       
             if (aula.getNome() != null && aula.getNome().toLowerCase().contains(filtro)) {
                 risultato.add(aula);
                }
        }
    
        return risultato;
    }

    /**
     * @brief restituisce la lista delle aule filtrate per codice, con corrispondenza
     * parziale e case insensitive
     * @pre Nessuna
     * @post per ogni aula a presente nella lista, a.getId().toLowerCase() 
     * contiene codice.toLowerCase()
     * @post se nessuna aula rispecchia il criterio passato, viene restituita
     * una lista vuota
     * @post Lo stato del gestore rimane inalterato
     * @param codice parametro su cui filtrare 
     * @return lista delle aule
     */
    public List<Aula> filtraCodice(String codice){
        List<Aula> risultato = new ArrayList<>();
   
         if (codice == null) {
               return risultato;
          }
    
         String filtro = codice.toLowerCase();
    
         for (Aula aula : this.aule.values()) {
     
              if (aula.getId() != null && aula.getId().toLowerCase().contains(filtro)) {
                     risultato.add(aula);
                }
        }
    
        return risultato;
    }
    
    /**
     * @brief Restituisce le aule con capienza almeno pari a quella indicata.
     *
     * @pre capienza > 0
     *
     * @post Ogni aula restituita ha getCapienza() >= capienza
     * @post Se nessuna aula soddisfa il criterio restituisce una lista vuota (mai null)
     * @post Stato dell'oggetto invariato
     *
     * @param capienza numero minimo di posti richiesto
     * @return lista delle aule che soddisfano il criterio
     */
    public List<Aula> filtraCapienza(int capienza){
        List<Aula> risultato = new java.util.ArrayList<>();
    
        for (Aula aula : this.aule.values()) {
             if (aula.getCapienza() >= capienza) {
                  risultato.add(aula);
            }
        }
    
        return risultato;
    }

    

    /**
     * @brief Restituisce una rappresentazione testuale del gestore e delle aule contenute
     * 
     * @pre Nessuna
     * @post Lo stato dell'oggetto rimane invariato
     * 
     * @return stringa formattata con i dettagli del gestore
     */
    
    @Override
    public String toString() {
        return "GestoreAule{" + "aule=" + aule + '}';
    }
}
