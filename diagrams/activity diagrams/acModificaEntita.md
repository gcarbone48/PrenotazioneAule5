```mermaid
flowchart TD
    Start((Inizio)) --> CallMod["TaskManager: modificaEntitàTm(rif, nuovaEntità)"]
    CallMod --> CheckNull{"rif == null o nuovaEntità == null?"}
    CheckNull -- Sì --> RetDati["Restituisci EsitoTm.DATI_NON_VALIDI"] --> End(((Fine)))

    CheckNull -- No --> SaveOld["Memorizza i campi attuali dell'entità<br/>(per Aula: vecchia = ricercaId(vecchioId),<br/>se null restituisce NON_TROVATO)"]

    SaveOld --> ExecMod["esito = gestoreEntità.modificaEntità(rif, nuoviCampi...)"]
    ExecMod --> CheckEsito{"esito == OK?"}

    CheckEsito -- No --> RetAnn["Restituisci traduci(esito) in EsitoTm<br/>(NON_TROVATO / ID_DUPLICATO / EMAIL_DUPLICATA)"] --> End

    CheckEsito -- Sì --> CallSalva["fileManager.salvaEntità(gestoreEntità)<br/>fileManager.salvaPrenotazioni(gestorePrenotazioni)"]
    CallSalva --> CheckScrittura{"Scrittura riuscita?"}

    CheckScrittura -- Sì --> RetOk["Restituisci EsitoTm.SUCCESS"] --> End

    CheckScrittura -- No (ScritturaException) --> Restore["gestoreEntità.modificaEntità(rif, campi memorizzati...)"]
    Restore --> RetErr["Restituisci EsitoTm.ERRORE_SALVATAGGIO"] --> End
```
