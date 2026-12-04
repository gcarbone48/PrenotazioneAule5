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

    TM ->> P: isRicorrente()
    activate P
    P -->> TM: ricorrente: boolean
    deactivate P

    alt ricorrente == true
        TM ->> P: getDataInizio()
        activate P
        P -->> TM: dataInizio
        deactivate P

        TM ->> P: getDataFine()
        activate P
        P -->> TM: dataFine
        deactivate P

        loop per ogni settimana da dataInizio a dataFine
            TM ->> Occ: new Prenotazione(...)

            TM ->> GP: aggiungiPrenotazione(occ)
            activate GP
            GP -->> TM: EsitoPrenotazione.PRENOTAZIONE_OK
            deactivate GP
        end

    else ricorrente == false
        TM ->> GP: aggiungiPrenotazione(p)
        activate GP
        GP -->> TM: EsitoPrenotazione.PRENOTAZIONE_OK
        deactivate GP
    end

    TM ->> FM: salvaPrenotazioni(gp)
    activate FM
    FM -->> TM: void
    deactivate FM

    TM -->> Operatore: EsitoTm.OK
    deactivate TM
```