```mermaid
%% Package manager, gestori ed eccezioni
classDiagram
    namespace it.unisa.diem.se.prenotazioneaule5.managers {
        class TaskManager
        class EsitoTm
    }

    namespace it.unisa.diem.se.prenotazioneaule5.gestori {
        class GestoreAule
        class GestoreDocenti
        class GestorePrenotazioni
    }

    namespace it.unisa.diem.se.prenotazioneaule5.managers.eccezioni {
        class PersistenzaException
        class FormatoException
        class LetturaException
        class ScritturaException
    }

    TaskManager --> GestoreAule
    TaskManager --> GestoreDocenti
    TaskManager --> GestorePrenotazioni

    TaskManager --> PersistenzaException


```