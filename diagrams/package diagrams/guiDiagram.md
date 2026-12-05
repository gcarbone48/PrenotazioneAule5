``` mermaid
classDiagram
    direction TB

    namespace it_unisa_diem_se_prenotazioneaule5_gui {
        class controllerMain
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

    controllerMain --> TaskManager
    controllerMain ..> PrenotazioneDialogController
    controllerMain ..> AulaDialogController
    controllerMain ..> DocenteDialogController

    controllerMain ..> Prenotazione
    controllerMain ..> Aula
    controllerMain ..> Docente
    controllerMain ..> TipoAttivita

    PrenotazioneDialogController ..> Prenotazione
    PrenotazioneDialogController ..> Aula
    PrenotazioneDialogController ..> Docente
    PrenotazioneDialogController ..> TipoAttivita

    AulaDialogController ..> Aula
    DocenteDialogController ..> Docente
```
