```mermaid
%% Diagramma di sequenza: aggiunta prenotazione (Flusso standard)
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as taskManager:TaskManager
    participant GP as gestorePrenotazioni:GestorePrenotazioni
    participant P as p:Prenotazione
    participant Occ as occ:Prenotazione
    participant FM as fileManager:FileManager

    Operatore ->> TM: aggiungiPrenotazioneTm(p)
    activate TM

    TM ->> GP: aggiungiPrenotazione(p)
    activate GP

    GP ->> P: isRicorrente()
    activate P
    P -->> GP: ricorrente: boolean
    deactivate P

    alt ricorrente == true
        GP ->> P: getDataInizio()
        activate P
        P -->> GP: dataInizio
        deactivate P

        GP ->> P: getDataFine()
        activate P
        P -->> GP: dataFine
        deactivate P

        loop per ogni settimana da dataInizio a dataFine
            GP ->> Occ: new Prenotazione(...)
            GP ->> GP: aggiunta di Occ nella collezione interna
            activate GP
            deactivate GP
        end

    else ricorrente == false
        GP ->> GP: aggiunta di p nella collezione interna
        activate GP
        deactivate GP
    end

    GP -->> TM: EsitoPrenotazione.PRENOTAZIONE_OK
    deactivate GP

    TM ->> FM: salvaPrenotazioni(gp)
    activate FM
    FM -->> TM: void
    deactivate FM

    TM -->> Operatore: EsitoTm.OK
    deactivate TM
```