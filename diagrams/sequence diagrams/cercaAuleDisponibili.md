```mermaid
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as :TaskManager
    participant GA as gestoreAule:GestoreAule
    participant GP as gestorePrenotazioni:GestorePrenotazioni

    Operatore->>+TM: cercaAuleDisponibili(data, inizio, fine)
    alt data != null && inizio != null && fine != null && inizio.isBefore(fine)
        Note over TM: Inizializza lista disponibili = []
        TM->>+GA: getAule()
        GA-->>-TM: listaAule
        loop per ogni aula a in listaAule
            TM->>+GP: isAulaDisponibile(a, data, inizio, fine)
            GP-->>-TM: disponibile: boolean
            opt disponibile == true
                Note over TM: disponibili.add(a)
            end
        end
    else parametri non validi
        Note over TM: disponibili = null
    end
    TM-->>-Operatore: disponibili
```
