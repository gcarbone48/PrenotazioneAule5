/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazioneaule5.gestori;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import it.unisa.diem.se.prenotazioneaule5.entities.Prenotazione;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * @brief rappresenta la collezione di oggetti Prenotazione presenti nel sistema
 * La collezione è implementata come innesto due una TreeMap e un TreeSet.
 * La chiave della mappa è la LocalDate dataInizio. 
 * Invarianti di classe:
 * @invariant prenotazioni != null
 */

public class GestorePrenotazioni implements Serializable{
    private Map<LocalDate, TreeSet<Prenotazione>>  prenotazioni;
    
    /**
     * @brief Costruisce un gestore con le collezione di prenotazioni vuota
     * @pre Nessuna
     * @post prenotazioni != null && prenotazioni.isEmpty()
     */
    public GestorePrenotazioni(){
        prenotazioni = new TreeMap<>();
    }
    
    /**
     * @brief aggiunge la prenotazione passata come parametro se aula e docente
     * sono disponibili. Se p è ricorrente, vengono verificate e inserite tutte 
     * le occorrenze settimanali comprese tra dataInizio e dataFine. 
     * L'inserimento è atomico: se anche una sola occorrenza è in conflitto, non 
     * viene inserita nessuna occorrenza.
     * @pre p != null 
     * @post Se this.isAulaDisponibile() && this.isDocenteDisponibile(), per p
     * e tutte le sue eventuali occorrenze, la prenotazione viene aggiunta alla 
     * collezione. La collezione incrementa la propria dimensione
     * @post Se !this.isAulaDisponibile() || !this.isDocenteDisponbile(), la prenotazione
     * non viene aggiunta alla collezione. La collezione mantiene costante la 
     * propria dimensione
     * @param p la prenotazione da aggiungere
     * @return EsitoPrenotazione, enum che traduce l'esito dell'operazione
     * con un messaggio testuale
     */
    public EsitoPrenotazione aggiungiPrenotazione(Prenotazione p){
        /*
        Metodo in 3 fasi:
        1) creo la lista delle prenotazioni da aggiungere
        2) verifico che le prenotazioni siano tutte valide
        3) aggiungo alla collezione interna
        */
        
        List<Prenotazione> nuovePrenotazioni = new LinkedList<>();
        nuovePrenotazioni.add(p);
        //verifico l'aggiunta di nuove prenotazioni alla lista
        if(p.isRicorrente()){
            LocalDate dataInizio = p.getDataInizio();
            LocalDate dataFine = p.getDataFine();
            
            while(!dataInizio.plusWeeks(1).isAfter(dataFine)){
                dataInizio = dataInizio.plusWeeks(1);
                Prenotazione occ = new Prenotazione(p.getAula(), p.getDocente(),
                p.getAttivita(), p.getNomeAttivita(), dataInizio, dataFine, 
                p.getOraInizio(), p.getOraFine(), p.getIdSerie());
                
                nuovePrenotazioni.add(occ);
            }
        }
        
        //verifico che tutte le prenotazioni siano valide
        for(Prenotazione pi : nuovePrenotazioni){
            if(!isAulaDisponibile(pi.getAula(),pi.getDataInizio(), pi.getOraInizio(), pi.getOraFine()))
                return EsitoPrenotazione.AULA_OCCUPATA;
            if(!isDocenteDisponibile(pi.getDocente(),pi.getDataInizio(), pi.getOraInizio(), pi.getOraFine()))
                return EsitoPrenotazione.DOCENTE_OCCUPATO;
        }
        
        for (Prenotazione pi : nuovePrenotazioni){
            prenotazioni.computeIfAbsent(pi.getDataInizio(), k -> new TreeSet<>()).add(pi);
        }
        
        return EsitoPrenotazione.PRENOTAZIONE_OK;
    }
    
