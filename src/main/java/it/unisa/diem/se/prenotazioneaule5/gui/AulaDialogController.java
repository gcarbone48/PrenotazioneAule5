/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazioneaule5.gui;

import it.unisa.diem.se.prenotazioneaule5.entities.Aula;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * @class AulaDialogController
 * @brief Controller per il DialogPane di inserimento e modifica aula.
 * 
 * Gestisce l'interfaccia e la raccolta dei dati identificativi e strutturali
 * di un'aula universitaria (codice, nome, edificio, piano e capienza).
 * 
 */
public class AulaDialogController implements Initializable {

    @FXML
    private DialogPane aulaDialogPane;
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
    private Label erroreLbl;

    /**
     * @brief Inizializza il controller della classe.
     * @param url L'ubicazione per risolvere i percorsi relativi, o null.
     * @param rb Le risorse utilizzate per localizzare l'oggetto root, o null.
     */
    
    /**
     * @brief Inizializza i campi del form con i dati di un'aula esistente (Modalità modifica)
     * 
     * @param aula L'aula selezionata dalla tabella da modificare
     */
    public void initData(Aula aula){
        if (aula != null) {
            tfNAcodice.setText(aula.getId());
            tfNAnome.setText(aula.getNome());
            tfNAedificio.setText(aula.getEdificio());
            tfNApiano.setText(aula.getPiano());
            tfNAcapienza.setText(String.valueOf(aula.getCapienza()));
            
            if (titoloLabel != null) {
                titoloLabel.setText("Modifica Aula");
            }
        }
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Pulisce l'etichetta degli errori all'avvio
        if (erroreLbl != null) {
            erroreLbl.setText("");
        }
    }    
    
    /**
     * @brief Legge i campi di testo e restituisce un nuovo oggetto Aula.
     * 
     * @return Un'istanza di Aula creata con i dati inseriti nei campi.
     */
    public Aula getAulaInserita() {
        String id = tfNAcodice.getText() != null ? tfNAcodice.getText().trim() : "";
        String nome = tfNAnome.getText() != null ? tfNAnome.getText().trim() : "";
        String edificio = tfNAedificio.getText() != null ? tfNAedificio.getText().trim() : "";
        String piano = tfNApiano.getText() != null ? tfNApiano.getText().trim() : "";
        
        int capienza = 0;
        try {
            if (tfNAcapienza.getText() != null && !tfNAcapienza.getText().isEmpty()) {
                capienza = Integer.parseInt(tfNAcapienza.getText().trim());
            }
        } catch (NumberFormatException e) {
            capienza = 0;
        }
        
        return new Aula(id, nome, edificio, piano, capienza);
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
        if (erroreLbl != null) {
            erroreLbl.setText("");
        }
        
        if (tfNAcodice.getText() == null || tfNAcodice.getText().isEmpty()) {
            if (erroreLbl != null) {
                erroreLbl.setText("Il codice dell'aula non può essere vuoto.");
            }
            return false;
        }
        
        if (tfNAnome.getText() == null || tfNAnome.getText().isEmpty()) {
            if (erroreLbl != null) {
                erroreLbl.setText("Il nome dell'aula non può essere vuoto.");
            }
            return false;
        }
        
        if (tfNAedificio.getText() == null || tfNAedificio.getText().isEmpty()) {
            if (erroreLbl != null) {
                erroreLbl.setText("L'edificio non può essere vuoto.");
            }
            return false;
        }
        
        if (tfNApiano.getText() == null || tfNApiano.getText().isEmpty()) {
            if (erroreLbl != null) {
                erroreLbl.setText("Il piano non può essere vuoto.");
            }
            return false;
        }
        
        String capienzaStr = tfNAcapienza.getText();
        if (capienzaStr == null || capienzaStr.isEmpty()) {
            if (erroreLbl != null) {
                erroreLbl.setText("La capienza non può essere vuota.");
            }
            return false;
        }
        
        try {
            int capienza = Integer.parseInt(capienzaStr.trim());
            if (capienza <= 0) {
                if (erroreLbl != null) {
                    erroreLbl.setText("La capienza deve essere maggiore di zero.");
                }
                return false;
            }
        } catch (NumberFormatException e) {
            if (erroreLbl != null) {
                erroreLbl.setText("La capienza deve essere un numero intero valido.");
            }
            return false;
        }
        
        return true;
    }
}
