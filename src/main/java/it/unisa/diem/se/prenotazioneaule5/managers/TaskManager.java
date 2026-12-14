package it.unisa.diem.se.prenotazioneaule5.managers;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import it.unisa.diem.se.prenotazioneaule5.entities.Prenotazione;
import it.unisa.diem.se.prenotazioneaule5.gestori.EsitoAula;
import it.unisa.diem.se.prenotazioneaule5.gestori.EsitoDocente;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestoreAule;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestoreDocenti;
import it.unisa.diem.se.prenotazioneaule5.gestori.GestorePrenotazioni;
import it.unisa.diem.se.prenotazioneaule5.managers.eccezioni.PersistenzaException;
import it.unisa.diem.se.prenotazioneaule5.managers.eccezioni.ScritturaException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @brief Controller centrale della logica applicativa e della persistenza. Unico
 * punto di comunicazione tra l'interfaccia utente e i dati del sistema.
 * Gestisce l'interazione tra GestoreAule, GestoreDocenti, GestorePrenotazioni e FileManager,
 * garantendo l'integrità referenziale tra le entità e l'aggiornamento dei file di archivio.
 * 
 * @invariant gestoreAule != null
 * @invariant gestoreDocenti != null
 * @invariant gestorePrenotazioni != null
 * @invariant fileManager != null
 * 
 * @author giuse
 */
public class TaskManager{
    /** Gestore delle aule del sistema */
    private  GestoreAule gestoreAule;
    /** Gestore dei docenti del sistema */
    private  GestoreDocenti gestoreDocenti;
    /** Gestore delle prenotazioni del sistema */
    private  GestorePrenotazioni gestorePrenotazioni;
    /** Gestore della persistenza su file */
    private final FileManager fileManager;

    /**
     * @brief Creazione di un nuovo oggetto TaskManager, passando come parametro il percorso file
     * desiderato (per istanziare a sua volta il fileManager)
     * 
     * @param path Percorso file desiderato per la persistenza dati
     * @pre path != null
     * 
     * @post Vengono istanziati il gestoreAule, gestoreDocenti e il gestorePrenotazioni
     * @post Viene istanziato il fileManager con path uguale a quello passato nel costruttore di TaskManager     
     * 
     */
    public TaskManager(String path) {
        this.gestoreAule = new GestoreAule();
        this.gestoreDocenti = new GestoreDocenti();
        this.gestorePrenotazioni = new GestorePrenotazioni();
        this.fileManager = new FileManager(path);
    }
    


    /**
     * @brief Carica i dati dai file di persistenza tramite FileManager
     * 
     * @return EsitoTm.SUCCESS in caso di successo
     *         qualsiasi altro EsitoTm in caso di insuccesso (in base all'errore)
     * 
     * @post I gestori sono aggiornati con i dati letti dal file
     */
    public EsitoTm carica() {
    
        try {
            GestoreAule gaTemp = fileManager.caricaAule();
            GestoreDocenti gdTemp = fileManager.caricaDocenti();
            GestorePrenotazioni gpTemp = fileManager.caricaPrenotazioni();

            GestorePrenotazioni gpRicollegato = new GestorePrenotazioni();

            List<Prenotazione> ricollegate = new ArrayList<>();
            for (Prenotazione p : gpTemp.visualizzaPrenotazioniDefault()) {
                Docente d = cercaDocenteEmail(gdTemp, p.getDocente().getEmail());
                Aula a = gaTemp.ricercaId(p.getAula().getId());
                
                /*
                 Allora la situazione è questa, se non viene trovato il docente o l'aula andiamo avanti, altrimenti fallirebbe tutto il caricamento.
                 Non so però quando può accadere una cosa del genere, spero mai!!! FNS
                */
                
                // Sono sempre io, non dovrebbe accadere mai! andiamo a gonfie vele....
                if (a != null && d != null) {
                    Prenotazione pCollegata = p.isRicorrente()
                    ? new Prenotazione(a, d, p.getAttivita(), p.getNomeAttivita(), p.getDataInizio(), p.getDataFine(), p.getOraInizio(), p.getOraFine(), p.getIdSerie())
                    : new Prenotazione(a, d, p.getAttivita(), p.getNomeAttivita(), p.getDataInizio(), p.getDataFine(), p.getOraInizio(), p.getOraFine(), false);

                    ricollegate.add(pCollegata);
                }
            }
            gpRicollegato.ripristinaPrenotazioni(ricollegate);

            gpRicollegato.rimuoviPrenotazioniScadute();

            this.gestoreAule = gaTemp;
            this.gestoreDocenti = gdTemp;
            this.gestorePrenotazioni = gpRicollegato;

        } catch (PersistenzaException e) {
            return EsitoTm.ERRORE_CARICAMENTO;
        }
        
        EsitoTm es = this.salva();
        
        return es;
    }
    
