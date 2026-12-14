/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package it.unisa.diem.se.prenotazioneaule5.gui;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
import it.unisa.diem.se.prenotazioneaule5.entities.Prenotazione;
import it.unisa.diem.se.prenotazioneaule5.entities.TipoAttivita;
import it.unisa.diem.se.prenotazioneaule5.managers.EsitoTm;
import it.unisa.diem.se.prenotazioneaule5.managers.TaskManager;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.util.Duration;




/**
 * @class controllerMain.java
 * @brief Controller principale per la gestione dell'interfaccia grafica di UniDesk.
 * 
 * Gestisce la vista principale dell'applicazione, coordinando le schede relative
 * ad Aule, Docenti e Prenotazioni e i rispettivi eventi di interazione utente.
 * 
 */
public class ControllerMain implements Initializable {

    @FXML
    private TabPane tabPane;
    @FXML
    private Tab AuleTab;
    @FXML
    private ChoiceBox<String> filterRicercaAule;
    @FXML
    private TextField ricercaAuletf;
    @FXML
    private Button cercaAuleButton;
    @FXML
    private DatePicker datePickerAule;
    @FXML
    private ChoiceBox<LocalTime> oraInizioAulaFilter;
    @FXML
    private ChoiceBox<LocalTime> oraFineAulaFilter;
    @FXML
    private TableView<Aula> auleTable;
    @FXML
    private TableColumn<Aula, String> codiceAuleColumn;
    @FXML
    private TableColumn<Aula, String> nomeAuleColumn;
    @FXML
    private TableColumn<Aula, String> edificioAuleColumn;
    @FXML
    private TableColumn<Aula, String> pianoAuleColumn;
    @FXML
    private TableColumn<Aula, Integer> capienzaAuleColumn;
    @FXML
    private Label aulaPlaceholder;
    @FXML
    private Button aggiungiAulaButton;
    @FXML
    private Button rimuoviAulaButton;
    @FXML
    private Button modificaAulaButton;
    @FXML
    private Label lblResultAule;
    @FXML
    private Tab docentiTab;
    @FXML
    private TextField ricercaDocenteField;
    @FXML
    private Button cercaDocentiButton;
    @FXML
    private Button azzeraDocentiButton;
    @FXML
    private TableView<Docente> docentiTable;
    @FXML
    private TableColumn<Docente, String> cognomeDocenteColumn;
    @FXML
    private TableColumn<Docente, String> nomeDocenteColumn;
    @FXML
    private TableColumn<Docente, String> emailDocenteColumn;
    @FXML
    private Label docentiPlaceholder;
    @FXML
    private Button aggiungiDocenteButton;
    @FXML
    private Button rimuoviDocenteButton;
    @FXML
    private Button modificaDocenteButton;
    @FXML
    private Label lblResultDocenti;
    @FXML
    private Tab PrenotazioniTab;
    @FXML
    private ChoiceBox<Aula> aulaPickerPrenotazioni;
    @FXML
    private ChoiceBox<Docente> docentePickerPrenotazione;
    @FXML
    private Button filterPrenotazioniButton;
    @FXML
    private Button azzeraPrenotazioniButton;
    @FXML
    private TableView<Prenotazione> prenotazioniTable;
    @FXML
    private TableColumn<Prenotazione, LocalDate> dataPrenotazioneColumn;
    @FXML
    private TableColumn<Prenotazione, LocalTime> inizioPrenotazioneColumn;
    @FXML
    private TableColumn<Prenotazione, LocalTime> finePrenotazioneColumn;
    @FXML
    private TableColumn<Prenotazione, Aula> aulaPrenotazioneColumn;
    @FXML
    private TableColumn<Prenotazione, Docente> docentePrenotazioneColumn;
    @FXML
    private TableColumn<Prenotazione, TipoAttivita> tipoPrenotazioneColumn;
    @FXML
    private TableColumn<Prenotazione, String> attivitaPrenotazioneColumn;
    @FXML
    private TableColumn<Prenotazione, Boolean> ricorrentePrenotazioneColumn;
    @FXML
    private Label prenotazioniPlaceholder;
    @FXML
    private Button nuovaPrenotazioneButton;
    @FXML
    private Button rimuoviPrenotazioneButton;
    @FXML
    private Label lblResultPrenotazione;
    @FXML
    private Label dataAttuale;
    
    
    /** Controller centrale della logica applicativa e della persistenza usato dalla GUI */
    private TaskManager taskManager;

