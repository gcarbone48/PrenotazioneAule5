/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazioneaula5.gui;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Giovanni
 */
public class controllerMain implements Initializable {

    @FXML
    private TabPane tabPane;
    @FXML
    private Tab AuleTab;
    @FXML
    private ChoiceBox<?> filterRicercaAule;
    @FXML
    private TextField ricercaAuletf;
    @FXML
    private Button cercaAuleButton;
    @FXML
    private DatePicker datePickerAule;
    @FXML
    private ChoiceBox<?> oraInizioAulaFilter;
    @FXML
    private ChoiceBox<?> oraFineAulaFilter;
    @FXML
    private TableView<?> docentiTable;
    @FXML
    private TableColumn<?, ?> codiceAuleColumn;
    @FXML
    private TableColumn<?, ?> nomeAuleColumn;
    @FXML
    private TableColumn<?, ?> edificioAuleColumn;
    @FXML
    private TableColumn<?, ?> pianoAuleColumn;
    @FXML
    private TableColumn<?, ?> capienzaAuleColumn;
    @FXML
    private Label docentiPlaceholder;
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
    private TableView<?> docentiTable1;
    @FXML
    private TableColumn<?, ?> cognomeDocenteColumn;
    @FXML
    private TableColumn<?, ?> nomeDocenteColumn;
    @FXML
    private TableColumn<?, ?> emailDocenteColumn;
    @FXML
    private Label docentiPlaceholder1;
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
    private ChoiceBox<?> aulaPickerPrenotazioni;
    @FXML
    private ChoiceBox<?> docentePickerPrenotazione;
    @FXML
    private Button filterPrenotazioniButton;
    @FXML
    private Button azzeraPrenotazioniButton;
    @FXML
    private TableView<?> docentiTable11;
    @FXML
    private TableColumn<?, ?> dataPrenotazioneColumn;
    @FXML
    private TableColumn<?, ?> inizioPrenotazioneColumn;
    @FXML
    private TableColumn<?, ?> finePrenotazioneColumn;
    @FXML
    private TableColumn<?, ?> aulaPrenotazioneColumn;
    @FXML
    private TableColumn<?, ?> docentePrenotazioneColumn;
    @FXML
    private TableColumn<?, ?> tipoPrenotazioneColumn;
    @FXML
    private TableColumn<?, ?> attivitaPrenotazioneColumn;
    @FXML
    private TableColumn<?, ?> ricorrentePrenotazioneColumn;
    @FXML
    private Label docentiPlaceholder11;
    @FXML
    private Button nuovaPrenotazioneButton;
    @FXML
    private Button rimuoviPrenotazioneButton;
    @FXML
    private Label lblResultPrenotazione;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void onCercaAule(ActionEvent event) {
    }

    @FXML
    private void onAggiungiAula(ActionEvent event) {
    }

    @FXML
    private void onRimuoviAula(ActionEvent event) {
    }

    @FXML
    private void onModificaAula(ActionEvent event) {
    }

    @FXML
    private void onCercaDocenti(ActionEvent event) {
    }

    @FXML
    private void onAzzeraDocenti(ActionEvent event) {
    }

    @FXML
    private void onAggiungiDocente(ActionEvent event) {
    }

    @FXML
    private void onRimuoviDocente(ActionEvent event) {
    }

    @FXML
    private void onModificaDocente(ActionEvent event) {
    }

    @FXML
    private void onFiltraPrenotazioni(ActionEvent event) {
    }

    @FXML
    private void onAzzeraPrenotazioni(ActionEvent event) {
    }

    @FXML
    private void onNuovaPrenotazione(ActionEvent event) {
    }

    @FXML
    private void onRimuoviPrenotazione(ActionEvent event) {
    }
    
}
