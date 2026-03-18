package ca.ucalgary.seng300;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class GameApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create ScreenManager and give it the main window to work with
        ScreenManager screenManager = new ScreenManager(primaryStage);

        // Set the window title and default size
        primaryStage.setTitle("Multiplayer Game");
        primaryStage.setWidth(800);
        primaryStage.setHeight(600);

        // Load the Login as the first screen the player sees
        screenManager.switchTo("LoginScreen");
    }
    public static void main(String[] args) {
        launch(args);
    }
}