    /**
     * @brief Inizializza il controller della classe.
     * 
     * Viene chiamato automaticamente dopo che il file FXML è stato caricato completamente.
     * 
     * @param url L'ubicazione utilizzata per risolvere i percorsi relativi per l'oggetto root, o null.
     * @param rb Le risorse utilizzate per localizzare l'oggetto root, o null se non localizzato.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        codiceAuleColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nomeAuleColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        edificioAuleColumn.setCellValueFactory(new PropertyValueFactory<>("edificio"));
        pianoAuleColumn.setCellValueFactory(new PropertyValueFactory<>("piano"));
        capienzaAuleColumn.setCellValueFactory(new PropertyValueFactory<>("capienza"));
        cognomeDocenteColumn.setCellValueFactory(new PropertyValueFactory<>("cognome"));
        nomeDocenteColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        emailDocenteColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        dataPrenotazioneColumn.setCellValueFactory(new PropertyValueFactory<>("dataInizio"));
        inizioPrenotazioneColumn.setCellValueFactory(new PropertyValueFactory<>("oraInizio"));
        finePrenotazioneColumn.setCellValueFactory(new PropertyValueFactory<>("oraFine"));
        aulaPrenotazioneColumn.setCellValueFactory(new PropertyValueFactory<>("aula"));
        docentePrenotazioneColumn.setCellValueFactory(new PropertyValueFactory<>("docente"));
        tipoPrenotazioneColumn.setCellValueFactory(new PropertyValueFactory<>("attivita"));
        attivitaPrenotazioneColumn.setCellValueFactory(new PropertyValueFactory<>("nomeAttivita"));
        ricorrentePrenotazioneColumn.setCellValueFactory(new PropertyValueFactory<>("ricorrente"));
        
        DateTimeFormatter formato =
        DateTimeFormatter.ofPattern("EEEE dd/MM/yyyy · HH:mm", Locale.ITALIAN);

        
        Timeline orologio = new Timeline(
             new KeyFrame(Duration.seconds(1), e -> {
             String dataOra = LocalDateTime.now().format(formato);
             dataAttuale.setText(
                 dataOra.substring(0, 1).toUpperCase(Locale.ITALIAN) + dataOra.substring(1)
             );
            })
        );
         orologio.setCycleCount(Timeline.INDEFINITE);
         orologio.play();

        aulaPrenotazioneColumn.setCellFactory(col -> new TableCell<Prenotazione, Aula>() {
            @Override protected void updateItem(Aula aula, boolean empty) {
                super.updateItem(aula, empty);
                setText(empty || aula == null ? null : aula.getNome() + " (" + aula.getId() + ")");
            }
        });
        docentePrenotazioneColumn.setCellFactory(col -> new TableCell<Prenotazione, Docente>() {
            @Override protected void updateItem(Docente docente, boolean empty) {
                super.updateItem(docente, empty);
                setText(empty || docente == null ? null : docente.getCognome() + " " + docente.getNome());
            }
        });

        filterRicercaAule.getItems().setAll("Nome", "Codice", "Capienza");
        filterRicercaAule.getSelectionModel().selectFirst();
        for (LocalTime ora = LocalTime.of(8, 30); !ora.isAfter(LocalTime.of(18, 30)); ora = ora.plusMinutes(30)) {
            oraInizioAulaFilter.getItems().add(ora);
            oraFineAulaFilter.getItems().add(ora);
        }
        oraInizioAulaFilter.setConverter(new StringConverter<LocalTime>() {
            @Override public String toString(LocalTime value) { return value == null ? "" : value.toString(); }
            @Override public LocalTime fromString(String value) { return value == null || value.trim().isEmpty() ? null : LocalTime.parse(value); }
        });
        oraFineAulaFilter.setConverter(oraInizioAulaFilter.getConverter());
        LocalDate oggi = LocalDate.now();
        datePickerAule.setEditable(false);
        datePickerAule.setDayCellFactory(picker -> new javafx.scene.control.DateCell() {
            @Override public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                setDisable(empty || date == null || date.isBefore(oggi) || date.isAfter(oggi.plusMonths(6)));
            }
        });
        datePickerAule.setValue(oggi);

        File directoryDati = new File(System.getProperty("user.home"), ".prenotazioneaule5");
        try {
            java.nio.file.Files.createDirectories(directoryDati.toPath());
        } catch (IOException e) {
            mostraErrore("Archivio", "Impossibile creare la cartella dei dati: " + e.getMessage());
        }
        String percorsoArchivio = new File(directoryDati, "archivio").getPath();
        taskManager = new TaskManager(percorsoArchivio);
        EsitoTm esitoCaricamento = taskManager.carica();
        if (esitoCaricamento != EsitoTm.SUCCESS) {
            mostraErrore("Caricamento dati", esitoCaricamento.getMessaggio());
        }

        aulaPlaceholder.setText("Nessuna aula da mostrare.");
        docentiPlaceholder.setText("Nessun docente da mostrare.");
        prenotazioniPlaceholder.setText("Nessuna prenotazione da mostrare.");
        lblResultAule.setText("");
        lblResultDocenti.setText("");
        lblResultPrenotazione.setText("");
        auleTable.getItems().setAll(taskManager.getListaAule());
        docentiTable.getItems().setAll(taskManager.getListaDocenti());
        prenotazioniTable.getItems().setAll(taskManager.getListaPrenotazioniAttive());
        aulaPickerPrenotazioni.getItems().setAll(taskManager.getListaAule());
        aulaPickerPrenotazioni.setConverter(new StringConverter<Aula>() {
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
        docentePickerPrenotazione.getItems().setAll(taskManager.getListaDocenti());
        docentePickerPrenotazione.setConverter(new StringConverter<Docente>() {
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
        
        PrenotazioniTab.selectedProperty().addListener((osservabile, prima, selezionata) -> {
            if (selezionata) {
                prenotazioniTable.refresh();
            }
              
        });
        
        Platform.runLater(() -> {
                tabPane.getScene().getWindow().setOnCloseRequest(event -> {
                    EsitoTm esito = taskManager.salva();

                    if (esito != EsitoTm.SUCCESS) {
                        event.consume();
                        mostraErrore("Salvataggio", esito.getMessaggio());
                    }
                });
        });
    }
      

    /**
     * @brief Gestisce l'evento di ricerca delle aule.
     * @param event L'evento di azione generato dal click sul bottone di ricerca.
     */
    
