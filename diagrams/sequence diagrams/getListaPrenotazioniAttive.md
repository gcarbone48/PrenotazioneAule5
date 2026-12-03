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

    Note over GP: 1. Cattura l'istante attuale (adesso)<br/>2. Filtra le attive (isScaduta() == false)<br/>3. Ordina secondo i criteri standard 

    loop Per ogni prenotazione in archivio
        GP->>P: isScaduta()
        P-->>GP: boolean
    end

    GP-->>TM: List<Prenotazione>
    deactivate GP

    TM-->>Attore: List<Prenotazione> (Elenco ordinato)
    deactivate TM
```