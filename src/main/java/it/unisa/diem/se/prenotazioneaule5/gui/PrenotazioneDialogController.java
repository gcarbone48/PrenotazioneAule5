package it.unisa.diem.se.prenotazioneaule5.gui;

import it.unisa.diem.se.prenotazioneaule5.entities.*;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.util.Callback;
import javafx.util.StringConverter;

/**
 * @brief Controller JavaFX per la finestra di dialogo di inserimento prenotazione
 * 
 * @invariant I componenti @FXML sono inizializzati dal loader JavaFX prima dell'invocazione di initialize.
 * @author giuse
 */
public class PrenotazioneDialogController implements Initializable {

    /*  ATTRIBUTI FXML */ 
    
    @FXML
    private DialogPane dialogPane;
    @FXML
    private Label lblPrenotazioneDialog;
    @FXML
    private TextField tfNPnomeAttivita;
    @FXML
    private ComboBox<TipoAttivita> cbNPtipoAttivita; 
    @FXML
    private ComboBox<Docente> cbNPdocente;      
    @FXML
    private ComboBox<Aula> cbNPaula;         
    @FXML
    private CheckBox chbNPricorrente;
    @FXML
    private DatePicker dpNPdataInizio;
    @FXML
    private DatePicker dpNPdataFine;
    @FXML
    private ComboBox<LocalTime> cbNPoraInizio;
    @FXML
    private ComboBox<LocalTime> cbNPoraFine;
    @FXML
    private Label lblErrore;
    
    
    
