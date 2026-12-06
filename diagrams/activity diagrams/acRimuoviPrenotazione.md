```mermaid
flowchart TD
    Start((Inizio)) --> Del["rimosse = GP.rimuoviPrenotazione(p, eliminaRicorrenze)<br/>(se eliminaRicorrenze e p è ricorrente: rimuove p e le occorrenze<br/>con stesso idSerie e data >= data di p; altrimenti solo p)"]
    Del --> Found{"rimosse è vuota o null?<br/>(prenotazione non trovata)"}
    Found -- "Sì" --> ErrNF["esitoFinale = errore<br/>(prenotazione inesistente)"]
    Found -- "No" --> Save["FM.salvaPrenotazioni(gp)"]
    Save --> Ok{"Salvataggio riuscito?"}
    Ok -- "Sì" --> Succ["esitoFinale = SUCCESS"]
    Ok -- "No (ScritturaException)" --> Roll["Rollback in memoria:<br/>GP.ripristinaPrenotazioni(rimosse)<br/>(reinserisce le occorrenze rimosse senza espandere la serie)"]
    Roll --> ErrSave["esitoFinale = ERRORE_SALVATAGGIO"]
    ErrNF --> Ret["Restituisci esitoFinale"]
    Succ --> Ret
    ErrSave --> Ret
    Ret --> End(((Fine)))
 
```