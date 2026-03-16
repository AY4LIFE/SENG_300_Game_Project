package ca.ucalgary.seng300;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class ScreenManager {

    // The main application window
    private Stage primaryStage;

    // The network connection to the server — shared across all screens
    // Placeholder: private ClientHandler clientHandler;

    // The logged in player — shared across all screens
    // Placeholder: private Player currentPlayer;

    public ScreenManager(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }
}