    /**
     * @brief Salva su file lo stato dei Gestori tramite FileManager
     * 
     * @return EsitoTm.SUCCESS in caso di successo
     *         qualsiasi altro EsitoTm in caso di insuccesso (in base all'errore)
     * 
     * @post I file vengono aggiornati con i dati dei Gestori
     */    
    public EsitoTm salva() {
        try{
            fileManager.salvaTutto(gestoreAule, gestoreDocenti, gestorePrenotazioni);
        }catch(ScritturaException e){
            return EsitoTm.ERRORE_SALVATAGGIO;
        }
        
        return EsitoTm.SUCCESS;
    }
    
    /**
     * @brief Elimina un docente e rimuove a cascata tutte le prenotazioni ad esso
     * associate.
     * 
     * @param d docente da eliminare
     * 
     * @return Esito dell'operazione
     * 
     * @pre d != null
     * 
     * @post Se l'esito è EsitoTm.SUCCESS, il docente viene eliminato dal sistema e con esso
     * le prenotazioni ad esso associate
     */
    public EsitoTm hardCancelDocente(Docente d) {
        if (d == null)
            return EsitoTm.DATI_NON_VALIDI;

        Docente docenteRimosso = gestoreDocenti.rimuoviDocente(d);
        if (docenteRimosso == null)
            return EsitoTm.DATI_NON_VALIDI;

        List<Prenotazione> prenotazioniRimosse =
                gestorePrenotazioni.rimuoviPrenotazioniDocente(docenteRimosso);

        try {
            fileManager.salvaDocenti(gestoreDocenti);
            fileManager.salvaPrenotazioni(gestorePrenotazioni);
        } catch (ScritturaException e) {
            gestoreDocenti.aggiungiDocente(docenteRimosso);
            gestorePrenotazioni.ripristinaPrenotazioni(prenotazioniRimosse);

            try {
                // Riallinea il file dei docenti
                fileManager.salvaDocenti(gestoreDocenti);
            } catch (ScritturaException ex) {
                //compensazione fallita, verrà ripetuta alla prossima modifica
            }

            return EsitoTm.ERRORE_SALVATAGGIO;
        }

    return EsitoTm.SUCCESS;
}
    
    /**
     * @brief Elimina un'aula e rimuove a cascata tutte le prenotazioni ad essa
     * associate.
     * 
     * @param a aula da eliminare
     * 
     * @return Esito dell'operazione
     * 
     * @pre a != null
     * 
     * @post Se l'esito è EsitoTm.SUCCESS, l'aula viene eliminata dal sistema e con essa
     * le prenotazioni ad essa associate
     */
    public EsitoTm hardCancelAula(Aula a) {
        if (a == null)
            return EsitoTm.DATI_NON_VALIDI;

        Aula aulaRimossa = gestoreAule.rimuoviAula(a);
        if (aulaRimossa == null)
            return EsitoTm.DATI_NON_VALIDI;

        List<Prenotazione> prenotazioniRimosse =
                gestorePrenotazioni.rimuoviPrenotazioniAula(aulaRimossa);

        try {
            fileManager.salvaAule(gestoreAule);
            fileManager.salvaPrenotazioni(gestorePrenotazioni);
        } catch (ScritturaException e) {
            gestoreAule.aggiungiAula(aulaRimossa);
            gestorePrenotazioni.ripristinaPrenotazioni(prenotazioniRimosse);

            try {
                // Riallinea il file delle aule
                fileManager.salvaAule(gestoreAule);
            } catch (ScritturaException ex) {
                //compensazione fallita, verrà ripetuta alla prossima modifica
            }

        return EsitoTm.ERRORE_SALVATAGGIO;
    }

    return EsitoTm.SUCCESS;
}
    
