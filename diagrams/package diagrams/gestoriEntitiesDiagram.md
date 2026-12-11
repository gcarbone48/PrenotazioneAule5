```mermaid
%% Package sotto it.unisa.diem.se.prenotazioneaule5
classDiagram
    namespace gestori {
        class GestoreAule
        class GestoreDocenti
        class GestorePrenotazioni
        class EsitoAula {
            <<enumeration>>
        }
        class EsitoDocente {
            <<enumeration>>
        }
        class EsitoPrenotazione {
            <<enumeration>>
        }
    }

    namespace entities {
        class Aula
        class Docente
        class Prenotazione
        class TipoAttivita {
            <<enumeration>>
        }
    }

    GestoreAule --> Aula
    GestoreDocenti --> Docente
    GestorePrenotazioni --> Prenotazione

    GestoreAule ..> EsitoAula : restituisce
    GestoreDocenti ..> EsitoDocente : restituisce
    GestorePrenotazioni ..> EsitoPrenotazione : restituisce
    GestorePrenotazioni ..> Aula : usa
    GestorePrenotazioni ..> Docente : usa

    Prenotazione --> Aula
    Prenotazione --> Docente
    Prenotazione --> TipoAttivita
```
