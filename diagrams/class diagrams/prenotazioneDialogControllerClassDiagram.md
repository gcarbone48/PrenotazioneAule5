```mermaid

classDiagram
    direction TB

    class Initializable {
        <<interface>>
        +initialize(url: URL, rb: ResourceBundle) void
    }

    class PrenotazioneDialogController {
        +initialize(url: URL, rb: ResourceBundle) void
        +initData(docenti: List~Docente~, aule: List~Aula~) void
        -validaCampi() boolean
        +costruisciPrenotazione() Prenotazione
    }

    Initializable <|.. PrenotazioneDialogController


    PrenotazioneDialogController <.. ControllerMain : usata da

    PrenotazioneDialogController --> Prenotazione : gestisce

```
