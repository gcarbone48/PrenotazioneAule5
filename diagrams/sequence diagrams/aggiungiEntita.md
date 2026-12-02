```mermaid

sequenceDiagram
    autonumber
    actor Attore as Attore / GUI
    participant TM as TaskManager
    participant GE as GestoreEntità<br/>(GestoreDocenti / GestoreAule)
    participant FM as FileManager

    Attore->>TM: aggiungiEntitàTm(e: Entità)
    activate TM
    TM->>GE: aggiungiEntità(e)
    activate GE
    GE-->>TM: esito: EsitoEntità
    deactivate GE

    alt esito == OK
        TM->>FM: salvaEntità(ge: GestoreEntità)
        activate FM
        alt Scrittura riuscita
            FM-->>TM: void
            TM-->>Attore: EsitoEntità.OK
        else throws ScritturaException
            FM--xTM: ScritturaException
            Note over TM,GE: Rollback: rimozione entità aggiunta
            TM-->>Attore: Operazione annullata (Esito errore)
        end
        deactivate FM
    else esito != OK
        TM-->>Attore: Operazione annullata (esito)
    end
    deactivate TM
```
