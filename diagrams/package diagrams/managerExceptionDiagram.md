```mermaid
classDiagram
    direction TB

    namespace managers {
        class TaskManager
        class FileManager
        class EsitoTm {
            <<enumeration>>
        }
    }

    namespace gestori {
        class GestoreAule
        class GestoreDocenti
        class GestorePrenotazioni
    }

    namespace managers.eccezioni {
        class PersistenzaException
        class FormatoException
        class LetturaException
        class ScritturaException
    }

    TaskManager --> FileManager
    TaskManager --> GestoreAule
    TaskManager --> GestoreDocenti
    TaskManager --> GestorePrenotazioni
    TaskManager ..> EsitoTm : restituisce

    TaskManager ..> LetturaException : intercetta
    TaskManager ..> ScritturaException : intercetta

    PersistenzaException <|-- LetturaException
    PersistenzaException <|-- ScritturaException
    PersistenzaException <|-- FormatoException
```