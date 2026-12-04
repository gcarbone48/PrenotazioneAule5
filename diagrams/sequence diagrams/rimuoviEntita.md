```mermaid
sequenceDiagram
    autonumber
    actor Operatore
    participant TaskManager
    participant GestoreEntita as GestoreEntità<br/>(GestoreDocenti / GestoreAule)
    participant GestorePrenotazioni
    participant FileManager

    Operatore->>+TaskManager: hardCancelEntità(e: Entità)
    
    TaskManager->>+GestoreEntita: rimuoviEntità(e)
    GestoreEntita-->>-TaskManager: EsitoEntità.OK

    TaskManager->>+GestorePrenotazioni: rimuoviPrenotazioneEntita(e)
    GestorePrenotazioni-->>-TaskManager: List<Prenotazione>

    TaskManager->>+FileManager: salvaEntità(ge: GestoreEntità)
    FileManager-->>-TaskManager: void

    TaskManager->>+FileManager: salvaPrenotazioni(gp: GestorePrenotazioni)
    FileManager-->>-TaskManager: void

    TaskManager-->>-Operatore: EsitoTm.OK
```
