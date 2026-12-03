```mermaid
flowchart TD
    Start((Inizio)) --> Init["Inizializza backupRimosse = []"]
    Init --> CheckParam{"eliminaRicorrenze == true?"}

    %% Verifica ricorrenza
    CheckParam -- Sì --> GetRec["ricorrente = p.isRicorrente()"]
    CheckParam -- No --> RemoveSingle["esito = gestorePrenotazioni.rimuoviPrenotazione(p)"]
    GetRec --> CheckRec{"ricorrente == true?"}

    %% Ramo Ricorrente
    CheckRec -- Sì --> GetSeriesData["Ottieni dataInizio, dataFine e idSerieTarget da p"]
    GetSeriesData --> GetList["listaPrenotazioni = gestorePrenotazioni.visualizzaPrenotazioniDefault()"]
    GetList --> LoopSeries{"Per ogni pi in listaPrenotazioni"}
    
    LoopSeries -- Prossimo pi --> CheckSeriesAndDate{"pi.getIdSerie() == idSerieTarget &&<br/>pi in [dataInizio, dataFine]?"}
    CheckSeriesAndDate -- No --> LoopSeries
    CheckSeriesAndDate -- Sì --> RemovePi["esito = gestorePrenotazioni.rimuoviPrenotazione(pi)"]
    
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
    LoopRollback -- Prossimo elem --> Restore["gestorePrenotazioni.aggiungiPrenotazione(elem)"] --> LoopRollback
    LoopRollback -- Fine ciclo --> SetError["esitoFinale = ERRORE_SALVATAGGIO"] --> Return

    Return["Restituisci esitoFinale all'Operatore"] --> End((Fine))
```