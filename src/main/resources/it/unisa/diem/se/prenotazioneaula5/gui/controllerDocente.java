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
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Giovanni
 */
public class controllerDocente implements Initializable {

    @FXML
    private Label lblDocenteDialog;
    @FXML
    private Button btnSalvaDocente;
    @FXML
    private Button btnAnnullaNDocente;
    @FXML
    private TextField tfNNDocente;
    @FXML
    private TextField tfNCDocente;
    @FXML
    private TextField tfNEDocente;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void salvaNDocente(ActionEvent event) {
    }

    @FXML
    private void annullaNDocente(ActionEvent event) {
    }
    
}
