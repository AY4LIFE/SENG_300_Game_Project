package ca.ucalgary.seng300;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class HomepageController extends BaseController {

    @FXML
    private Button Connect4Button;

    @FXML
    private Button HowtoPlayButton;

    @FXML
    private Button LeaderboardButton;

    @FXML
    private Button LogoutButton;

    @FXML
    private Button ProfileButton;

    @FXML
    private Button SettingsButton;

    @FXML
    private Button TicTacToeButton; // displays "Play Checkers" in the FXML

    @FXML
    private Button ViewStatsButton;

    @FXML
    void LogoutButtonPressed(ActionEvent event) {
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler != null) {
            clientHandler.sendMessage(Protocol.DISCONNECT);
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
    void ViewStatsButtonPressed(ActionEvent event) {
        screenManager.switchTo("Profile");
    }

    @FXML
    void Connect4ButtonPressed(ActionEvent event) {
        screenManager.showInfoAlert("Coming Soon", "Connect Four is not yet available.");
    }

    @FXML
    void TicTacToeButtonPressed(ActionEvent event) {
        screenManager.showInfoAlert("Coming Soon", "Checkers is not yet available.");
    }

    @FXML
    void LeaderboardButtonPressed(ActionEvent event) {
        screenManager.showInfoAlert("Coming Soon", "Leaderboard is not yet available.");
    }

    @FXML
    void HowtoPlayButtonPressed(ActionEvent event) {
        screenManager.showInfoAlert("Coming Soon", "How to Play is not yet available.");
    }

    @FXML
    void SettingsButtonPressed(ActionEvent event) {
        screenManager.showInfoAlert("Coming Soon", "Settings is not yet available.");
    }
}
