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
     * @param docente L'aula selezionata dalla tabella da modificare
     */
    public void initData(Aula aula){
        return;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    /**
     * @brief Legge i campi di testo e restituisce un nuovo oggetto Aula.
     * 
     * @return Un'istanza di Aula creata con i dati inseriti nei campi.
     */
    public Aula getAulaInserita() {
        return null;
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
        return false;
    }
}
