``` mermaid
classDiagram
    direction TB

    class Initializable {
        <<interface>>
        +initialize(url: URL, rb: ResourceBundle) void
    }

    class ControllerMain {
        -taskManager: TaskManager
        +initialize(url: URL, rb: ResourceBundle) void
        -onCercaAule(event: ActionEvent) void
        -onAggiungiAula(event: ActionEvent) void
        -onRimuoviAula(event: ActionEvent) void
        -onModificaAula(event: ActionEvent) void
        -onAzzeraAula (event: ActionEvent) void
        -onCercaDocenti(event: ActionEvent) void
        -onAzzeraDocenti(event: ActionEvent) void
        -onAggiungiDocente(event: ActionEvent) void
        -onRimuoviDocente(event: ActionEvent) void
        -onModificaDocente(event: ActionEvent) void
        -onFiltraPrenotazioni(event: ActionEvent) void
        -onAzzeraPrenotazioni(event: ActionEvent) void
        -onNuovaPrenotazione(event: ActionEvent) void
        -onRimuoviPrenotazione(event: ActionEvent) void
        -mostraErrore(titolo: String, messaggio: String) void
    }

    Initializable <|.. controllerMain

    ControllerMain ..> PrenotazioneDialogController : apre
    ControllerMain ..> DocenteDialogController : apre
    ControllerMain ..> AulaDialogController : apre

    ControllerMain --> TaskManager : usa
```

