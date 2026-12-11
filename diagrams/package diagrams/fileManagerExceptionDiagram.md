```mermaid
%% Package sotto it.unisa.diem.se.prenotazioneaule5
%% managers_eccezioni rappresenta il package Java managers.eccezioni
classDiagram
    namespace managers {
        class FileManager
    }

    namespace managers_eccezioni {
        class PersistenzaException
        class FormatoException
        class LetturaException
        class ScritturaException
    }

    FileManager ..> LetturaException : lancia in lettura
    FileManager ..> ScritturaException : lancia in scrittura

    PersistenzaException <|-- FormatoException
    PersistenzaException <|-- LetturaException
    PersistenzaException <|-- ScritturaException
```
