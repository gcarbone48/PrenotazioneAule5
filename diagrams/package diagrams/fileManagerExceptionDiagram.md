```mermaid
%% Package fileManager ed eccezioni
classDiagram
    namespace it.unisa.diem.se.prenotazioneaule5.managers {
        class FileManager
    }
    
    
    namespace it.unisa.diem.se.prenotazioneaule5.managers.eccezioni {
        class PersistenzaException
        class FormatoException
        class LetturaException
        class ScritturaException
    }

    FileManager --> PersistenzaException
    FormatoException <|-- PersistenzaException
    ScritturaException <|-- PersistenzaException
    LetturaException <|-- PersistenzaException
    
```