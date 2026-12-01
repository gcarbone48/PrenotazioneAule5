```mermaid
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as :TaskManager
    participant GP as gestorePrenotazione:GestorePrenotazione
    participant P as p:Prenotazione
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

        Note over TM: Inizializza esito = PRENOTAZIONE_OK<br/>e lista temporanea inserite = []

        TM ->> GP: aggiungiPrenotazione(p)
        activate GP
        GP -->> TM: esito
        deactivate GP

        opt esito == PRENOTAZIONE_OK
            Note over TM: inserite.add(p)

            loop per ogni settimana da dataInizio a dataFine
                create participant Occ as occ:Prenotazione
                TM ->> Occ: <<create>> Prenotazione(...)
                
                TM ->> GP: aggiungiPrenotazione(occ)
                activate GP
                GP -->> TM: esito
                deactivate GP

                opt esito == PRENOTAZIONE_OK
                    Note over TM: inserite.add(occ)
                end
            end
        end

        opt esito != PRENOTAZIONE_OK
            loop per ogni elemento in inserite
                TM ->> GP: rimuoviPrenotazione(elem)
                activate GP
                GP -->> TM: void
                deactivate GP
            end
        end

    else ricorrente == false
        TM ->> GP: aggiungiPrenotazione(p)
        activate GP
        GP -->> TM: esito
        deactivate GP
    end

    opt esito == PRENOTAZIONE_OK
        TM ->> FM: salvaPrenotazioni()
        activate FM
        FM -->> TM: void
        deactivate FM
    end

    TM -->> Operatore: esito
    deactivate TM

```