```mermaid
flowchart TD
    Start((Inizio)) --> CallHard["TaskManager: hardCancelEntità(e)"]
    CallHard --> ExecRim["GestoreEntità: rimuoviEntità(e)"]
    
    ExecRim --> CheckEsito{"esito == OK?"}
    
    CheckEsito -- No --> RetAnn["Restituisci EsitoTm (Operazione annullata)"]
    RetAnn --> End(((Fine)))
    
    CheckEsito -- Sì --> CheckLoop{"Ci sono prenotazioni p<br/>associate a e?"}
    
    CheckLoop -- Sì --> RimPren["GestorePrenotazioni: rimuoviPrenotazione(p, true)"]
    RimPren --> CheckLoop
    
    CheckLoop -- No --> SalvaEnt["FileManager: salvaEntità(ge)"]
    SalvaEnt --> CheckScrEnt{"Scrittura Entità riuscita?"}
    
    CheckScrEnt -- No (ScritturaException) --> Rollback["Rollback: ripristino entità e prenotazioni rimosse"]
    Rollback --> RetErr["Restituisci EsitoTm (Errore scrittura)"]
    RetErr --> End
    
    CheckScrEnt -- Sì --> SalvaPren["FileManager: salvaPrenotazioni(gp)"]
    SalvaPren --> CheckScrPren{"Scrittura Prenotazioni riuscita?"}
    
    CheckScrPren -- No (ScritturaException) --> Rollback
    
    CheckScrPren -- Sì --> RetOk["Restituisci EsitoTm.OK"]
    RetOk --> End
```
