```mermaid
%% Diagramma di sequenza: rimozione prenotazione (solo caso di successo)
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as taskManager:TaskManager
    participant GP as gestorePrenotazione:GestorePrenotazione
    participant P as p:Prenotazione
    participant Pi as pi:Prenotazione
    participant FM as fileManager:FileManager

    Operatore ->> TM: rimuoviPrenotazioneTm(p, eliminaRicorrenze)
    activate TM

    opt eliminaRicorrenze == true
        TM ->> P: isRicorrente()
        activate P
        P -->> TM: ricorrente: boolean
        deactivate P
    end

    alt eliminaRicorrenze == true && ricorrente == true
        TM ->> P: getDataInizio()
        activate P
        P -->> TM: dataInizio
        deactivate P

        TM ->> P: getDataFine()
        activate P
        P -->> TM: dataFine
        deactivate P

        TM ->> P: getIdSerie()
        activate P
        P -->> TM: idSerieTarget
        deactivate P

        TM ->> P: visualizzaPrenotazioniDefault()
        activate P
        P -->> TM: List<Prenotazione> list
        deactivate P

        loop per ogni pi in list da dataInizio a dataFine
            TM ->> Pi: getIdSerie()
            activate Pi
            Pi -->> TM: idSerieCorrente
            deactivate Pi

            opt idSerieCorrente == idSerieTarget
                TM ->> GP: rimuoviPrenotazione(pi)
                activate GP
                GP -->> TM: prenotazioniRimosse: List<Prenotazione>
                deactivate GP
            end
        end

    else eliminaRicorrenze == false || ricorrente == false
        TM ->> GP: rimuoviPrenotazione(p)
        activate GP
        GP -->> TM: prenotazioniRimosse: List<Prenotazione>
        deactivate GP
    end

    %% Salvataggio su file (solo caso positivo)
    TM ->> FM: salvaPrenotazioni()
    activate FM
    FM -->> TM: void
    deactivate FM

    TM -->> Operatore: SUCCESS
    deactivate TM
```