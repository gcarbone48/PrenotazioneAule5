/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenotazioneaule5.gui;

import it.unisa.diem.se.prenotazioneaule5.entities.Docente;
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
public class DocenteDialogController implements Initializable {

    @FXML
    private DialogPane docenteDialogPane;
    @FXML
    private Label lblDocenteDialog;
    @FXML
    private TextField tfNDNomeDocente;
    @FXML
    private TextField tfNDCognomeDocente;
    @FXML
    private TextField tfNDEmailDocente;
    @FXML
    private Label erroreLbl;

    /**
     * @brief Inizializza il controller della classe.
     * @param url L'ubicazione per risolvere i percorsi relativi, o null.
     * @param rb Le risorse utilizzate per localizzare l'oggetto root, o null.
     */
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (erroreLbl != null) {
            erroreLbl.setText("");
        }
    }    
    
    /**
     * @brief Inizializza i campi del form con i dati di un docente esistente (Modalità modifica)
     * 
     * @param docente Il docente selezionato dalla tabella da modificare
     */
    public void initData(Docente docente){
        if (docente != null) {
            tfNDNomeDocente.setText(docente.getNome());
            tfNDCognomeDocente.setText(docente.getCognome());
            tfNDEmailDocente.setText(docente.getEmail());

            if (lblDocenteDialog != null) {
                lblDocenteDialog.setText("Modifica Docente");
            }
        }
    }
            
           
    /**
     * @brief Legge i campi di input e restituisce un nuovo oggetto Docente.
     * @return Un'istanza di Docente popolata con i dati inseriti dall'utente.
     */
    
    public Docente getDocenteInserito() {
        if (!validaCampi()) {
            return null;
        }

        String nome = tfNDNomeDocente.getText().trim();
        String cognome = tfNDCognomeDocente.getText().trim();
        String email = tfNDEmailDocente.getText().trim();

        return new Docente(email, nome, cognome);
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
            erroreLbl.setVisible(false);
        }

        if (tfNDNomeDocente.getText() == null || tfNDNomeDocente.getText().trim().isEmpty()) {
            if (erroreLbl != null) {
                erroreLbl.setText("Il nome del docente non può essere vuoto.");
                erroreLbl.setVisible(true);
            }
            return false;
        }

        if (tfNDCognomeDocente.getText() == null || tfNDCognomeDocente.getText().trim().isEmpty()) {
            if (erroreLbl != null) {
                erroreLbl.setText("Il cognome del docente non può essere vuoto.");
                erroreLbl.setVisible(true);
            }
            return false;
        }

        String email = tfNDEmailDocente.getText();
        if (email == null || email.trim().isEmpty()) {
            if (erroreLbl != null) {
                erroreLbl.setText("L'email istituzionale non può essere vuota.");
                erroreLbl.setVisible(true);
            }
            return false;
        }

        if (!email.trim().matches("^[^\\s@]+@unisa\\.it$")) {
            if (erroreLbl != null) {
                erroreLbl.setText("L'email deve essere un indirizzo istituzionale valido (@unisa.it).");
                erroreLbl.setVisible(true);
            }
            return false;
        }

        return true;
    }
 
    
}