    /**
     * @brief Aggiunge una nuova aula al sistema e aggiorna il file di persistenza.
     *
     * @param a Aula da aggiungere.
     *
     * @pre a != null
     *
     * @post Se l'esito è EsitoTm.SUCCESS, l'aula a è aggiunta a gestoreAule e salvata su file.
     *
     * @return Esito dell'operazione.
     */    
    public EsitoTm aggiungiAulaTm (Aula a){
        if(a == null)
            return EsitoTm.DATI_NON_VALIDI;
        
        if(gestoreAule.aggiungiAula(a) != EsitoAula.AULA_OK)
            return EsitoTm.ID_DUPLICATO;     
        
        try{
            fileManager.salvaAule(gestoreAule);
        }catch(ScritturaException e){
            // non fallisce mai perché è stata appena aggiunta
            gestoreAule.rimuoviAula(a);
            return EsitoTm.ERRORE_SALVATAGGIO;
        }
        
        return EsitoTm.SUCCESS;
    }
    
    /**
     * @brief Modifica un'aula esistente identificata da vecchioId e aggiorna il file di persistenza.
     *
     * @param vecchioId Codice identificativo attuale dell'aula da modificare.
     * @param a Oggetto Aula contenente i nuovi dati.
     *
     * @pre vecchioId != null
     * @pre a != null
     *
     * @post Se l'esito è EsitoTm.SUCCESS, l'aula è aggiornata in gestoreAule e salvata su file.
     *
     * @return Esito dell'operazione.
     */
    public EsitoTm modificaAulaTm(String vecchioId, Aula a) {
        if(vecchioId == null || a == null)
            return EsitoTm.DATI_NON_VALIDI;
        
        Aula vecchia = gestoreAule.ricercaId(vecchioId);
        if (vecchia == null) {
            return EsitoTm.NON_TROVATO;
        }
        String oldId = vecchia.getId();
        String oldNome = vecchia.getNome();
        String oldEdificio = vecchia.getEdificio();
        String oldPiano = vecchia.getPiano();
        int oldCapienza = vecchia.getCapienza();
        
        switch(gestoreAule.modificaAula(vecchioId, a.getId(), a.getNome(), a.getEdificio(), a.getPiano(), a.getCapienza())){
            case AULA_INESISTENTE:
                return EsitoTm.NON_TROVATO;
            
            case AULA_NULL:
                return EsitoTm.DATI_NON_VALIDI;
                
            case ID_DUPLICATO:
                return EsitoTm.ID_DUPLICATO;
               
            default:
                break;
        }
        
        try {
            fileManager.salvaAule(gestoreAule);
            fileManager.salvaPrenotazioni(gestorePrenotazioni);
        } catch (ScritturaException e) {
            gestoreAule.modificaAula(a.getId(), oldId, oldNome, oldEdificio, oldPiano, oldCapienza);

            try {
                fileManager.salvaAule(gestoreAule);
            } catch (ScritturaException ex) {
                // Compensazione fallita
            }

            return EsitoTm.ERRORE_SALVATAGGIO;
        }
        
        return EsitoTm.SUCCESS;
    } 

