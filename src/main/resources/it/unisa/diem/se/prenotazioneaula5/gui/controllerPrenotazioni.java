/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazioneaula5.gui;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Giovanni
 */
public class controllerPrenotazioni implements Initializable {

    @FXML
    private Label lblPrenotazioneDialog;
    @FXML
    private TextField tfNPnomeAttivita;
    @FXML
    private ComboBox<?> cbNPtipoAttivita;
    @FXML
    private ComboBox<?> cbNPdocente;
    @FXML
    private ComboBox<?> cbNPaula;
    @FXML
    private CheckBox chbNPricorrente;
    @FXML
    private DatePicker dpNPdataInizio;
    @FXML
    private DatePicker dpNPdataFine;
    @FXML
    private ComboBox<?> cbNPoraInizio;
    @FXML
    private ComboBox<?> cbNPoraFine;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
