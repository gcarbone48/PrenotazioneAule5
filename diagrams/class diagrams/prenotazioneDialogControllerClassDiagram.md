```mermaid

classDiagram
    direction TB

    class Initializable {
        <<interface>>
        +initialize(url: URL, rb: ResourceBundle) void
    }

    class PrenotazioneDialogController {
        -prenotazioneDaModificare: Prenotazione
        +initialize(url: URL, rb: ResourceBundle) void
        +initData(docenti: List~Docente~, aule: List~Aula~, prenotazioneDaModificare: Prenotazione) void
        -validaCampi() boolean
        +costruisciPrenotazione() Prenotazione
    }

    Initializable <|.. PrenotazioneDialogController


    PrenotazioneDialogController ..> controllerMain : usata da

    PrenotazioneDialogController --> Prenotazione : gestisce

```