    /**
     * @brief Restituisce le aule disponibili nella data e nella fascia oraria specificate.
     *
     * @param data Data della ricerca.
     * @param inizio Ora di inizio della fascia oraria.
     * @param fine Ora di fine della fascia oraria.
     *
     * @pre data != null
     * @pre inizio != null
     * @pre fine != null
     *
     * @post Lo stato corrente rimane invariato.
     *
     * @return Lista delle aule disponibili nell'intervallo richiesto.
     */
    public List<Aula> cercaAuleDisponibili(LocalDate data, LocalTime inizio, LocalTime fine) {
        if(data == null || inizio == null || fine == null)
            return null;
        
        if(!inizio.isBefore(fine))
            return null;
        
        List<Aula> disponibili = new ArrayList<>();
        
        for(Aula a : gestoreAule.getAule())
            if(gestorePrenotazioni.isAulaDisponibile(a, data, inizio, fine))
                disponibili.add(a);
        
        
        return disponibili;
    }
    
    /**
     * @brief Restituisce l'elenco completo delle aule gestite dal sistema.
     *
     * @return Lista di tutte le aule.
     *
     * @post Lo stato corrente rimane invariato.
    */
    public List<Aula> getListaAule() {
        return gestoreAule.getAule();
    }
    
    /**
     * @brief Filtra le aule in base a nome, codice identificativo o capienza.
     *
     * @param nome Filtro sul nome dell'aula.
     * @param codice Filtro sul codice identificativo dell'aula.
     * @param capienza Filtro sulla capienza minima dell'aula.
     * 
     * @pre uno tra nome, codice e capienza DEVE essere != null. In particolare se:
     * nome != null --> codice e capienza == null
     * codice != null --> nome e capienza == null
     * capienza != null --> nome e codice == null
     * 
     * @return Lista delle aule che soddisfano i criteri di filtro.
     *
     * @post Lo stato corrente rimane invariato.
     */
    
    /* SE VOGLIAMO POSSIAMO TENERLA. <---------------
    public List<Aula> filtraAule(String nome, String codice, int capienza) {
        return null;
    }*/
    
    /**
     * @brief Restituisce una lista delle aule che hanno il nome compatibile a quello passato
     * come parametro
     * 
     * @pre nome != null
     * 
     * @post Lo stato corrente rimane invariato
     * 
     * @param nome query sul nome dell'aula per il filtraggio
     * 
     * @return lista di aule filtrate
     */
    public List<Aula> filtraAuleNome(String nome){
        if(nome == null)
            return null;
        
        return gestoreAule.filtraNome(nome);
    }
    
    /**
     * @brief Restituisce una lista delle aule che hanno il codice compatibile a quello passato
     * come parametro
     * 
     * @pre codice != null
     * 
     * @post Lo stato corrente rimane invariato
     * 
     * @param codice query sul codice dell'aula per il filtraggio
     * 
     * @return lista di aule filtrate
     */
    public List<Aula> filtraAuleCodice(String codice){
        if(codice == null)
            return null;
        
        return gestoreAule.filtraCodice(codice);
    }
    
    /**
     * @brief Restituisce una lista delle aule che hanno uan capienza compatibile a quella passata
     * come parametro
     * 
     * @pre n > 0
     * 
     * @post Lo stato corrente rimane invariato
     * 
     * @param n query sulla capienza dell'aula per il filtraggio
     * 
     * @return lista di aule filtrate
     */
    public List<Aula> filtraAuleCapienza(int n){
        if(n <= 0)
            return null;
        
        return gestoreAule.filtraCapienza(n);
    }
    
    /**
     * @brief Aggiunge un nuovo docente al sistema e aggiorna il file di persistenza.
     *
     * @param d Docente da aggiungere.
     *
     * @pre d != null
     *
     * @post Se l'esito è EsitoTm.SUCCESS, il docente d è aggiunto a gestoreDocenti e salvato su file.
     *
     * @return Esito dell'operazione.
     */
    public EsitoTm aggiungiDocenteTm(Docente d) {
        if(d == null)
            return EsitoTm.DATI_NON_VALIDI;
        
        if(gestoreDocenti.aggiungiDocente(d) != EsitoDocente.DOCENTE_OK)
            return EsitoTm.EMAIL_DUPLICATA;
        
        try{
            fileManager.salvaDocenti(gestoreDocenti);
        }catch(ScritturaException e){
            // non fallisce mai perché è stato appena aggiunto!
            gestoreDocenti.rimuoviDocente(d);
            return EsitoTm.ERRORE_SALVATAGGIO;
        }
        
        return EsitoTm.SUCCESS;
    }
    
