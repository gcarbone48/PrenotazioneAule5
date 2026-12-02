```mermaid
    %% Diagramma di sequenza: UC11 - Ricerca in Lista Docenti
    sequenceDiagram
         autonumber
         actor Operatore
          participant TM as :TaskManager
          participant GD as gestoreDocenti:GestoreDocenti

          Operatore ->> TM: ricercaDocente(param: String)
          activate TM

           TM ->> GD: ricercaDocente(param)
           activate GD

           alt param == null || param.trim().isEmpty()
               GD ->> GD: listaOrdinata()
               activate GD
               GD -->> GD: risultati: List<Docente>
               deactivate GD
            else param non vuoto
        Note over GD: Normalizza param (rimuove spazi, lowercase)<br/>e filtra docenti per cognome o e-mail<br/>mantenendo l'ordinamento del TreeSet
    end

    GD -->> TM: risultati: List<Docente>
    deactivate GD

    TM -->> Operatore: risultati: List<Docente>
    deactivate TM
```