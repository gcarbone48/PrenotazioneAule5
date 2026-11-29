```mermaid
classDiagram
    direction TB

    namespace it.unisa.diem.se.prenotazioneaule5.managers.eccezioni {
        class PersistenzaException {
            + PersistenzaException(String msg)
            + PersistenzaException(String msg, Throwable cause)
        }

        class LetturaException {
            + LetturaException(String msg)
            + LetturaException(String msg, Throwable cause)
        }

        class FormatoException {
            + FormatoException(String msg)
            + FormatoException(String msg, Throwable cause)
        }

        class ScritturaException {
            + ScritturaException(String msg)
            + ScritturaException(String msg, Throwable cause)
        }
    }
    

    class Exception {
        <<Java Standard>>
    }

    Exception <|-- PersistenzaException
    PersistenzaException <|-- LetturaException
    PersistenzaException <|-- FormatoException
    PersistenzaException <|-- ScritturaException
```