    @FXML
    private void onCercaAule(ActionEvent event) {
        String query = ricercaAuletf.getText() == null ? "" : ricercaAuletf.getText().trim();
        List<Aula> risultato = taskManager.getListaAule();

        if (!query.isEmpty()) {
            if ("Nome".equals(filterRicercaAule.getValue())) {
                risultato = taskManager.filtraAuleNome(query);
            } else if ("Codice".equals(filterRicercaAule.getValue())) {
                risultato = taskManager.filtraAuleCodice(query);
            } else {
                try {
                    risultato = taskManager.filtraAuleCapienza(Integer.parseInt(query));
                } catch (NumberFormatException e) {
                    mostraErrore("Ricerca aule", "Inserisci una capienza intera positiva.");
                    return;
                }
                if (risultato == null) {
                    mostraErrore("Ricerca aule", "La capienza deve essere maggiore di zero.");
                    return;
                }
            }
        }
        
       LocalTime inizio = oraInizioAulaFilter.getValue();
        LocalTime fine = oraFineAulaFilter.getValue();
        if (inizio != null || fine != null) {
            LocalDate data = datePickerAule.getValue();
            if (data == null || inizio == null || fine == null || !inizio.isBefore(fine)) {
                mostraErrore("Ricerca disponibilità", "Seleziona data, ora iniziale e ora finale valide.");
                return;
            }
            List<Aula> disponibili = taskManager.cercaAuleDisponibili(data, inizio, fine);
            if (disponibili == null) {
                mostraErrore("Ricerca disponibilità", "La fascia oraria inserita non è valida.");
                return;
            }
            risultato = new ArrayList<Aula>(risultato);
            risultato.retainAll(disponibili);
        }

        auleTable.getItems().setAll(risultato);
        lblResultAule.setText(risultato.size() + " aula/e trovata/e.");
        
    }

