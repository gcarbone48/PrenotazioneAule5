```mermaid
classDiagram
    class Application {
        <<JavaFX>>
    }

    class Initializable {
        <<interface>>
    }

    namespace it.unisa.diem.se.prenotazioneaule5.gui {
        class controllerMain {
            + initialize(URL url, ResourceBundle rb) void

            + setTaskManager(TaskManager taskManager) void

            - onCercaAule(ActionEvent event) void

            - onAggiungiAula(ActionEvent event) void

            - onRimuoviAula(ActionEvent event) void

            - onModificaAula(ActionEvent event) void

            - onCercaDocenti(ActionEvent event) void

            - onAzzeraDocenti(ActionEvent event) void

            - onAggiungiDocente(ActionEvent event) void
 
            - onRimuoviDocente(ActionEvent event) void

            - onModificaDocente(ActionEvent event) void

            - onFiltraPrenotazioni(ActionEvent event) void

            - onAzzeraPrenotazioni(ActionEvent event) void

            - onNuovaPrenotazione(ActionEvent event) void

            - onRimuoviPrenotazione(ActionEvent event) void

        }
    }

    class TaskManager {
        <<managers>>
    }

    Initializable <|.. controllerMain
    controllerMain --> "1" TaskManager : utilizza


```