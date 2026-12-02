```mermaid
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as :TaskManager
    participant GA as gestoreAule:GestoreAule
    participant A as a:Aula

    alt Filtro per nome
        Operatore->>+TM: filtraAuleNome(nome)
        alt nome != null
            TM->>+GA: filtraNome(nome)
            Note over GA: Inizializza lista risultato = []
            loop per ogni aula a in aule.values()
                GA->>+A: getNome()
                A-->>-GA: nomeAula: String
                opt nomeAula.toLowerCase().contains(nome.toLowerCase())
                    Note over GA: risultato.add(a)
                end
            end
            GA-->>-TM: risultato
        else nome == null
            Note over TM: risultato = []
        end
        TM-->>-Operatore: risultato

    else Filtro per codice
        Operatore->>+TM: filtraAuleCodice(codice)
        alt codice != null
            TM->>+GA: filtraCodice(codice)
            Note over GA: Inizializza lista risultato = []
            loop per ogni aula a in aule.values()
                GA->>+A: getId()
                A-->>-GA: idAula: String
                opt idAula.toLowerCase().contains(codice.toLowerCase())
                    Note over GA: risultato.add(a)
                end
            end
            GA-->>-TM: risultato
        else codice == null
            Note over TM: risultato = []
        end
        TM-->>-Operatore: risultato

    else Filtro per capienza
        Operatore->>+TM: filtraAuleCapienza(n)
        alt n > 0
            TM->>+GA: filtraCapienza(n)
            Note over GA: Inizializza lista risultato = []
            loop per ogni aula a in aule.values()
                GA->>+A: getCapienza()
                A-->>-GA: capienzaAula: int
                opt capienzaAula >= n
                    Note over GA: risultato.add(a)
                end
            end
            GA-->>-TM: risultato
        else n <= 0
            Note over TM: risultato = []
        end
        TM-->>-Operatore: risultato
    end
```
