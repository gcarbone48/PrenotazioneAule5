````mermaid
sequenceDiagram
    autonumber
    actor Attore as Operatore
    participant TM as TaskManager
    participant GE as GestoreEntità<br/>(GestoreDocenti / GestoreAule)
    participant FM as FileManager

    Attore->>TM: modificaEntitàTm(rif, nuovaEntità)
    activate TM
    TM->>GE: modificaEntità(rif, nuoviCampi...)
    activate GE
    GE-->>TM: esito: EsitoEntità
    deactivate GE

    alt esito == OK
        TM->>FM: salvaEntità(ge: GestoreEntità)
        activate FM
        alt Scrittura riuscita
            FM-->>TM: void
            TM-->>Attore: EsitoTm.OK
        else throws ScritturaException
            FM--xTM: ScritturaException
            Note over TM,GE: Rollback: ripristino stato precedente dell'entità
            TM-->>Attore: EsitoTm (Errore scrittura)
        end
        deactivate FM
    else esito != OK
        TM-->>Attore: EsitoTm (Operazione annullata)
    end
    deactivate TM
```
