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

    Note over GP: nuovePrenotazioni = [p]

    GP ->> P: isRicorrente()
    activate P
    P -->> GP: ricorrente: boolean
    deactivate P

    opt ricorrente == true
        GP ->> P: getDataInizio()
        activate P
        P -->> GP: dataInizio
        deactivate P

        GP ->> P: getDataFine()
        activate P
        P -->> GP: dataFine
        deactivate P

        oop per ogni pi in nuovePrenotazioni (fase 1: verifica)
        GP ->> GP: isAulaDisponibile(aula, data, oraInizio, oraFine)
        activate GP
        deactivate GP
        GP ->> GP: isDocenteDisponibile(docente, data, oraInizio, oraFine)
        activate GP
        deactivate GP
    end


    GP -->> TM: EsitoPrenotazione.PRENOTAZIONE_OK
    deactivate GP

    TM ->> FM: salvaPrenotazioni(gp)
    activate FM
    FM -->> TM: void
    deactivate FM

    TM -->> Operatore: EsitoTm.SUCCESS
    deactivate TM
```
