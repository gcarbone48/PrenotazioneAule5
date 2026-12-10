package it.unisa.diem.se.prenotazioneaule5.main;



import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;

/** Avvia l'interfaccia grafica di UniDesk. */
public class Main extends Application {

    @Override
public void start(Stage stage) throws IOException {
    Parent root = FXMLLoader.load(
            getClass().getResource("/it/unisa/diem/se/prenotazioneaule5/mainView.fxml"));

    Scene scene = new Scene(root);

    Image icona = new Image(
            getClass().getResourceAsStream(
                    "/it/unisa/diem/se/prenotazioneaule5/logo-unisa.png"));
    stage.getIcons().add(icona);

    stage.setTitle("UniDesk - Prenotazione Aule");
    stage.setMinWidth(900);
    stage.setMinHeight(560);
    stage.setScene(scene);
    stage.show();
}

    public static void main(String[] args) {
        launch(args);
    }
}

