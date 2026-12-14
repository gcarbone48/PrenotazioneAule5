```mermaid
flowchart TD
    I((Inizio)) --> A["TaskManager:<br/>modificaEntitàTm(rif, nuovaEntità)"]
    A --> B["copia = new Entita(rifData...)<br/>(salva stato precedente)"]
    B --> C["esito = gestoreEntità.modificaEntità(rif, nuoviCampi...)"]
    C --> D{esito == OK?}
    D -- No --> E["Restituisci EsitoTm (esito)"]
    D -- Sì --> F["fileManager.salvaEntità(gestoreEntità)<br/>fileManager.salvaPrenotazioni(gp)"]
    F --> G{Scritture riuscite?}
    G -- Sì --> H["Restituisci<br/>EsitoTm.SUCCESS"]
    G -- "No (ScritturaException)" --> L["gestoreEntità.modificaEntità(rif, copia.getCampi()...)"]
    L --> M["fileManager.salvaEntità(gestoreEntità)<br/>(riallinea il file delle entità)"]
    M --> N["Restituisci<br/>EsitoTm.ERRORE_SALVATAGGIO"]
    E --> Z(((Fine)))
    H --> Z
    N --> Z
```
