package ca.ucalgary.seng300;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class HomepageController extends BaseController {

    @Override
    public void onNavigatedTo(Object data) {
        ClientHandler ch = screenManager != null ? screenManager.getClientHandler() : null;
        Player p = screenManager != null ? screenManager.getCurrentPlayer() : null;
        if (ch != null && p != null) {
            new Thread(() -> ch.syncPlayerStats(p)).start();
        }
    }

    @FXML
    private Button CheckersButton;

    @FXML
    private Button Connect4Button;

    @FXML
    private Button HowtoPlayButton;

    @FXML
    private Button LeaderboardButton;

    @FXML
    private Button PlayButton;

    @FXML
    private Button LogoutButton;

    @FXML
    private Button ProfileButton;

    @FXML
    private Button SettingsButton;

    @FXML
    private Button ViewStatsButton;

    @FXML
    void CheckersButtonPressed(ActionEvent event) {
        screenManager.switchTo("Checkers");
    }

    @FXML
    void Connect4ButtonPressed(ActionEvent event) {
        screenManager.switchTo("Connect4");
    }

    @FXML
    void HowtoPlayButtonPressed(ActionEvent event) {
        screenManager.showInfoAlert("How to Play",
                "Connect Four: Click the arrow buttons to drop your token into a column. Get 4 in a row to win!\n\n" +
                "Checkers: Click a piece to select it, then click the destination square. Capture opponent pieces by jumping over them.");
    }

    @FXML
    void LeaderboardButtonPressed(ActionEvent event) {
        screenManager.switchTo("Leaderboard");
    }

    @FXML
    void LogoutButtonPressed(ActionEvent event) {
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler != null) {
            clientHandler.disconnect();
        }
        screenManager.setClientHandler(null);
        screenManager.setCurrentPlayer(null);
        screenManager.switchTo("mainLogin");
    }

    @FXML
    void ProfileButtonPressed(ActionEvent event) {
        screenManager.switchTo("Profile");
    }

    @FXML
    void SettingsButtonPressed(ActionEvent event) {
        screenManager.switchTo("settings");
    }

    @FXML
    void ViewStatsButtonPressed(ActionEvent event) {
        screenManager.switchTo("Profile");
    }

    @FXML
    void PlayButtonPressed(ActionEvent event) {screenManager.switchTo("Lobby");}
}