    /**
     * @brief metodo che rimuove una prenotazione, o tutte le prenotazioni della
     * stessa serie successive alla prenotazione passata dalla collezione
     * @param p prenotazione di riferimento
     * @param eliminaRicorrenze se true indica che è necessario eliminare
     * tutte le occorrenze successive a p, della rispettiva serie di appartenenza
     * @pre p != null
     * @post se eliminaRicorrenza == false, e p è presente, allora
     * p viene eliminata => la dimensione del TreeSet decrementa di 1
     * Se eliminaRicorrenza == true, vengono eliminate p e tutte le prenotazioni
     * successive a p, appartenenti alla stessa serie. La dimensione del treeSet
     * decrementa di un intero positivo N
     * @post se p non è presente, la collezione resta invariata
     * @return prenotazioni rimosse, null se la prenotazione non esiste.
     */
    public List<Prenotazione> rimuoviPrenotazione(Prenotazione p, boolean eliminaRicorrenze){
        List<Prenotazione> rimosse = new LinkedList<>();
        LocalDate dataCorrente = p.getDataInizio();
        TreeSet<Prenotazione> ts = prenotazioni.get(dataCorrente);
        
        if(ts == null || !ts.remove(p))
            return rimosse;
        
        if(ts.isEmpty())
            prenotazioni.remove(dataCorrente);
        
        rimosse.add(p);
        
        if(eliminaRicorrenze && p.isRicorrente()){
            LocalDate dataFine = p.getDataFine();
            
            while(!dataCorrente.plusWeeks(1).isAfter(dataFine)){
                dataCorrente = dataCorrente.plusWeeks(1);
                TreeSet<Prenotazione> sNext = prenotazioni.get(dataCorrente);
                
                if(sNext != null){
                    Prenotazione dummy = new Prenotazione(p.getAula(), p.getDocente(),
                    p.getAttivita(), p.getNomeAttivita(), dataCorrente, dataFine,
                    p.getOraInizio(), p.getOraFine(), p.getIdSerie());
                    
                    if(!sNext.remove(dummy)){
                        rimosse.add(dummy);
                        if(sNext.isEmpty())
                            prenotazioni.remove(dataCorrente);
                    }
                }
            }
            
        }
        
        
        return rimosse;
    }
    
    /**
     * @brief rimuove le prenotazioni associate ad Aula a. Metodo da invocare
     * quando un'aula viene eliminata dal sistema
     * @pre a != null 
     * @post La collezione non presenta alcuna prenotazione con Aula a ad essa
     * associata
     * @post Le prenotazioni di altre aule restano invariate
     * @param a Aula di cui rimuovere le prenotazioni
     * @return prenotazioni rimosse, null se la prenotazione non esiste.
     */
    public List<Prenotazione> rimuoviPrenotazioniAula(Aula a){
        List<Prenotazione> rimosse = new LinkedList<>();
        
        Iterator<Map.Entry<LocalDate, TreeSet<Prenotazione>>> mit = 
                prenotazioni.entrySet().iterator();
        
        while(mit.hasNext()){
            Map.Entry<LocalDate, TreeSet<Prenotazione>> entry = mit.next();
            TreeSet<Prenotazione> set = entry.getValue();
            
            Iterator<Prenotazione> pit = set.iterator();
            while(pit.hasNext()){
                Prenotazione p = pit.next();
                if(p.getAula().equals(a)){
                    rimosse.add(p);
                    pit.remove();
                }
            }
            
            if(set.isEmpty())
                mit.remove();
        }
        
        return rimosse;
    }
    
    /**
     * @brief rimuove le prenotazioni associate a Docente d. Metodo da invocare
     * quando un docente viene eliminato dal sistema
     * @pre d != null 
     * @post La collezione non presenta alcuna prenotazione con Docente d ad essa
     * associata
     * @post Le prenotazioni di altri docenti restano invariate
     * @param d Docente di cui rimuovere le prenotazioni
     * @return prenotazioni rimosse, null se la prenotazione non esiste.
     */
    public List<Prenotazione> rimuoviPrenotazioniDocente(Docente d){
        List<Prenotazione> rimosse = new LinkedList<>();
        if(d == null)
            return rimosse;
        
        Iterator<Map.Entry<LocalDate, TreeSet<Prenotazione>>> mit = 
                prenotazioni.entrySet().iterator();
        
        while(mit.hasNext()){
            Map.Entry<LocalDate, TreeSet<Prenotazione>> entry = mit.next();
            TreeSet<Prenotazione> set = entry.getValue();
            
            Iterator<Prenotazione> pit = set.iterator();
            while(pit.hasNext()){
                Prenotazione p = pit.next();
                if(p.getDocente().equals(d)){
                    rimosse.add(p);
                    pit.remove();
                }
            }
            
            if(set.isEmpty())
                mit.remove();
        }
        
        return rimosse;
    }
    