    /**
     * @brief Modifica un docente esistente e aggiorna il file di persistenza.
     *
     * @param d Docente attualmente registrato da modificare.
     * @param dNuovo Oggetto Docente contenente i dati aggiornati.
     *
     * @pre d != null
     * @pre dNuovo != null
     *
     * @post Se l'esito è EsitoTm.SUCCESS, il docente è aggiornato in gestoreDocenti e salvato su file.
     *
     * @return Esito dell'operazione.
     */
    public EsitoTm modificaDocenteTm(Docente d, Docente dNuovo) {
        if(d == null || dNuovo == null)
            return EsitoTm.DATI_NON_VALIDI;
        
        String oldNome = d.getNome();
        String oldCognome = d.getCognome();
        String oldEmail = d.getEmail();
        
        switch(gestoreDocenti.modificaDocente(d, dNuovo.getNome(), dNuovo.getCognome(), dNuovo.getEmail())){
            case DOCENTE_INESISTENTE:
                return EsitoTm.NON_TROVATO;
                
            case EMAIL_DUPLICATA:
                return EsitoTm.EMAIL_DUPLICATA;
            case DOCENTE_NULL:
                return EsitoTm.DATI_NON_VALIDI;
            default:
                break;
        
        }
        
        try {
            fileManager.salvaDocenti(gestoreDocenti);
            fileManager.salvaPrenotazioni(gestorePrenotazioni);
        } catch (ScritturaException e) {
            gestoreDocenti.modificaDocente(d, oldNome, oldCognome, oldEmail);

            try {
                fileManager.salvaDocenti(gestoreDocenti);
            } catch (ScritturaException ex) {
                // Compensazione fallita
            }

            return EsitoTm.ERRORE_SALVATAGGIO;
        }
        
        return EsitoTm.SUCCESS;
    }
    
    /**
     * @brief Restituisce l'elenco completo dei docenti gestiti dal sistema.
     *
     * @return Lista di tutti i docenti.
     *
     * @post Lo stato corrente rimane invariato.
     */
    public List<Docente> getListaDocenti() {
        return gestoreDocenti.listaOrdinata();
    }
    
    /**
     * @brief Cerca i docenti corrispondenti alla stringa di ricerca fornita.
     *
     * @param query Stringa di ricerca (nome, cognome o email).
     * 
     * @pre query può avere qualsiasi valore, se query == null viene restituita l'intera
     * lista 
     * 
     * @return Lista dei docenti che soddisfano la ricerca.
     *
     * @post Lo stato corrente rimane invariato.
    */
    public List<Docente> cercaDocenti(String query) {
        return gestoreDocenti.ricercaDocente(query);
    }
    
    /**
     * @brief Registra una nuova prenotazione e aggiorna il file di persistenza.
     *
     * @param p Prenotazione da aggiungere.
     *
     * @pre p != null
     *
     * @post Se l'esito è EsitoTm.SUCCESS, la prenotazione è inserita in gestorePrenotazioni e salvata su file.
     *
     * @return Esito dell'operazione.
     */
    public EsitoTm aggiungiPrenotazioneTm(Prenotazione p) {
        if(p == null)
            return EsitoTm.DATI_NON_VALIDI;
        
        switch(gestorePrenotazioni.aggiungiPrenotazione(p)) {
            case AULA_OCCUPATA:
                return EsitoTm.AULA_OCCUPATA;
                
            case DOCENTE_OCCUPATO:
                return EsitoTm.DOCENTE_OCCUPATO;
            
            default:
                break;
        }  
        
        try{
            fileManager.salvaPrenotazioni(gestorePrenotazioni);
        }catch(ScritturaException e){
            gestorePrenotazioni.rimuoviPrenotazione(p, p.isRicorrente());
            return EsitoTm.ERRORE_SALVATAGGIO;
        }
        
        return EsitoTm.SUCCESS;
    }
    
