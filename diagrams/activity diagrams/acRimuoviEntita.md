```mermaid
flowchart TD
    Start((Inizio)) --> CallHard["TaskManager: hardCancelEntità(e)"]
    CallHard --> InitBackup["Inizializza copiaEntità = new Entita (eData)<br/>prenotazioniRimosse = []"]
    InitBackup --> ExecRim["esito = gestoreEntità.rimuoviEntità(e)"]
    
    ExecRim --> CheckEsito{"esito == OK?"}
    
    CheckEsito -- No --> RetAnn["Restituisci EsitoTm (esito)"]
    RetAnn --> End(((Fine)))
    
    CheckEsito -- Sì --> CheckLoop{"Ci sono prenotazioni p<br/>associate a e?"}
    
    CheckLoop -- Sì --> RimPren["gestorePrenotazioni.rimuoviPrenotazioneEntita(e)"]
    RimPren --> AddBackup["prenotazioniRimosse.add(p)"]
    AddBackup --> CheckLoop
    
    CheckLoop -- No --> SalvaEnt["fileManager.salvaEntità(gestoreEntità)"]
    SalvaEnt --> CheckScrEnt{"Scrittura Entità riuscita?"}
    
    %% Rollback 1: fallisce subito il salvataggio delle entità (solo ripristino in memoria)
    CheckScrEnt -- No (ScritturaException) --> RollbackMem1["gestoreEntità.aggiungiEntità(copiaEntità)<br/>Per ogni p in prenotazioniRimosse:<br/>gestorePrenotazioni.aggiungiPrenotazione(p)"]
    RollbackMem1 --> RetErr["Restituisci EsitoTm.ERRORE_SALVATAGGIO"]
    RetErr --> End
    
    CheckScrEnt -- Sì --> SalvaPren["fileManager.salvaPrenotazioni(gestorePrenotazioni)"]
    SalvaPren --> CheckScrPren{"Scrittura Prenotazioni riuscita?"}
    
    %% Rollback 2: entità già salvate su file, fallisce il salvataggio prenotazioni
    %% Serve ripristinare sia la memoria sia riscrivere il file delle entità
    CheckScrPren -- No (ScritturaException) --> RollbackMem2["gestoreEntità.aggiungiEntità(copiaEntità)<br/>Per ogni p in prenotazioniRimosse:<br/>gestorePrenotazioni.aggiungiPrenotazione(p)"]
    RollbackMem2 --> RollbackFileEnt["fileManager.salvaEntità(gestoreEntità)"]
    RollbackFileEnt --> RetErr
    
    CheckScrPren -- Sì --> RetOk["Restituisci EsitoTm.OK"]
    RetOk --> End
```
