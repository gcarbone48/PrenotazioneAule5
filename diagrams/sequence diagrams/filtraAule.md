```mermaid
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as :TaskManager
    participant GA as gestoreAule:GestoreAule
    participant A as a:Aula

    Operatore->>+TM: filtraAuleParam(param)

    alt param valido (non null / maggiore di 0)
        TM->>+GA: filtraParam(param)
        Note over GA: Inizializza List<Aula> risultato= []

        loop per ogni aula a in aule.values()
            GA->>+A: getCampo()
            A-->>-GA: valoreCampo

            opt valoreCampo soddisfa criterio(param)
                Note over GA: risultato.add(a)
            end
        end

        GA-->>-TM: risultato
    else param non valido (null / minore o uguale a 0)
        Note over TM: risultato = null
    end

    TM-->>-Operatore: risultato
```
