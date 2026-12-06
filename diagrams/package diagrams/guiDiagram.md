``` mermaid
classDiagram
    direction TB

    namespace it_unisa_diem_se_prenotazioneaule5_gui {
        class ControllerMain
        class PrenotazioneDialogController
        class AulaDialogController
        class DocenteDialogController
    }

    namespace it_unisa_diem_se_prenotazioneaule5_managers {
        class TaskManager
        class EsitoTm
        class FileManager
    }

    namespace it_unisa_diem_se_prenotazioneaule5_entities {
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
