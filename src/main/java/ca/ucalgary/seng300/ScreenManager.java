package ca.ucalgary.seng300;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ScrollPane;
import javafx.stage.Stage;

import java.io.IOException;

// Handles all screen navigation in the app
// Every time a screen needs to change, this class loads the new .fxml and shows it
public class ScreenManager {

    // The window the app runs in
    private Stage primaryStage;


    // Takes the main window so ScreenManager can swap screens on it
    public ScreenManager(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    // Switch to a screen without sending any extra data
    public void switchTo(String fxmlName) {
        switchTo(fxmlName, null);
    }

    // Switch to a screen and pass data to it —> e.g. pass a Lobby object to the lobby room screen
    public void switchTo(String fxmlName, Object data) {
        try {
            // Find and load the .fxml file from the resources folder
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/" + fxmlName + ".fxml"));
            Parent root = loader.load();

            // Get the controller linked to this .fxml via fx:controller
            BaseController controller = loader.getController();

            // Give the controller what it needs to function
            controller.setScreenManager(this);
            controller.setPlayer(currentPlayer);

            // Notify the controller it is now active so it can load fresh data
            controller.onNavigatedTo(data);

            ScrollPane scrollPane = new ScrollPane(root);
            scrollPane.setFitToWidth(false);
            scrollPane.setFitToHeight(false);
            scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            scrollPane.setPannable(true);
            scrollPane.setStyle("-fx-background: #303030; -fx-background-color: #303030;");
            scrollPane.setFocusTraversable(false);

            Scene scene = new Scene(scrollPane);
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (IOException e) {
            // Something went wrong loading the .fxml —> check the file name and location
            System.out.println("Failed to load screen: " + fxmlName);
            e.printStackTrace();
        }
    }
    // Shows a popup with an error message —> e.g. wrong password, lobby full
    public void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Shows a popup with a general info message —> e.g. game over, match found
    public void showInfoAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Returns the window —> used if a controller needs direct access to the stage
    public Stage getPrimaryStage() {
        return primaryStage; }

    // Used to send and receive messages from the server
    private ClientHandler clientHandler;

    // Stores the current logged in player's info
    private Player currentPlayer;

    public ClientHandler getClientHandler() { return clientHandler; }
    public void setClientHandler(ClientHandler clientHandler) { this.clientHandler = clientHandler; }
    public Player getCurrentPlayer() { return currentPlayer; }
    public void setCurrentPlayer(Player currentPlayer) { this.currentPlayer = currentPlayer; }
}