    /**
     * @brief Metodo che elimina le prenotazioni scadute, ossia tutte le prenotazioni
     * per cui prenotazione.isScaduta() == true
     * Metodo da chiamare in modo ricorrente prima di ogni visualizzazione
     * @pre Nessuna
     * @post Nessuna prenotazione della collezione restituisce true quando viene
     * invocato isScaduta() su di essa
     * @post Le prenotazioni non scadute restano invariate
     * @post Le chiavi della mappa con TreeSet vuoto vengono eliminate
     */
    public void rimuoviPrenotazioniScadute(){
        LocalDate oggi = LocalDate.now();
        Iterator<Map.Entry<LocalDate, TreeSet<Prenotazione>>> mit = 
                prenotazioni.entrySet().iterator();

        while (mit.hasNext()) {
            Map.Entry<LocalDate, TreeSet<Prenotazione>> entry = mit.next();
            LocalDate data = entry.getKey();

            if (data.isBefore(oggi)) {
                // Tutti gli eventi di giorni passati sono sicuramente scaduti:
                // rimuovo l'intera voce senza scorrere il TreeSet
                mit.remove();

            } else if (data.equals(oggi)) {
                // Solo per la data odierna controllo l'orario delle singole prenotazioni
                TreeSet<Prenotazione> setOggi = entry.getValue();
                Iterator<Prenotazione> pit = setOggi.iterator();

                while (pit.hasNext()) {
                    Prenotazione p = pit.next();
                    if (p.isScaduta()) {
                        pit.remove();
                    } else {
                        // Poiché il TreeSet è ordinato anche per oraInizio,
                        // appena trovo una prenotazione futura posso fermarmi
                        break;
                    }
                }

                if (setOggi.isEmpty()) {
                    mit.remove();
                }

            } else {
                // data.isAfter(oggi): tutte le chiavi successive nella TreeMap sono future,
                // quindi posso terminare completamente il metodo
                break;
            }
        }
    }
    
    /**
     * @brief Il metodo verifica che l'aula passato sia disponibile in una
     * data e fascia oraria
     * L'aula è libera se nessuna prenotazione della stessa aula, nella data
     * indicata, ha una fascia oraria che si sovrappone a [inizio, fine).
     * Due fasce adiacenti (es. 9-11 e 11-13) non si sovrappongono.
     * @pre a != null && data != null && inizio != null && fine != null
     * @pre fine.isAfter(inizio)
     * @post Restituisce true se e solo se non esiste una prenotazione con 
     * Aula a in data e ora sovrapposta alla fascia richiesta
     * @post La collezione rimane invariata
     * @param a Aula di cui verificare la disponibilità
     * @param data giorno di interesse
     * @param inizio ora di inizio della fascia
     * @param fine ora di fine della fascia
     * @return true se l'aula è disponibile, false altrimenti
     */
    public boolean isAulaDisponibile(Aula a, LocalDate data, LocalTime inizio,
                LocalTime fine){
        TreeSet<Prenotazione> prenotazioniGiorno = prenotazioni.get(data);
    
        // Se non ci sono prenotazioni per quella data, l'aula è sicuramente libera
        if (prenotazioniGiorno == null) {
            return true;
        }

        // Controllo sovrapposizione per le prenotazioni della stessa aula
        for (Prenotazione p : prenotazioniGiorno) {
            if (p.getAula().equals(a)) {

                //prenotazione sovrapposta se inizia prima che un'altra finisca
                //e finisce dopo che l'altra è iniziata
                boolean sovrapposta = inizio.isBefore(p.getOraFine()) && 
                        fine.isAfter(p.getOraInizio());

                if (sovrapposta) {
                    return false;
                }
            }
        }

        return true;
    }
    
    /**
     * @brief Il metodo verifica che il docente passato sia disponibile in una data
     * e fascia oraria
     * Il docente è libero se non è responsabile di alcuna prenotazione, nella
     * data indicata, con fascia oraria sovrapposta a [inizio, fine).
     * @pre d != null && data != null && inizio != null && fine != null
     * @pre fine.isAfter(inizio)
     * @post Restituisce true se e solo se non esiste una prenotazione con 
     * Docente d in data e ora sovrapposta alla fascia richiesta
     * @post La collezione rimane invariata
     * @param d Docente di cui verificare la disponibilità
     * @param data giorno di interesse
     * @param inizio ora di inizio della fascia
     * @param fine ora di fine della fascia
     * @return true se il docente è disponibile, false altrimenti
     */
    public boolean isDocenteDisponibile(Docente d, LocalDate data, LocalTime inizio,
                LocalTime fine){
        
        TreeSet<Prenotazione> prenotazioniGiorno = prenotazioni.get(data);
        // Se non ci sono prenotazioni per quella data, il docente è sicuramente libero
        if (prenotazioniGiorno == null) {
            return true;
        }

        // Controllo sovrapposizione per le prenotazioni dello stesso docente
        for (Prenotazione p : prenotazioniGiorno) {
            if (p.getDocente().equals(d)) {

                //prenotazione sovrapposta se inizia prima che un'altra finisca
                //e finisce dopo che l'altra è iniziata
                boolean sovrapposta = inizio.isBefore(p.getOraFine()) && 
                        fine.isAfter(p.getOraInizio());

                if (sovrapposta) {
                    return false;
                }
            }
        }

        return true;
    }
    
