```mermaid
flowchart TD
    Start((Inizio)) --> Input{"Parametri validi?"}
    Input -- No --> Invalid["Restituisci DATI_NON_VALIDI"] --> End(((Fine)))
    Input -- Sì --> Backup["Memorizza i valori precedenti<br/>Per Aula, ricerca per ID"]
    Backup -- "Aula assente" --> Missing["Restituisci NON_TROVATO"] --> End
    Backup --> Modify["Applica la modifica tramite il gestore"]
    Modify --> Result{"Modifica riuscita?"}
    Result -- No --> Reject["Restituisci l'EsitoTm corrispondente"] --> End

    Result -- Sì --> SaveEntity["Salva l'anagrafica"]
    SaveEntity -- "ScritturaException" --> Restore["Ripristina i valori precedenti in memoria"]
    SaveEntity -- "Riuscito" --> SaveBookings["Salva le prenotazioni"]
    SaveBookings -- "Riuscito" --> Success["Restituisci SUCCESS"] --> End
    SaveBookings -- "ScritturaException" --> Restore

    Restore --> Written{"Anagrafica già salvata?"}
    Written -- No --> Error["Restituisci ERRORE_SALVATAGGIO"] --> End
    Written -- Sì --> Rewrite["Riscrivi l'anagrafica con i valori ripristinati"]
    Rewrite --> Error
```