    /**
     * @brief Gestisce l'apertura del modulo per l'aggiunta di una nuova aula.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */
    
    @FXML
    private void onAggiungiAula(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenotazioneaule5/aulaDialog.fxml"));
            DialogPane pane = loader.load();
            AulaDialogController controller = loader.getController();
            Dialog<ButtonType> dialog = new Dialog<ButtonType>();
            dialog.setTitle("Aggiungi aula");
            dialog.setDialogPane(pane);

            Aula[] aula = new Aula[1];
            pane.lookupButton(ButtonType.OK).addEventFilter(ActionEvent.ACTION, e -> {
                aula[0] = controller.getAulaInserita();
                if (aula[0] == null) e.consume();
            });

            if (dialog.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                EsitoTm esito = taskManager.aggiungiAulaTm(aula[0]);
                if (esito == EsitoTm.SUCCESS) {
                    List<Aula> aule = taskManager.getListaAule();
                    auleTable.getItems().setAll(aule);
                    aulaPickerPrenotazioni.getItems().setAll(aule);
                    lblResultAule.setText("Aula aggiunta.");
                } else mostraErrore("Aggiunta aula", esito.getMessaggio());
            }
        } catch (IOException e) {
            mostraErrore("Aggiunta aula", "Impossibile aprire il dialogo.");
        }
    }

    /**
     * @brief Gestisce la rimozione dell'aula selezionata.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */
    
    @FXML
    private void onRimuoviAula(ActionEvent event) {
        Aula aula = auleTable.getSelectionModel().getSelectedItem();
        if (aula == null) {
            mostraErrore("Rimozione aula", "Seleziona un'aula.");
            return;
        }
        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION,
                "Rimuovere l'aula e le prenotazioni associate?", ButtonType.CANCEL, ButtonType.OK);
        if (conferma.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) return;

        EsitoTm esito = taskManager.hardCancelAula(aula);
        if (esito == EsitoTm.SUCCESS) {
            List<Aula> aule = taskManager.getListaAule();
            auleTable.getItems().setAll(aule);
            aulaPickerPrenotazioni.getItems().setAll(aule);
            if (!aule.contains(aulaPickerPrenotazioni.getValue())) aulaPickerPrenotazioni.setValue(null);
            prenotazioniTable.getItems().setAll(taskManager.getListaPrenotazioniAttive());
            lblResultAule.setText("Aula rimossa e prenotazioni associate eliminate."); // REQUISITO NICE TO HAVE
        } else mostraErrore("Rimozione aula", esito.getMessaggio());
    }

    /**
     * @brief Gestisce la modifica dei dati dell'aula selezionata.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */ 
    
    @FXML
    private void onModificaAula(ActionEvent event) {
         Aula originale = auleTable.getSelectionModel().getSelectedItem();
        if (originale == null) {
            mostraErrore("Modifica aula", "Seleziona un'aula.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenotazioneaule5/aulaDialog.fxml"));
            DialogPane pane = loader.load();
            AulaDialogController controller = loader.getController();
            controller.initData(originale);
            Dialog<ButtonType> dialog = new Dialog<ButtonType>();
            dialog.setTitle("Modifica aula");
            dialog.setDialogPane(pane);

            Aula[] nuovaAula = new Aula[1];
            pane.lookupButton(ButtonType.OK).addEventFilter(ActionEvent.ACTION, e -> {
                nuovaAula[0] = controller.getAulaInserita();
                if (nuovaAula[0] == null) e.consume();
            });

            if (dialog.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                EsitoTm esito = taskManager.modificaAulaTm(originale.getId(), nuovaAula[0]);
                if (esito == EsitoTm.SUCCESS) {
                    auleTable.getItems().setAll(taskManager.getListaAule());
                    aulaPickerPrenotazioni.getItems().setAll(taskManager.getListaAule());
                    lblResultAule.setText("Aula modificata.");
                } else mostraErrore("Modifica aula", esito.getMessaggio());
            }
        } catch (IOException e) {
            mostraErrore("Modifica aula", "Impossibile aprire il dialogo.");
        }
    }
    @FXML
    private void onAzzeraAula(ActionEvent event) {
        ricercaAuletf.clear();
        filterRicercaAule.getSelectionModel().selectFirst();
        datePickerAule.setValue(null);
        oraInizioAulaFilter.setValue(null);
        oraFineAulaFilter.setValue(null);

        auleTable.getItems().setAll(taskManager.getListaAule());
        lblResultAule.setText("");
    }

    /**
     * @brief Gestisce l'evento di ricerca dei docenti.
     * @param event L'evento di azione generato dal click sul bottone di ricerca.
     */
    
    @FXML
    private void onCercaDocenti(ActionEvent event) {
        String query = ricercaDocenteField.getText() == null ? "" : ricercaDocenteField.getText().trim();
        List<Docente> docenti = query.isEmpty()
                ? taskManager.getListaDocenti() : taskManager.cercaDocenti(query);
        docentiTable.getItems().setAll(docenti);
        lblResultDocenti.setText(docenti.size() + " docente/i trovato/i.");
    }
    
    /**
     * @brief Azzera i filtri di ricerca applicati alla sezione docenti.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */

    @FXML
    private void onAzzeraDocenti(ActionEvent event) {
         ricercaDocenteField.clear();
        docentiTable.getItems().setAll(taskManager.getListaDocenti());
        lblResultDocenti.setText("");
    }
    
    /**
     * @brief Gestisce l'apertura del modulo per l'inserimento di un nuovo docente.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */

    @FXML
    private void onAggiungiDocente(ActionEvent event) {
    try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenotazioneaule5/docenteDialog.fxml"));
            DialogPane pane = loader.load();
            DocenteDialogController controller = loader.getController();
            Dialog<ButtonType> dialog = new Dialog<ButtonType>();
            dialog.setTitle("Aggiungi docente");
            dialog.setDialogPane(pane);

            Docente[] docente = new Docente[1];
            pane.lookupButton(ButtonType.OK).addEventFilter(ActionEvent.ACTION, e -> {
                docente[0] = controller.getDocenteInserito();
                if (docente[0] == null) e.consume();
            });

            if (dialog.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                EsitoTm esito = taskManager.aggiungiDocenteTm(docente[0]);
                if (esito == EsitoTm.SUCCESS) {
                    List<Docente> docenti = taskManager.getListaDocenti();
                    docentiTable.getItems().setAll(docenti);
                    docentePickerPrenotazione.getItems().setAll(docenti);
                    lblResultDocenti.setText("Docente aggiunto.");
                } else mostraErrore("Aggiunta docente", esito.getMessaggio());
            }
        } catch (IOException e) {
            mostraErrore("Aggiunta docente", "Impossibile aprire il dialogo.");
        }
    }
    
    /**
     * @brief Gestisce la rimozione del docente selezionato.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */

    @FXML
    private void onRimuoviDocente(ActionEvent event) {
        Docente docente = docentiTable.getSelectionModel().getSelectedItem();
        if (docente == null) {
            mostraErrore("Rimozione docente", "Seleziona un docente.");
            return;
        }
        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION,
                "Rimuovere il docente e le prenotazioni associate?", ButtonType.CANCEL, ButtonType.OK);
        if (conferma.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) return;

        EsitoTm esito = taskManager.hardCancelDocente(docente);
        if (esito == EsitoTm.SUCCESS) {
            List<Docente> docenti = taskManager.getListaDocenti();
            docentiTable.getItems().setAll(docenti);
            docentePickerPrenotazione.getItems().setAll(docenti);
            if (!docenti.contains(docentePickerPrenotazione.getValue())) docentePickerPrenotazione.setValue(null);
            prenotazioniTable.getItems().setAll(taskManager.getListaPrenotazioniAttive());
            lblResultDocenti.setText("Docente rimosso e prenotazioni associate eliminate."); //REQUISITO NICE TO HAVE
        } else mostraErrore("Rimozione docente", esito.getMessaggio());
    }
    
    /**
     * @brief Gestisce la modifica dei dati del docente selezionato.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */

    @FXML
    private void onModificaDocente(ActionEvent event) {
        Docente originale = docentiTable.getSelectionModel().getSelectedItem();
        if (originale == null) {
            mostraErrore("Modifica docente", "Seleziona un docente.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenotazioneaule5/docenteDialog.fxml"));
            DialogPane pane = loader.load();
            DocenteDialogController controller = loader.getController();
            controller.initData(originale);
            Dialog<ButtonType> dialog = new Dialog<ButtonType>();
            dialog.setTitle("Modifica docente");
            dialog.setDialogPane(pane);

            Docente[] nuovoDocente = new Docente[1];
            pane.lookupButton(ButtonType.OK).addEventFilter(ActionEvent.ACTION, e -> {
                nuovoDocente[0] = controller.getDocenteInserito();
                if (nuovoDocente[0] == null) e.consume();
            });

            if (dialog.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                EsitoTm esito = taskManager.modificaDocenteTm(originale, nuovoDocente[0]);
                if (esito == EsitoTm.SUCCESS) {
                    docentiTable.getItems().setAll(taskManager.getListaDocenti());
                    docentePickerPrenotazione.getItems().setAll(taskManager.getListaDocenti());
                    lblResultDocenti.setText("Docente modificato.");
                } else mostraErrore("Modifica docente", esito.getMessaggio());
            }
        } catch (IOException e) {
            mostraErrore("Modifica docente", "Impossibile aprire il dialogo.");
        }
    }
    

    /**
     * @brief Filtra la tabella delle prenotazioni in base ai criteri selezionati.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */
    
    @FXML
    private void onFiltraPrenotazioni(ActionEvent event) {
        List<Prenotazione> prenotazioni = taskManager.filtraPrenotazioniTm(
                aulaPickerPrenotazioni.getValue(), docentePickerPrenotazione.getValue());
        prenotazioniTable.getItems().setAll(prenotazioni);
        lblResultPrenotazione.setText(prenotazioni.size() + " prenotazione/i trovata/e.");
    }

    /**
     * @brief Azzera i filtri applicati alla visualizzazione delle prenotazioni.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */
    
    @FXML
    private void onAzzeraPrenotazioni(ActionEvent event) {
        aulaPickerPrenotazioni.setValue(null);
        docentePickerPrenotazione.setValue(null);
        prenotazioniTable.getItems().setAll(taskManager.getListaPrenotazioniAttive());
        lblResultPrenotazione.setText("");
    }
    
    /**
     * @brief Gestisce l'apertura del modulo per effettuare una nuova prenotazione.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */

    @FXML
    private void onNuovaPrenotazione(ActionEvent event) {
        if (taskManager.getListaAule().isEmpty() || taskManager.getListaDocenti().isEmpty()) {
            mostraErrore("Nuova prenotazione", "Aggiungi prima almeno un'aula e un docente.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenotazioneaule5/prenotazioniDialog.fxml"));
            DialogPane pane = loader.load();
            PrenotazioneDialogController controller = loader.getController();
            controller.initData(taskManager.getListaDocenti(), taskManager.getListaAule());
            Dialog<ButtonType> dialog = new Dialog<ButtonType>();
            dialog.setTitle("Nuova prenotazione");
            dialog.setDialogPane(pane);

            Prenotazione[] prenotazione = new Prenotazione[1];
            pane.lookupButton(ButtonType.OK).addEventFilter(ActionEvent.ACTION, e -> {
                prenotazione[0] = controller.costruisciPrenotazione();
                if (prenotazione[0] == null) e.consume();
            });

            if (dialog.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                EsitoTm esito = taskManager.aggiungiPrenotazioneTm(prenotazione[0]);
                if (esito == EsitoTm.SUCCESS) {
                    prenotazioniTable.getItems().setAll(taskManager.getListaPrenotazioniAttive());
                    lblResultPrenotazione.setText("Prenotazione registrata.");
                } else mostraErrore("Nuova prenotazione", esito.getMessaggio());
            }
        } catch (IOException e) {
            mostraErrore("Nuova prenotazione", "Impossibile aprire il dialogo.");
        }
    
    }
    
    /**
     * @brief Gestisce la rimozione della prenotazione selezionata.
     * @param event L'evento di azione generato dal click sul rispettivo bottone.
     */

    @FXML
    private void onRimuoviPrenotazione(ActionEvent event) {
   Prenotazione prenotazione = prenotazioniTable.getSelectionModel().getSelectedItem();
        if (prenotazione == null) {
            mostraErrore("Rimozione prenotazione", "Seleziona una prenotazione.");
            return;
        }

        boolean eliminaSerie = false;
        if (prenotazione.isRicorrente()) {
            ButtonType btnSerie = new ButtonType("Questa e le successive");
            Alert scelta = new Alert(Alert.AlertType.CONFIRMATION,
                    "Eliminare solo questa occorrenza o anche le successive?",
                    new ButtonType("Solo questa"), btnSerie, ButtonType.CANCEL);
            ButtonType selezione = scelta.showAndWait().orElse(ButtonType.CANCEL);
            if (selezione == ButtonType.CANCEL) return;
            eliminaSerie = selezione == btnSerie;
        } else {
            Alert conferma = new Alert(Alert.AlertType.CONFIRMATION,
                    "Rimuovere la prenotazione selezionata?", ButtonType.CANCEL, ButtonType.OK);
            if (conferma.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) return;
        }

        EsitoTm esito = taskManager.rimuoviPrenotazioneTm(prenotazione, eliminaSerie);
        if (esito == EsitoTm.SUCCESS) {
            prenotazioniTable.getItems().setAll(taskManager.getListaPrenotazioniAttive());
            lblResultPrenotazione.setText("Prenotazione rimossa.");
        } else mostraErrore("Rimozione prenotazione", esito.getMessaggio());
    }

    
    
    /**
    * @brief Mostra una finestra di dialogo modale per segnalare un errore all'operatore.
    * 
    * @pre titolo e messaggio non devono essere null.
    * @post Viene visualizzato un pop-up di errore bloccante finché l'utente non lo chiude.
    * 
    * @param titolo L'intestazione della finestra di errore.
    * @param messaggio Il testo dettagliato che descrive l'errore e i vincoli violati.
    */
       private void mostraErrore(String titolo, String messaggio) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titolo);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);

        alert.getDialogPane().getStylesheets().add(getClass().getResource("/it/unisa/diem/se/prenotazioneaule5/unidesk.css").toExternalForm());
        alert.getDialogPane().getStyleClass().add("unidesk-alert");

        alert.showAndWait();
    }
       
    
    
}