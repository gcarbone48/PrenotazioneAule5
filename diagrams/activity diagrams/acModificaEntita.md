```mermaid
flowchart TD
    Start((Inizio)) --> CallMod["TaskManager: modificaEntitàTm(rif, nuovaEntità)"]
    CallMod --> ExecMod["GestoreEntità: modificaEntità(rif, nuoviCampi...)"]
    
    ExecMod --> CheckEsito{"esito == OK?"}
    
    CheckEsito -- No --> RetAnn["Restituisci EsitoTm (Operazione annullata)"]
    RetAnn --> End(((Fine)))
    
    CheckEsito -- Sì --> CallSalva["FileManager: salvaEntità(ge)"]
    CallSalva --> CheckScrittura{"Scrittura riuscita?"}
    
    CheckScrittura -- Sì --> RetOk["Restituisci EsitoTm.OK"]
    RetOk --> End
    
    CheckScrittura -- No (ScritturaException) --> Rollback["Rollback: ripristino stato precedente dell'entità"]
    Rollback --> RetErr["Restituisci EsitoTm (Errore scrittura)"]
    RetErr --> End
```