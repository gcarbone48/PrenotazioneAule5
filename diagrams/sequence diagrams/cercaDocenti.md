```mermaid
    %% Diagramma di sequenza: UC11 - Ricerca in Lista Docenti
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as :TaskManager
    participant GD as gestoreDocenti:GestoreDocenti

    Operatore ->> TM: cercaDocenti(query: String)
    activate TM

    TM ->> GD: ricercaDocente(query)
    activate GD

    alt query == null || query.trim().isEmpty()
        Note over GD: risultati = [] (lista vuota)
    else query non vuota
    end

    GD -->> TM: risultati: List<Docente>
    deactivate GD

    TM -->> Operatore: risultati: List<Docente>
    deactivate TM

   
```
