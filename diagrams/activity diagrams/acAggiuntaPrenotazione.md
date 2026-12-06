```mermaid
flowchart TD
    A(("Inizio")) --> B["esito = GP.aggiungiPrenotazione(p)"]
    B --> C{"esito == PRENOTAZIONE_OK?"}
    C -- "No (AULA_OCCUPATA / DOCENTE_OCCUPATO)" --> D["esitoFinale = traduci(esito) in EsitoTm"]
    C -- "Sì" --> E["FM.salvaPrenotazioni(gp)"]
    E --> F{"Salvataggio riuscito?"}
    F -- "Sì" --> G["esitoFinale = SUCCESS"]
    F -- "No (ScritturaException)" --> H["GP.rimuoviPrenotazione(p, true)<br/>(rollback in memoria)"]
    H --> I["esitoFinale = ERRORE_SALVATAGGIO"]
    D --> J["return esitoFinale"]
    G --> J
    I --> J
    J --> K((("Fine")))
```