    /**
     * @brief Rimuove una prenotazione singola oppure l'intera serie ricorrente associata e aggiorna il file.
     *
     * @param p Prenotazione da eliminare.
     * @param eliminaRicorrenza true per eliminare l'intera serie ricorrente,
     *                          false per eliminare la singola occorrenza.
     *
     * @pre p != null
     *
     * @post Se l'esito è EsitoTm.SUCCESS, la prenotazione (o la serie) è rimossa da gestorePrenotazioni e salvata su file.
     *
     * @return Esito dell'operazione.
     */
    public EsitoTm rimuoviPrenotazioneTm(Prenotazione p, boolean eliminaRicorrenza) {
        if(p == null)
            return EsitoTm.DATI_NON_VALIDI;
        
        List<Prenotazione> prenotazioniRimosse = gestorePrenotazioni.rimuoviPrenotazione(p, eliminaRicorrenza);
        if(prenotazioniRimosse == null || prenotazioniRimosse.isEmpty())
            return EsitoTm.NON_TROVATO;
        
        try{
            fileManager.salvaPrenotazioni(gestorePrenotazioni);
        }catch(ScritturaException e){
            gestorePrenotazioni.ripristinaPrenotazioni(prenotazioniRimosse);
            
            return EsitoTm.ERRORE_SALVATAGGIO;
        }
        
        return EsitoTm.SUCCESS;
    }
    
    /**
     * @brief Restituisce l'elenco delle prenotazioni attive nel sistema.
     *
     * @return Lista delle prenotazioni attive.
     *
     * @post Lo stato corrente rimane invariato.
     */
    public List<Prenotazione> getListaPrenotazioniAttive(){
        return gestorePrenotazioni.visualizzaPrenotazioniDefault();
    }
    
    /**
     * @brief Filtra le prenotazioni attive per aula e/o docente.
     * 
     * @details aula == null && docente != null --> filtra docente
     *          aula != null && docente == null --> filtra aula
     *          aula != null && docente != null --> filtra x entrambi
     *          aula == null && docente == null --> viene mostra la lista completa
     * 
     * @param a Aula per cui filtrare (può essere null).
     * @param d Docente per cui filtrare (può essere null).
     *
     * @return Lista delle prenotazioni attive corrispondenti ai filtri selezionati.
     *
     * @post Lo stato corrente rimane invariato.
     */
    public List<Prenotazione> filtraPrenotazioniTm(Aula a, Docente d) {
        return gestorePrenotazioni.filtraPrenotazioni(a, d);
    }
    
   /**
    * @brief Cerca un docente tramite la sua e-mail istituzionale, con corrispondenza esatta.
    *
    * Metodo di supporto privato, usato da carica() per ricollegare ogni prenotazione
    * letta da file al docente effettivamente gestito da GestoreDocenti. A differenza di
    * GestoreDocenti.ricercaDocente, che effettua una corrispondenza parziale e può
    * restituire più risultati, questo metodo confronta l'intera e-mail ignorando
    * maiuscole e minuscole (coerentemente con il controllo di unicità di
    * GestoreDocenti.aggiungiDocente) e restituisce al più un docente.
    *
    * @param gd    gestore dei docenti in cui effettuare la ricerca
    * @param email e-mail istituzionale del docente da cercare
    *
    * @return il docente la cui e-mail coincide con quella indicata, oppure null se
    *         non esiste alcun docente con tale e-mail o se uno dei parametri è null
    *
    * @pre  nessuna (i parametri null sono gestiti restituendo null)
    * @post lo stato di gd non viene modificato
    */
   private Docente cercaDocenteEmail(GestoreDocenti gd, String email) {
        if(gd == null || email == null)
            return null;
        
        for(Docente d : gd.listaOrdinata())
            if(d.getEmail().equalsIgnoreCase(email))
                return d;
                
        return null;
   }
    
    
    
    
}

