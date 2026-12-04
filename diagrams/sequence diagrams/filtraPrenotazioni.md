```mermaid
%% Diagramma di sequenza: filtraggio prenotazioni per aula e/o docente
sequenceDiagram
    autonumber
    actor Operatore
    participant TM as taskManager:TaskManager
    participant GP as gestorePrenotazioni:GestorePrenotazioni
    participant P as p:Prenotazione

    Operatore ->>+ TM: filtraPrenotazioniTm(a, d)
    TM ->>+ GP: filtraPrenotazioni(a, d)

    Note over GP: crea listaRisultato vuota e cattura istante attuale

    loop per ogni prenotazione p in collezione
        GP ->>+ P: isScaduta()
        P -->>- GP: scaduta: boolean

        opt scaduta == false
            alt a == null && d == null [nessun filtro]
                Note over GP: aggiunge p a listaRisultato

            else a == null && d != null [solo docente]
                GP ->>+ P: getDocente()
                P -->>- GP: docenteP
                opt docenteP.equals(d)
                    Note over GP: aggiunge p a listaRisultato
                end

            else a != null && d == null [solo aula]
                GP ->>+ P: getAula()
                P -->>- GP: aulaP
                opt aulaP.equals(a)
                    Note over GP: aggiunge p a listaRisultato
                end

            else a != null && d != null [aula e docente]
                GP ->>+ P: getAula()
                P -->>- GP: aulaP
                GP ->>+ P: getDocente()
                P -->>- GP: docenteP
                opt aulaP.equals(a) && docenteP.equals(d)
                    Note over GP: aggiunge p a listaRisultato
                end
            end
        end
    end

    GP -->>- TM: listaRisultato
    TM -->>- Operatore: listaRisultato
```