``` mermaid
classDiagram
    direction TB

    namespace it.unisa.diem.se.prenotazioneaule5.gui {
        class ControllerMain
        class PrenotazioneDialogController
        class AulaDialogController
        class DocenteDialogController
    }

    namespace it.unisa.diem.se.prenotazioneaule5.managers {
        class TaskManager
        class EsitoTm
        class FileManager
    }

    namespace it.unisa.diem.se.prenotazioneaule5.entities {
        class Prenotazione
        class Aula
        class Docente
        class TipoAttivita
    }

    ControllerMain --> TaskManager
    ControllerMain --> EsitoTm
    ControllerMain ..> PrenotazioneDialogController
    ControllerMain ..> AulaDialogController
    ControllerMain ..> DocenteDialogController

    ControllerMain ..> Prenotazione
    ControllerMain ..> Aula
    ControllerMain ..> Docente
    ControllerMain ..> TipoAttivita

    PrenotazioneDialogController ..> Prenotazione
    PrenotazioneDialogController ..> Aula
    PrenotazioneDialogController ..> Docente
    PrenotazioneDialogController ..> TipoAttivita

    AulaDialogController ..> Aula
    DocenteDialogController ..> Docente
```
