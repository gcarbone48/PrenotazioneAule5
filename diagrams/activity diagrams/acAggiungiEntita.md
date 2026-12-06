```mermaid
flowchart TD
    Start((Inizio)) --> Add["esito = GE.aggiungiEntita(e)"]
    Add --> Ok{"esito == OK?"}
    Ok -- "No (duplicato / dati non validi / null)" --> ErrDom["esitoFinale = traduci(esito) in EsitoTm"]
    Ok -- "Si" --> Save["FM.salvaEntita(ge)"]
    Save --> Wr{"Scrittura riuscita?"}
    Wr -- "Si" --> Succ["esitoFinale = SUCCESS"]
    Wr -- "No (ScritturaException)" --> Roll["Rollback in memoria:<br/>GE.rimuoviEntita(e)"]
    Roll --> ErrSave["esitoFinale = ERRORE_SALVATAGGIO"]
    ErrDom --> Ret["Restituisci esitoFinale"]
    Succ --> Ret
    ErrSave --> Ret
    Ret --> End(((Fine)))
```
