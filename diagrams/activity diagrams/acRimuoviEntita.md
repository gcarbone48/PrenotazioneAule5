```mermaid
flowchart TD
    Start((Inizio)) --> Call["Operatore: hardCancelEntità(e)"]
    Call --> RimEnt["GE: rimuoviEntità(e)"]
    RimEnt --> RimPren["GP: rimosse = rimuoviPrenotazioniEntita(e)"]
    
    RimPren --> SalvaEnt["FM: salvaEntità(ge)"]
    SalvaEnt --> CheckExc1{"ScritturaException?"}
    
    %% Primo errore: fallisce salvataggio entità
    CheckExc1 -- Sì --> Rollback1["TM: Rollback in memoria<br/>(reinserisce 'e' in GE e 'rimosse' in GP)"]
    Rollback1 --> ErrOut1["TM: Ritorna Errore / EsitoTm.KO"]
    ErrOut1 --> End((Fine))
    
    %% Primo salvataggio OK, passa al secondo
    CheckExc1 -- No --> SalvaPren["FM: salvaPrenotazioni(gp)"]
    SalvaPren --> CheckExc2{"ScritturaException?"}
    
    %% Secondo errore: fallisce salvataggio prenotazioni
    CheckExc2 -- Sì --> Rollback2["TM: Rollback in memoria<br/>(reinserisce 'e' in GE e 'rimosse' in GP)"]
    Rollback2 --> RollbackDisk["FM: salvaEntità(ge) per annullare<br/>la scrittura precedente su disco"]
    RollbackDisk --> ErrOut2["TM: Ritorna Errore / EsitoTm.KO"]
    ErrOut2 --> End
    
    %% Tutto OK
    CheckExc2 -- No --> OkOut["TM: Ritorna EsitoTm.OK"]
    OkOut --> End
```
