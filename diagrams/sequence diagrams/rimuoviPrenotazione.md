%% Diagramma di sequenza: rimozione prenotazione con rollback (fix deactivate FM)
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as :TaskManager
    participant GP as gestorePrenotazione:GestorePrenotazione
    participant P as p:Prenotazione
    participant Pi as pi:Prenotazione
    participant FM as fileManager:FileManager

    Operatore ->> TM: rimuoviPrenotazioneTm(p, eliminaRicorrenze)
    activate TM

    Note over TM: Inizializza lista backupRimosse = []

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

        loop per ogni pi da dataInizio a dataFine
            TM ->> Pi: getIdSerie()
            activate Pi
            Pi -->> TM: idSerieCorrente
            deactivate Pi

            opt idSerieCorrente == idSerieTarget
                TM ->> GP: rimuoviPrenotazione(pi)
                activate GP
                GP -->> TM: EsitoPrenotazione
                deactivate GP

                opt EsitoPrenotazione == PRENOTAZIONE_OK
                    Note over TM: backupRimosse.add(pi)
                end
            end
        end

    else eliminaRicorrenze == false || ricorrente == false
        TM ->> GP: rimuoviPrenotazione(p)
        activate GP
        GP -->> TM: EsitoPrenotazione
        deactivate GP

        opt EsitoPrenotazione == PRENOTAZIONE_OK
            Note over TM: backupRimosse.add(p)
        end
    end

    %% Salvataggio su file
    TM ->> FM: salvaPrenotazioni()
    activate FM

    alt salvataggio riuscito
        FM -->> TM: void
    else lancia ScritturaException
        FM --x TM: ScritturaException
    end
    deactivate FM

    %% Gestione esito e rollback
    alt salvataggio riuscito
        Note over TM: esitoFinale = SUCCESS
    else ScritturaException
        loop per ogni elem in backupRimosse
            TM ->> GP: aggiungiPrenotazione(elem)
        end

        Note over TM: esitoFinale = ERRORE_SALVATAGGIO
    end

    TM -->> Operatore: esitoFinale
    deactivate TM
