```mermaid
%%package gestori ed entities
    classDiagram
        namespace it.unisa.diem.se.prenotazioneaule5.gestori {
        class GestoreAule
        class GestoreDocenti
        class GestorePrenotazioni
        }


        namespace it.unisa.diem.se.prenotazioneaule5.entities {
        class Aula
        class Docente
        class Prenotazione
        class EsitoAula
        class EsitoPrenotazione
        class EsitoDocente
        class TipoAttivita
        }

    GestoreAule --> Aula
    GestoreAule --> EsitoAula
    GestoreDocenti --> Docente
    GestoreDocenti --> EsitoDocente
    GestorePrenotazioni --> Prenotazione
    GestorePrenotazioni --> EsitoPrenotazione

    
```