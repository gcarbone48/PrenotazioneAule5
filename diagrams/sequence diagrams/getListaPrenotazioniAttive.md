```mermaid
sequenceDiagram
    autonumber
    actor Attore as Operatore
    participant TM as TaskManager
    participant GP as gestorePrenotazioni:GestorePrenotazioni
    participant P as Prenotazione

    Attore->>TM: getListaPrenotazioniAttive()
    activate TM
    TM->>GP: visualizzaPrenotazioniDefault()
    activate GP

    Note over GP: 1. Salta le date passate<br/>2. Per la data odierna tiene solo isScaduta() == false<br/>3. Le date future sono incluse (ordine già garantito da TreeMap/TreeSet)
    loop Per ogni prenotazione in archivio
        GP->>P: isScaduta()
        P-->>GP: boolean
    end

    GP-->>TM: List<Prenotazione>
    deactivate GP

    TM-->>Attore: List<Prenotazione> (Elenco ordinato)
    deactivate TM
```