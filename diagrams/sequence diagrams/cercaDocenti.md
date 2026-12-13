```mermaid
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as :TaskManager
    participant GD as gestoreDocenti:GestoreDocenti

    Operatore->>+TM: cercaDocenti(query: String)
    TM->>+GD: ricercaDocente(query)

    alt query == null || query.trim().isEmpty()
        GD->>+GD: listaOrdinata()
        GD-->>-GD: risultati: List<Docente>
    else query non vuoto
        Note over GD: Normalizza query e l'oggetto della ricerca(rimuove spazi, lowercase)<br/>e filtra docenti per cognome o e-mail<br/>mantenendo l'ordinamento del TreeSet
    end

    GD-->>-TM: risultati: List<Docente>
    TM-->>-Operatore: risultati: List<Docente>
```
