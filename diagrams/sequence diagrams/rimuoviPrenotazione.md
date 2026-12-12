```mermaid
%% Diagramma di sequenza: rimozione prenotazione (solo caso di successo)
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as taskManager:TaskManager
    participant GP as gestorePrenotazioni:GestorePrenotazioni
    participant P as p:Prenotazione
    participant D as dummy:Prenotazione
    participant FM as fileManager:FileManager

    Operatore ->> TM: rimuoviPrenotazioneTm(p, eliminaRicorrenze)
    activate TM

    TM ->> GP: rimuoviPrenotazione(p, eliminaRicorrenze)
    activate GP

    GP ->> P: getDataInizio()
    activate P
    P -->> GP: dataCorrente
    deactivate P

    GP ->> GP: rimuove p dal TreeSet associato a dataCorrente
    activate GP
    deactivate GP
    Note over GP: rimosse = [p]<br/>(se il TreeSet resta vuoto rimuove anche la chiave)

    opt eliminaRicorrenze == true
        GP ->> P: isRicorrente()
        activate P
        P -->> GP: ricorrente: boolean
        deactivate P

        opt ricorrente == true
            GP ->> P: getDataFine()
            activate P
            P -->> GP: dataFine
            deactivate P

            loop finché dataCorrente + 1 settimana non supera dataFine
                Note over GP: dataCorrente = dataCorrente + 1 settimana
                opt esistono prenotazioni in dataCorrente
                    GP ->> D: new Prenotazione(campi di p, dataCorrente, dataFine, idSerie)
                    Note over GP: equals confronta dataInizio, oraInizio e idSerie,<br/>quindi dummy individua l'occorrenza della serie
                    opt rimozione di dummy riuscita
                        Note over GP: rimosse.add(dummy)
                    end
                end
            end
        end
    end

    GP -->> TM: rimosse: List<Prenotazione>
    deactivate GP

    TM ->> FM: salvaPrenotazioni(gp)
    activate FM
    FM -->> TM: void
    deactivate FM

    TM -->> Operatore: EsitoTm.SUCCESS
    deactivate TM
```
