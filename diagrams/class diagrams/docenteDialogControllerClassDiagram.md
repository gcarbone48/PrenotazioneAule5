```mermaid

classDiagram
    direction TB

    class Initializable {
        <<interface>>
        +initialize(url: URL, rb: ResourceBundle) void
    }

    class DocenteDialogController {
        +initialize(url: URL, rb: ResourceBundle) void
        +getDocenteInserito() Docente
        -validaCampi() boolean
    }


    Initializable <|.. DocenteDialogController


    DocenteDialogController ..> controllerMain : usata da

    DocenteDialogController ..> Docente : crea

```
