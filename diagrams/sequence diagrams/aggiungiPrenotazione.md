```mermaid
%% Diagramma di sequenza: aggiunta prenotazione (flusso senza conflitti)
sequenceDiagram
    autonumber
    actor Operatore as Operatore
    participant TaskManager as TaskManager
    participant Gestore as gestorePrenotazioni
    participant Pren as Prenotazione (p)
    participant FileManager as FileManager

    Operatore->>TaskManager: aggiungiPrenotazioneTm(p)
    activate TaskManager

    TaskManager->>Gestore: aggiungiPrenotazione(p)
    activate Gestore

    %% Fase 1: Gestione ricorrenza
    Gestore->>Pren: isRicorrente()
    activate Pren
    Pren-->>Gestore: boolean
    deactivate Pren

    opt Se p è ricorrente
        loop Fino a dataFine (+1 settimana)
            create participant Occ as occ : Prenotazione
            Gestore->>Occ: new Prenotazione(...)
        end
    end

    %% Fase 2: Validazione disponibilità
    loop Per ogni prenotazione (pi) nella lista
        Gestore->>Gestore: isAulaDisponibile(...)
        Gestore->>Gestore: isDocenteDisponibile(...)
    end

    %% Fase 3: Salvataggio in memoria
    loop Per ogni prenotazione (pi) nella lista
        Gestore->>Gestore: aggiungi a mappa prenotazioni
    end

    Gestore-->>TaskManager: EsitoPrenotazione.PRENOTAZIONE_OK
    deactivate Gestore

    %% Fase 4: Persistenza su file
    TaskManager->>FileManager: salvaPrenotazioni(gestorePrenotazioni)
    activate FileManager
    FileManager-->>TaskManager: void (salvato)
    deactivate FileManager

    TaskManager-->>Operatore: EsitoTm.SUCCESS
    deactivate TaskManager
```
