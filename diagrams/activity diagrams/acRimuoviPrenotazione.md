```mermaid
flowchart TD
    Start((Inizio)) --> Init["Inizializza backupRimosse = []"]
    Init --> CheckParam{"eliminaRicorrenze == true?"}

    %% Verifica ricorrenza
    CheckParam -- Sì --> GetRec["ricorrente = p.isRicorrente()"]
    CheckParam -- No --> RemoveSingle["esito = gestorePrenotazione.rimuoviPrenotazione(p)"]
    GetRec --> CheckRec{"ricorrente == true?"}

    %% Ramo Ricorrente
    CheckRec -- Sì --> GetSeriesData["Ottieni dataInizio, dataFine e idSerieTarget da p"]
    GetSeriesData --> LoopSeries{"Per ogni pi da dataInizio a dataFine"}
    
    LoopSeries -- Prossimo pi --> CheckSeriesId{"pi.getIdSerie() == idSerieTarget?"}
    CheckSeriesId -- No --> LoopSeries
    CheckSeriesId -- Sì --> RemovePi["esito = gestorePrenotazione.rimuoviPrenotazione(pi)"]
    
    RemovePi --> CheckOkPi{"esito == PRENOTAZIONE_OK?"}
    CheckOkPi -- Sì --> BackupPi["backupRimosse.add(pi)"] --> LoopSeries
    CheckOkPi -- No --> LoopSeries

    LoopSeries -- Fine ciclo --> SaveFile

    %% Ramo Singolo
    CheckRec -- No --> RemoveSingle
    RemoveSingle --> CheckOkSingle{"esito == PRENOTAZIONE_OK?"}
    CheckOkSingle -- Sì --> BackupSingle["backupRimosse.add(p)"] --> SaveFile
    CheckOkSingle -- No --> SaveFile

    %% Salvataggio e Rollback
    SaveFile["fileManager.salvaPrenotazioni()"] --> CheckSave{"Salvataggio riuscito?"}
    
    CheckSave -- Sì --> SetSuccess["esitoFinale = SUCCESS"] --> Return
    
    CheckSave -- No (ScritturaException) --> LoopRollback{"Per ogni elem in backupRimosse"}
    LoopRollback -- Prossimo elem --> Restore["gestorePrenotazione.aggiungiPrenotazione(elem)"] --> LoopRollback
    LoopRollback -- Fine ciclo --> SetError["esitoFinale = ERRORE_SALVATAGGIO"] --> Return

    Return["Restituisci esitoFinale all'Operatore"] --> End((Fine))
```