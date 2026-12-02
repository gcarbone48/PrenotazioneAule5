```mermaid
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as TaskManager
    participant GP as GestorePrenotazione

    Operatore->>+TM: filtraPrenotazioniTm(a, d)
    TM->>+GP: filtraPrenotazioni(a, d)
    
    note over GP: Crea listaRisultato vuota

    loop per ogni prenotazione p in collezione
        alt a == null && d != null [solo Docente]
            GP->>GP: if (p.docente == d) add(p)
        else a != null && d == null [solo Aula]
            GP->>GP: if (p.aula == a) add(p)
        else a != null && d != null [Aula e Docente]
            GP->>GP: if (p.aula == a && p.docente == d) add(p)
        else a == null && d == null [nessun filtro]
            GP->>GP: add(p)
        end
    end

    GP-->>-TM: listaRisultato
    TM-->>-Operatore: listaRisultato
    
```