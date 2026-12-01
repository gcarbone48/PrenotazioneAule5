```mermaid
%% Package managers e gestori
classDiagram
    namespace it.unisa.diem.se.prenotazioneaule5.managers {
        class TaskManager
    }

    namespace it.unisa.diem.se.prenotazioneaule5.gestori {
        class GestoreAule
        class GestoreDocenti
        class GestorePrenotazioni
    }

    namespace it.unisa.diem.se.prenotazioneaule5.entities {
        class Aula
        class Docenti
        class Prenotazione
        class EsitoAula
        class EsitoPrenotazione
        class EsitoDocente
    }

    namespace it.unisa.diem.se.prenotazioneaule5.managers.eccezioni{
        class PersistenzaException
        class FormatoException
        class LetturaException
        class ScritturaException
    }

    TaskManager --> GestoreAule
    TaskManager --> GestoreDocenti
    TaskManager --> GestorePrenotazioni

    TaskManager --> PersistenzaException

    GestoreAule --> Aula
    GestoreAule --> EsitoAula
    GestoreDocente --> Docente
    GestoreDocente --> EsitoDocente
    GestorePrenotazione --> Prenotazione
    GestorePrenotazione --> EsitoPrenotazione
```