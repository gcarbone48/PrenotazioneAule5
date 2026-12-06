```mermaid
flowchart TD
    Start((Inizio)) --> CallMod["TaskManager: modificaEntitàTm(rif, nuovaEntità)"]
    
    %% Copia diretta dell'oggetto passato come riferimento
    CallMod --> MakeCopy["copia = new Entita(rifData...) (salva stato precedente)"]
    
    %% Esecuzione modifica
    MakeCopy --> ExecMod["esito = gestoreEntità.modificaEntità(rif, nuoviCampi...)"]
    ExecMod --> CheckEsito{"esito == OK?"}
    
    CheckEsito -- No --> RetAnn["Restituisci EsitoTm (esito)"] --> End(((Fine)))
    
    %% Persistenza su file
    CheckEsito -- Sì --> CallSalva["fileManager.salvaEntità(gestoreEntità)"]
    CallSalva --> CheckScrittura{"Scrittura riuscita?"}
    
    CheckScrittura -- Sì --> RetOk["Restituisci EsitoTm.SUCCESS"] --> End
    
    %% Logica dettagliata di Rollback
    CheckScrittura -- No (ScritturaException) --> Restore["gestoreEntità.modificaEntità(rif, copia.getCampi()...)"]
    Restore --> RetErr["Restituisci EsitoTm.ERRORE_SALVATAGGIO"] --> End
```