    private static final LocalTime ORA_INIZIO_GIORNATA = LocalTime.of(8,30);
    private static final LocalTime ORA_FINE_GIORNATA = LocalTime.of (18,30);
    private static final int INTERVALLO_MINUTI = 30;
    private static final DateTimeFormatter FORMATO_ORA = DateTimeFormatter.ofPattern("HH:mm");
    
            
    /**
     * @brief metodo chiamato immediatamente da JavaFX per caricare le risorse. Bisogna inizializzare
     * cbNPtipoAttivita, cbNPoraInizio, cbNPoraFine, e gestire chbNPricorrente (dpNPdataFine disabilitato
     * di default)
     * 
     * @param url L'ubicazione usata per risolvere i percorsi relativi per l'oggetto radice, oppure null se non nota.
     * @param rb Le risorse usate per localizzare l'oggetto radice, oppure null se l'oggetto non è stato localizzato.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbNPtipoAttivita.getItems().setAll(TipoAttivita.values());
        
        cbNPdocente.setConverter(new StringConverter<Docente>() {
            @Override
            public String toString(Docente docente) {
                if (docente == null) return "";
                return docente.getNome() + " " + docente.getCognome()
                        + " (" + docente.getEmail() + ")";
            }

            @Override
            public Docente fromString(String testo) {
                return null;
            }
        });

        cbNPaula.setConverter(new StringConverter<Aula>() {
            @Override
            public String toString(Aula aula) {
                if (aula == null) return "";
                return aula.getNome() + " (" + aula.getId() + ")"
                        + " — " + aula.getEdificio() + ", piano " + aula.getPiano();
            }

            @Override
            public Aula fromString(String testo) {
                return null;
            }
        });

        List<LocalTime> orari = new ArrayList<>();
        for (LocalTime ora = ORA_INIZIO_GIORNATA;
                !ora.isAfter(ORA_FINE_GIORNATA);
                ora = ora.plusMinutes(INTERVALLO_MINUTI)) {
            orari.add(ora);
        }
        cbNPoraInizio.getItems().setAll(orari);
        cbNPoraFine.getItems().setAll(orari);

        StringConverter<LocalTime> convertitoreOrario = new StringConverter<LocalTime>() {
            @Override
            public String toString(LocalTime ora) {
                return ora == null ? "" : ora.format(FORMATO_ORA);
            }

            @Override
            public LocalTime fromString(String testo) {
                return testo == null || testo.trim().isEmpty()
                        ? null : LocalTime.parse(testo.trim(), FORMATO_ORA);
            }
        };
        cbNPoraInizio.setConverter(convertitoreOrario);
        cbNPoraFine.setConverter(convertitoreOrario);

        LocalDate oggi = LocalDate.now();
        LocalDate limite = oggi.plusMonths(6);
        Callback<DatePicker, DateCell> selettoreDateConsentite = picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate data, boolean vuoto) {
                super.updateItem(data, vuoto);
                setDisable(vuoto || data == null || data.isBefore(oggi) || data.isAfter(limite));
            }
        };
        dpNPdataInizio.setEditable(false);
        dpNPdataFine.setEditable(false);
        dpNPdataInizio.setDayCellFactory(selettoreDateConsentite);
        dpNPdataFine.setDayCellFactory(selettoreDateConsentite);

        dpNPdataFine.setDisable(true);
        chbNPricorrente.selectedProperty().addListener((osservabile, precedente, selezionata) -> {
            dpNPdataFine.setDisable(!selezionata);

            if (!selezionata) {
               dpNPdataFine.setValue(dpNPdataInizio.getValue());
            } else if (dpNPdataFine.getValue() == null) {
               dpNPdataFine.setValue(dpNPdataInizio.getValue());
            }
        });

        dpNPdataInizio.valueProperty().addListener((osservabile, precedente, nuovaData) -> {
            if (nuovaData == null) {
                dpNPdataFine.setValue(null);
            } else if (!chbNPricorrente.isSelected()) {
                dpNPdataFine.setValue(nuovaData);
            } else if (dpNPdataFine.getValue() == null
                    || dpNPdataFine.getValue().isBefore(nuovaData)) {
                dpNPdataFine.setValue(nuovaData);
            }
        });

        cbNPoraInizio.valueProperty().addListener((osservabile, precedente, inizio) -> {
            LocalTime fineSelezionata = cbNPoraFine.getValue();
            cbNPoraFine.getItems().clear();
            if (inizio != null) {
                for (LocalTime ora : orari) {
                 if (ora.isAfter(inizio)) {
                     cbNPoraFine.getItems().add(ora);
                }
             }
            } else {
                    cbNPoraFine.getItems().addAll(orari);
                }
            if (fineSelezionata != null && cbNPoraFine.getItems().contains(fineSelezionata)) {
                cbNPoraFine.setValue(fineSelezionata);
            } else {
                cbNPoraFine.getSelectionModel().clearSelection();
            }
        });

        lblErrore.setText("");
        lblErrore.setVisible(false);
        lblErrore.setManaged(false);
        
        
    }
    
    /**
     * @brief Popola cbNPdocente e cbNPaula con le liste passate dal ControllerMain.
     * @param docenti lista dei docenti per popolare la comboBox
     * @param aule lista delle aule per popolare la comboBox
     * @pre docenti != null && aule != null
     * @post Le tendine di docenti e aule sono popolate
     */
    public void initData(List<Docente> docenti, List<Aula> aule){
        cbNPdocente.getItems().setAll(docenti);
        cbNPaula.getItems().setAll(aule);
    }
    
