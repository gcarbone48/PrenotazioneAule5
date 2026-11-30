```mermaid
classDiagram
    direction TB

    namespace it.unisa.diem.se.prenotazioneaule5.entities {
        class Aula {
            - String id
            - String nome
            - String edificio
            - String piano
            - int capienza
            + Aula(String id, String nome, String edificio, String piano, int capienza)
            + getId() String
            + getNome() String
            + setNome(String nome) void
            + getEdificio() String
            + setEdificio(String edificio) void
            + getPiano() String
            + setPiano(String piano) void
            + getCapienza() int
            + setCapienza(int capienza) void
            + equals(Object o) boolean
            + hashCode() int
            + toString() String
        }

        class Docente {
            - String email
            - String nome
            - String cognome
            + Docente(String email, String nome, String cognome)
            + getEmail() String
            + getNome() String
            + setNome(String nome) void
            + getCognome() String
            + setCognome(String cognome) void
            + hashCode() int
            + equals(Object o) boolean
            + compareTo(Docente altro) int
            + toString() String
        }

        class Prenotazione {
            - final Aula aula
            - final Docente docente
            - final TipoAttivita attivita
            - final String nomeAttivita
            - final LocalDate dataInizio
            - final LocalDate dataFine
            - final LocalTime oraInizio
            - final LocalTime oraFine
            - final boolean ricorrente
            - final String idSerie
            + Prenotazione(Aula aula, Docente docente, TipoAttivita attivita, String nomeAttivita, LocalDate dataInizio, LocalDate dataFine, LocalTime oraInizio, LocalTime oraFine, boolean ricorrente)
            + Prenotazione(Aula aula, Docente docente, TipoAttivita attivita, String nomeAttivita, LocalDate dataInizio, LocalDate dataFine, LocalTime oraInizio, LocalTime oraFine, String idSerie)
            + getAula() Aula
            + getDocente() Docente
            + getAttivita() TipoAttivita
            + getDataInizio() LocalDate
            + getDataFine() LocalDate
            + getOraInizio() LocalTime
            + getOraFine() LocalTime
            + isRicorrente() boolean
            + getIdSerie() String
            + getNomeAttivita() String
            + isScaduta() boolean
            + hashCode() int
            + equals(Object obj) boolean
            + compareTo(Prenotazione o) int
            + toString() String
        }

        class TipoAttivita {
            <<enumeration>>
            LEZIONE
            ESAME
            SEMINARIO
            LAUREA
            ALTRO
        }
    }

    class Serializable {
        <<interface>>
    }
    class Comparable~Prenotazione~ {
        <<interface>>
        + compareTo(Prenotazione o) int
    }

    Serializable <|.. Aula
    Serializable <|.. Docente
    Serializable <|.. Prenotazione
    Comparable <|.. Docente
    Comparable <|.. Prenotazione

    Prenotazione "*" --> "1" Aula : aula
    Prenotazione "*" --> "1" Docente : docente
    Prenotazione "*" --> "1" TipoAttivita : attivita

```