    /**
     * @brief Restituisce tutte le prenotazioni attive della collezione con 
     * ordinamento di default. L'ordinamento è per data e ora di inizio crescenti
     * @pre Nessuna
     * @post La collezione rimane invariata
     * @post Il risultato contiene tutte e sole le prenotazioni attive della 
     * collezione. Se la collezione non contiene prenotazioni non scadute, 
     * la lista restituita è vuota
     * @post Modificare la lista non altera la collezione
     * @return Lista ordinata delle prenotazioni
     */
    public List<Prenotazione> visualizzaPrenotazioniDefault(){
        List<Prenotazione> attive = new LinkedList<>();
        LocalDate oggi = LocalDate.now();
        
        for (Map.Entry<LocalDate, TreeSet<Prenotazione>> entry : prenotazioni.entrySet()) {
            LocalDate data = entry.getKey();

            if (data.isBefore(oggi)) {
                continue; // Salta i giorni passati
            }
            if (data.equals(oggi)){
                for(Prenotazione p : entry.getValue()){
                    if(!p.isScaduta())
                        attive.add(p);
                }
            }
            else{
                attive.addAll(entry.getValue());
            }
        }
        return attive;
    }
    
    /**
     * @brief Reinserisce nell'archivio un insieme di prenotazioni precedentemente rimosse.
     *
     * Metodo di supporto al rollback in memoria: viene invocato dal TaskManager
     * quando la scrittura su file successiva a una rimozione fallisce, per riportare
     * l'archivio allo stato precedente. Ogni prenotazione viene inserita nell'insieme
     * associato alla propria data di inizio; se la chiave non esiste più (perché
     * eliminata dopo la rimozione) viene ricreata.
     *
     * Il metodo non verifica conflitti di aula o docente, poiché le prenotazioni
     * erano già valide al momento della rimozione, e non espande le serie ricorrenti,
     * poiché ogni occorrenza è un'istanza autonoma di Prenotazione.
     *
     * @param daRipristinare lista delle prenotazioni da reinserire (tipicamente quella
     *                       restituita da rimuoviPrenotazione, rimuoviPrenotazioniAula
     *                       o rimuoviPrenotazioniDocente); se null viene ignorata
     *
     * @pre  le prenotazioni in daRipristinare non sono presenti nell'archivio
     * @post ogni elemento non null di daRipristinare è presente nell'archivio,
     *       nell'insieme associato alla propria data di inizio
     * @post le altre prenotazioni dell'archivio non vengono modificate
     */
    public void ripristinaPrenotazioni(List<Prenotazione> daRipristinare){
        if(daRipristinare.isEmpty() || daRipristinare == null)
            return;
        
        for(Prenotazione p : daRipristinare){
            if(p != null)
                prenotazioni.computeIfAbsent(p.getDataInizio(), k -> new TreeSet<>()).add(p);
        }
    }
    
    /**
     * @brief restituisce la lista delle prenotazioni filtrate per aula
     * e/o docente. 
     * I criteri nulli vengono ignorati: se a == null il filtro sull'aula non
     * viene applicato, se d == null non viene applicato quello sul docente.
     * Se entrambi sono null restituisce tutte le prenotazioni.
     * @details aula == null && docente != null --> filtra docente
     *          aula != null && docente == null --> filtra aula
     *          aula != null && docente != null --> filtra x entrambi
     *          aula == null && docente == null --> viene mostra la lista completa
     * @pre Nessuna
     * @post La collezione originale rimane inalterata
     * @post Ogni prenotazione interna alla lista soddisfa i parametri richiesti
     * Se nessuna prenotazione della collezione soddisfa i requisiti, la lista
     * è vuota
     * @post La lista è ordinata per data e ora crescenti
     * @param a aula da filtrare, o null
     * @param d docente da filtrare, o null
     * @return Lista ordinata delle prenotazioni filtrate
     */
    public List<Prenotazione> filtraPrenotazioni(Aula a, Docente d){
        if(a == null && d == null)
            return visualizzaPrenotazioniDefault();
        
        List<Prenotazione> filtered = new LinkedList<>();
        Iterator<Map.Entry<LocalDate, TreeSet<Prenotazione>>> mit = 
        prenotazioni.entrySet().iterator();
        
        while(mit.hasNext()){
            Map.Entry<LocalDate, TreeSet<Prenotazione>> entry = mit.next();
            TreeSet<Prenotazione> set = entry.getValue();
            
            Iterator<Prenotazione> pit = set.iterator();
            while(pit.hasNext()){
                Prenotazione p = pit.next();
                if((p.getDocente().equals(d) && d != null) &&
                   (p.getAula().equals(a) && a != null))
                    filtered.add(p);
            }
        }
        
        return filtered;
    }
    /**
     * @brief Restituisce una rappresentazione testuale del gestore e delle
     * prenotazioni contenute
     * 
     * @post Lo stato dell'oggetto rimane invariato
     * 
     * @return stringa formattata con i dettagli del gestore
     */
    @Override
    public String toString() {
        return "GestorePrenotazioni{" + "prenotazioni=" + prenotazioni + '}';
    }
    
    
}