    /**
     * @brief Verifica la validità formale dei campi inseriti nel form.
     * In caso di dati mancanti o incoerenti imposta il messaggio di errore su lblErrore.
     *
     * @return true se tutti i campi sono validi, false altrimenti
     * @pre I componenti @FXML sono inizializzati
     * @post Se restituisce false, lblErrore mostra la descrizione dell'errore
     */
    private boolean validaCampi() {
         lblErrore.setText("");
        lblErrore.setVisible(false);
        lblErrore.setManaged(false);

        String errore = null;
        if (tfNPnomeAttivita.getText() == null || tfNPnomeAttivita.getText().trim().isEmpty()) {
            errore = "Il nome dell'attività non può essere vuoto.";
        } else if (cbNPtipoAttivita.getValue() == null) {
            errore = "Seleziona il tipo di attività.";
        } else if (cbNPdocente.getValue() == null) {
            errore = "Seleziona un docente presente nel sistema.";
        } else if (cbNPaula.getValue() == null) {
            errore = "Seleziona un'aula presente nel sistema.";
        } else if (dpNPdataInizio.getValue() == null) {
            errore = "Seleziona la data di inizio.";
        } else if (chbNPricorrente.isSelected() && dpNPdataFine.getValue() == null) {
            errore = "Seleziona la data di fine.";
        } else if (cbNPoraInizio.getValue() == null) {
            errore = "Seleziona l'ora di inizio.";
        } else if (cbNPoraFine.getValue() == null) {
            errore = "Seleziona un'ora di fine successiva a quella di inizio.";
        }

        boolean ricorrente = chbNPricorrente.isSelected();
        LocalDate dataInizio = dpNPdataInizio.getValue();
        LocalDate dataFine = ricorrente
                ? (dpNPdataFine.getValue() != null ? dpNPdataFine.getValue() : dataInizio)
                : dataInizio;

        LocalDate oggi = LocalDate.now();
        LocalDate limite = oggi.plusMonths(6);

        if (errore == null && (dataInizio.isBefore(oggi)
              || dataFine.isBefore(oggi)
              || dataInizio.isAfter(limite)
              || dataFine.isAfter(limite))) {
            errore = "Le date devono essere comprese tra oggi e i sei mesi successivi.";
        }
        if (errore == null && ricorrente && dataFine.isBefore(dataInizio)) {
            errore = "La data di fine ricorrenza non può precedere la data di inizio.";
        }
        if (errore == null && !cbNPoraFine.getValue().isAfter(cbNPoraInizio.getValue())) {
            errore = "L'ora di fine deve essere successiva all'ora di inizio.";
        }
        if (errore == null && (cbNPoraInizio.getValue().isBefore(ORA_INIZIO_GIORNATA)
                || cbNPoraInizio.getValue().isAfter(ORA_FINE_GIORNATA)
                || cbNPoraFine.getValue().isBefore(ORA_INIZIO_GIORNATA)
                || cbNPoraFine.getValue().isAfter(ORA_FINE_GIORNATA)
                || cbNPoraInizio.getValue().getMinute() % INTERVALLO_MINUTI != 0
                || cbNPoraFine.getValue().getMinute() % INTERVALLO_MINUTI != 0
                || cbNPoraInizio.getValue().getSecond() != 0
                || cbNPoraFine.getValue().getSecond() != 0)) {
            errore = "Gli orari devono essere a intervalli di 30 minuti tra le 08:30 e le 18:30.";
        }
       if (errore == null && dpNPdataInizio.getValue().equals(oggi)
            && LocalDateTime.of(dpNPdataInizio.getValue(), cbNPoraInizio.getValue())
                .isBefore(LocalDateTime.now())) {
            errore = "La data e l'ora di inizio non possono essere nel passato.";
        }

        if (errore != null) {
            lblErrore.setText(errore);
            lblErrore.setVisible(true);
            lblErrore.setManaged(true);
            return false;
        }
        return true;
    }
    
    /**
     * @brief Costruisce e restituisce l'oggetto Prenotazione a partire dai valori inseriti nei controlli del form.
     *
     * @return La nuova Prenotazione costruita con i dati del form
     * @pre Tutti i campi obbligatori sono stati validati
     */
    public Prenotazione costruisciPrenotazione() {
        if (!validaCampi()) {
            return null;
        }

        LocalDate dataInizio = dpNPdataInizio.getValue();
        LocalDate dataFine = chbNPricorrente.isSelected()
                ? dpNPdataFine.getValue() : dataInizio;
        String nomeAttivita = tfNPnomeAttivita.getText().trim();

        return new Prenotazione(cbNPaula.getValue(), cbNPdocente.getValue(),
                cbNPtipoAttivita.getValue(), nomeAttivita, dataInizio, dataFine,
                cbNPoraInizio.getValue(), cbNPoraFine.getValue(),
                chbNPricorrente.isSelected());
    }
}