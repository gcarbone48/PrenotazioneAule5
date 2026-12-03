```mermaid
flowchart TD
Start((Inizio)) --> Call["Operatore: rimuoviPrenotazioneTm(p, eliminaRicorrenze)"]
    Call --> CheckFlag{"eliminaRicorrenze == true?"}

    %% Controllo se è ricorrente solo se il flag è true
    CheckFlag -- Sì --> IsRic["GP: ricorrente = p.isRicorrente()"]
    IsRic --> CheckSeries{"ricorrente == true?"}

    %% Ramo eliminazione serie ricorrente
    CheckSeries -- Sì --> GetId["GP: idSerieTarget = p.getIdSerie()"]
    GetId --> LoopCheck{"Ci sono altri pi nella<br/>collezione interna?"}

    LoopCheck -- Sì --> GetPiId["GP: idSerieCorrente = pi.getIdSerie()"]
    GetPiId --> MatchId{"idSerieCorrente == idSerieTarget?"}
    MatchId -- Sì --> RimPi["GP: Rimuovi pi da lista/mappa<br/>e aggiungi a 'rimosse'"]
    RimPi --> LoopCheck
    MatchId -- No --> LoopCheck

    %% Ramo eliminazione singola
    CheckFlag -- No --> RimSingola["GP: Rimuovi p da lista/mappa<br/>e aggiungi a 'rimosse'"]
    CheckSeries -- No --> RimSingola

    %% Ricongiungimento al termine della rimozione in GP
    LoopCheck -- No --> RetGP["GP: Ritorna lista 'rimosse' a TM"]
    RimSingola --> RetGP

    %% Fase di salvataggio e gestione Rollback
    RetGP --> SalvaPren["FM: salvaPrenotazioni(gp)"]
    SalvaPren --> CheckExc{"ScritturaException?"}

    CheckExc -- Sì --> Rollback["TM: Rollback in memoria<br/>(reinserisce 'rimosse' in GP)"]
    Rollback --> ErrOut["TM: Ritorna Errore / EsitoTm.KO"]
    ErrOut --> End((Fine))

    CheckExc -- No --> OkOut["TM: Ritorna EsitoTm.OK"]
    OkOut --> End
```