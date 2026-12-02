/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazioneaule5.gui;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author marco
 */
public class AulaDialogController implements Initializable {

    @FXML
    private DialogPane dialogPane;
    @FXML
    private Label titoloLabel;
    @FXML
    private TextField tfNAcodice;
    @FXML
    private TextField tfNAnome;
    @FXML
    private TextField tfNAedificio;
    @FXML
    private TextField tfNApiano;
    @FXML
    private TextField tfNAcapienza;
    @FXML
    private Label erroreLabel;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
