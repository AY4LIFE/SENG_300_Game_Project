package ca.ucalgary.seng300;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class GameApp extends Application {

    @Override
    public void start(Stage primaryStage) {
//        // Start the server on a background thread so it doesn't block the UI
//        Thread serverThread = new Thread(() -> new CentralServer().startServer());
//        serverThread.setDaemon(true); // shut down automatically when the app closes
//        serverThread.start();

        // Create ScreenManager and give it the main window to work with
        ScreenManager screenManager = new ScreenManager(primaryStage);

        // Set the window title and default size (when not maximized, ScrollPane allows seeing full layout)
        primaryStage.setTitle("Multiplayer Game");
        primaryStage.setMinWidth(560);
        primaryStage.setMinHeight(420);
        primaryStage.setWidth(960);
        primaryStage.setHeight(720);
        primaryStage.setMaximized(true);

        // Load the Login as the first screen the player sees
        screenManager.switchTo("mainLogin");
    }
    public static void main(String[] args) {
        launch(args);
    }
}
