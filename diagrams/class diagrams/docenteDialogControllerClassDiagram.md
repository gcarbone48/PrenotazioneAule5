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
        + initData(Docente d) void
        -validaCampi() boolean
    }


    Initializable <|.. DocenteDialogController


    DocenteDialogController <.. ControllerMain : usata da

    DocenteDialogController ..> Docente : crea

```
