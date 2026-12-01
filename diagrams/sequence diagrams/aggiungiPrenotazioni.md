```mermaid
%% Diagramma di sequenza: aggiunta prenotazione con rollback (fix deactivate FM e <<create>>)
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as :TaskManager
    participant GP as gestorePrenotazione:GestorePrenotazione
    participant P as p:Prenotazione
    participant Occ as occ:Prenotazione
    participant FM as fileManager:FileManager

    Operatore ->> TM: aggiungiPrenotazioneTm(p)
    activate TM

    Note over TM: Inizializza lista backupInserite = []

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

        TM ->> GP: aggiungiPrenotazione(p)
        activate GP
        GP -->> TM: EsitoPrenotazione
        deactivate GP

        opt EsitoPrenotazione == PRENOTAZIONE_OK
            Note over TM: backupInserite.add(p)

            loop per ogni settimana da dataInizio a dataFine [EsitoPrentoazione == PRENOTAZIONE_OK]
                TM ->> Occ: create Prenotazione(...)

                TM ->> GP: aggiungiPrenotazione(occ)
                activate GP
                GP -->> TM: EsitoPrenotazione
                deactivate GP

                opt EsitoPrenotazione == PRENOTAZIONE_OK
                    Note over TM: backupInserite.add(occ)
                end
            end
        end

    else ricorrente == false
        TM ->> GP: aggiungiPrenotazione(p)
        activate GP
        GP -->> TM: EsitoPrenotazione
        deactivate GP

        opt EsitoPrenotazione == PRENOTAZIONE_OK
            Note over TM: backupInserite.add(p)
        end
    end

    %% Gestione esito inserimenti, salvataggio e rollback su errore
    alt EsitoPrenotazione != PRENOTAZIONE_OK
        loop per ogni elem in backupInserite
            TM ->> GP: rimuoviPrenotazione(elem)
        end
        Note over TM: esitoFinale = EsitoPrenotazione

    else EsitoPrenotazione == PRENOTAZIONE_OK
        TM ->> FM: salvaPrenotazioni()
        activate FM

        alt salvataggio riuscito
            FM -->> TM: void
        else lancia ScritturaException
            FM --x TM: ScritturaException
        end
        deactivate FM

        alt salvataggio riuscito
            Note over TM: esitoFinale = SUCCESS
        else ScritturaException
            loop per ogni elem in backupInserite
                TM ->> GP: rimuoviPrenotazione(elem)
            end
            Note over TM: esitoFinale = ERRORE_SALVATAGGIO
        end
    end

    TM -->> Operatore: esitoTm
    deactivate TM
```