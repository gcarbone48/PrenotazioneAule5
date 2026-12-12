```mermaid
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as TaskManager
    participant GE as GestoreEntità<br/>(GestoreDocenti / GestoreAule)
    participant FM as FileManager

    Operatore->>+TM: modificaEntitàTm(rif, nuovaEntità)

    opt entità = Aula
        TM->>+GE: ricercaId(vecchioId)
        GE-->>-TM: vecchia: Aula
    end
    Note over TM: memorizza i campi attuali per un eventuale rollback

    TM->>+GE: modificaEntità(rif, nuoviCampi...)
    GE-->>-TM: EsitoEntità.OK

    TM->>+FM: salvaEntità(ge: GestoreEntità)
    FM-->>-TM: void

    TM->>+FM: salvaPrenotazioni(gp: GestorePrenotazioni)
    FM-->>-TM: void

    TM-->>-Operatore: EsitoTm.SUCCESS

```
