```mermaid
classDiagram
    direction TB

    class Initializable {
        <<interface>>
        +initialize(url: URL, rb: ResourceBundle) void
    }

    class AulaDialogController {
        +initialize(url: URL, rb: ResourceBundle) void
        +initData(Aula aula) void
        +getAulaInserita() Aula
        -validaCampi() boolean
    }

    Initializable <|.. AulaDialogController

    AulaDialogController <.. ControllerMain : usata da

    AulaDialogController ..> Aula : crea

```
