```mermaid
flowchart TD
    Start((Inizio)) --> Call["Operatore: hardCancelEntità(e)"]
    Call --> CheckNull{"e == null?"}
    CheckNull -- Sì --> ErrDati["TM: Ritorna EsitoTm.DATI_NON_VALIDI"]
    ErrDati --> End(((Fine)))

    CheckNull -- No --> RimEnt["GE: rimosso = rimuoviEntità(e)"]
    RimEnt --> CheckFound{"rimosso == null?"}
    CheckFound -- Sì --> ErrDati

    CheckFound -- No --> RimPren["GP: rimosse = rimuoviPrenotazioniEntità(rimosso)"]
    RimPren --> SalvaEnt["FM: salvaEntità(ge)"]
    SalvaEnt --> SalvaPren["FM: salvaPrenotazioni(gp)"]
    SalvaPren --> CheckExc{"ScritturaException<br/>in uno dei due salvataggi?"}

    CheckExc -- Sì --> Rollback["TM: Rollback in memoria<br/>GE.aggiungiEntità(rimosso)<br/>GP.ripristinaPrenotazioni(rimosse)"]
    Rollback --> Riallinea["FM: salvaEntità(ge)<br/>(riallinea il file delle entità)"]
    Riallinea --> ErrSave["TM: Ritorna EsitoTm.ERRORE_SALVATAGGIO"]
    ErrSave --> End

    CheckExc -- No --> OkOut["TM: Ritorna EsitoTm.SUCCESS"]
    OkOut --> End
    ```
