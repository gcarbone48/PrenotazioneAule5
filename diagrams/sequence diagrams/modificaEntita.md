```mermaid
sequenceDiagram
    autonumber
    actor O as Operatore
    participant TM as TaskManager
    participant GE as GestoreEntità
    participant FM as FileManager

    O->>TM: modificaEntitàTm(rif, nuovaEntità)
    Note over TM: Memorizza i valori precedenti
    TM->>GE: modificaEntità(rif, nuoviCampi)
    GE-->>TM: EsitoEntità.OK

    TM->>FM: salvaEntità(ge)
    FM-->>TM: Scrittura completata

    TM->>FM: salvaPrenotazioni(gp)
    FM-->>TM: Scrittura completata

    TM-->>O: EsitoTm.SUCCESS

```
