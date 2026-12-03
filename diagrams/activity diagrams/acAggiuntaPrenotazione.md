```mermaid

flowchart TD
    Start((Inizio)) --> Init["Inizializza lista backupInserite = []<br/>esito = PRENOTAZIONE_OK"]
    Init --> CheckRic{"p.isRicorrente()?"}

    CheckRic -- "No" --> AddSingle["esito = GP.aggiungiPrenotazione(p)"]
    AddSingle --> CheckOkSingle{"esito == PRENOTAZIONE_OK?"}
    CheckOkSingle -- "Sì" --> BackupSingle["backupInserite.add(p)"]
    CheckOkSingle -- "No" --> MergeSingle(( ))
    BackupSingle --> MergeSingle
    MergeSingle --> MergeMain(( ))

    CheckRic -- "Sì" --> InitLoop["dataCorr = p.getDataInizio()<br/>dataFine = p.getDataFine()"]
    InitLoop --> LoopCond{"dataCorr <= dataFine<br/>AND esito == PRENOTAZIONE_OK?"}
    LoopCond -- "No" --> MergeMain
    LoopCond -- "Sì" --> CreateOcc["occ = new Prenotazione(..., dataCorr,...)<br/>esito = GP.aggiungiPrenotazione(occ)"]
    CreateOcc --> CheckOkOcc{"esito == PRENOTAZIONE_OK?"}
    CheckOkOcc -- "Sì" --> BackupOcc["backupInserite.add(occ)<br/>dataCorr = dataCorr.plusWeeks(1)"]
    CheckOkOcc -- "No" --> MergeOcc(( ))
    BackupOcc --> MergeOcc
    MergeOcc --> LoopCond

    MergeMain --> CheckGlobalOk{"esito == PRENOTAZIONE_OK?"}

    CheckGlobalOk -- "No" --> RollbackIns["Per ogni elem in backupInserite:<br/>GP.rimuoviPrenotazione(elem)"]
    RollbackIns --> SetEsitoErr["esitoFinale = esito"]
    SetEsitoErr --> MergeEnd(( ))

    CheckGlobalOk -- "Sì" --> SaveFile["FM.salvaPrenotazioni()"]
    SaveFile --> CheckSave{"Salvataggio riuscito?"}

    CheckSave -- "Sì" --> SetSuccess["esitoFinale = PRENOTAZIONE_OK"]
    SetSuccess --> MergeEnd

    CheckSave -- "No (ScritturaException)" --> RollbackSave["Per ogni elem in backupInserite:<br/>GP.rimuoviPrenotazione(elem)"]
    RollbackSave --> SetSaveErr["esitoFinale = ERRORE_SALVATAGGIO"]
    SetSaveErr --> MergeEnd

    MergeEnd --> ReturnNode["return esitoFinale"]
    ReturnNode --> EndNode(((Fine)))
```
