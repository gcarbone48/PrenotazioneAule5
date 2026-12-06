```mermaid
%% Diagramma di sequenza: rimozione prenotazione (solo caso di successo)
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as taskManager:TaskManager
    participant GP as gestorePrenotazioni:GestorePrenotazioni
    participant P as p:Prenotazione
    participant Pi as pi:Prenotazione
    participant FM as fileManager:FileManager

    Operatore ->> TM: rimuoviPrenotazioneTm(p, eliminaRicorrenze)
    activate TM

    TM ->> GP: rimuoviPrenotazione(p, eliminaRicorrenze)
    activate GP

    opt eliminaRicorrenze == true
        GP ->> P: isRicorrente()
        activate P
        P -->> GP: ricorrente: boolean
        deactivate P
    end

    alt eliminaRicorrenze == true && ricorrente == true
        GP ->> P: getIdSerie()
        activate P
        P -->> GP: idSerieTarget
        deactivate P

        GP ->> P: getDataInizio()
        activate P
        P -->> GP: dataTarget
        deactivate P

        loop per ogni pi nella collezione interna
            GP ->> Pi: getIdSerie()
            activate Pi
            Pi -->> GP: idSerieCorrente
            deactivate Pi

            GP ->> Pi: getDataInizio()
            activate Pi
            Pi -->> GP: dataCorrente
            deactivate Pi

            opt idSerieCorrente == idSerieTarget && !dataCorrente.isBefore(dataTarget)
                GP ->> GP: rimuovi da lista/mappa(pi)
            end
        end

    else eliminaRicorrenze == false || ricorrente == false
        GP ->> GP: rimuovi da lista/mappa(p)
    end

    GP -->> TM: List<Prenotazione> (rimosse)
    deactivate GP

    %% Salvataggio su file (solo caso positivo)
    TM ->> FM: salvaPrenotazioni(gp)
    activate FM
    FM -->> TM: void
    deactivate FM

    TM -->> Operatore: EsitoTm.SUCCESS
    deactivate TM
```