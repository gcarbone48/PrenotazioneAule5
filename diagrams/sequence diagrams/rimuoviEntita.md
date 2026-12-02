```mermaid
sequenceDiagram
    autonumber
    actor Attore as Attore / GUI
    participant TM as TaskManager
    participant GE as GestoreEntità<br/>(GestoreDocenti / GestoreAule)
    participant GP as GestorePrenotazioni
    participant FM as FileManager

    Attore->>TM: hardCancelEntità(e: Entità)
    activate TM
    TM->>GE: rimuoviEntità(e)
    activate GE
    GE-->>TM: esito: EsitoEntità
    deactivate GE

    alt esito == OK
        loop Per ogni prenotazione p associata a e
            TM->>GP: rimuoviPrenotazione(p, true)
            activate GP
            GP-->>TM: esitoPren: EsitoPrenotazione
            deactivate GP
        end

        TM->>FM: salvaEntità(ge: GestoreEntità)
        activate FM
        alt Scrittura Entità riuscita
            FM-->>TM: void
            TM->>FM: salvaPrenotazioni(gp: GestorePrenotazioni)
            alt Scrittura Prenotazioni riuscita
                FM-->>TM: void
                TM-->>Attore: EsitoTm.OK
            else throws ScritturaException
                FM--xTM: ScritturaException
                Note over TM,GP: Rollback: ripristino entità e prenotazioni rimosse
                TM-->>Attore: EsitoTm (Errore scrittura)
            end
        else throws ScritturaException
            FM--xTM: ScritturaException
            Note over TM,GP: Rollback: ripristino entità e prenotazioni rimosse
            TM-->>Attore: EsitoTm (Errore scrittura)
        end
        deactivate FM

    else esito != OK
        TM-->>Attore: EsitoTm (Operazione annullata)
    end
    deactivate TM
```
