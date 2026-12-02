```mermaid
sequenceDiagram
    autonumber
    actor Operatore 
    participant TM as TaskManager
    participant GE as GestoreEntità<br/>(GestoreDocenti / GestoreAule)
    participant GP as GestorePrenotazioni
    participant FM as FileManager

    Operatore->>+TM: hardCancelEntità(e: Entità)
    
    TM->>+GE: rimuoviEntità(e)
    GE-->>-TM: EsitoEntità.OK

    loop Per ogni prenotazione p associata a e
        TM->>+GP: rimuoviPrenotazione(p, true)
        GP-->>-TM: EsitoPrenotazione.OK
    end

    TM->>+FM: salvaEntità(ge: GestoreEntità)
    FM-->>-TM: void

    TM->>+FM: salvaPrenotazioni(gp: GestorePrenotazioni)
    FM-->>-TM: void

    TM-->>-Operatore: EsitoTm.OK
```
