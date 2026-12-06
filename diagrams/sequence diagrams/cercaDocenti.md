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
               GD ->> GD: listaOrdinata()
               activate GD
               GD -->> GD: risultati: List<Docente>
               deactivate GD
            else query non vuoto
        Note over GD: Normalizza query e l'oggetto della ricerca(rimuove spazi, lowercase)<br/>e filtra docenti per cognome o e-mail<br/>mantenendo l'ordinamento del TreeSet
    end

    GD -->> TM: risultati: List<Docente>
    deactivate GD

    TM -->> Operatore: risultati: List<Docente>
    deactivate TM
```