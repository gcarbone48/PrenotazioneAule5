```mermaid
sequenceDiagram
    autonumber
    actor Operatore 
    participant TM as TaskManager
    participant GE as GestoreEntità<br/>(GestoreDocenti / GestoreAule)
    participant FM as FileManager

    Operatore->>+TM: modificaEntitàTm(rif, nuovaEntità)
    
    TM->>+GE: modificaEntità(rif, nuoviCampi...)
    GE-->>-TM: EsitoEntità.OK

    TM->>+FM: salvaEntità(ge: GestoreEntità)
    FM-->>-TM: void

    TM-->>-Operatore: EsitoTm.SUCCESS

```
