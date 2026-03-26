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
    private Button TicTacToeButton;

    @FXML
    private Button ViewStatsButton;

    @FXML
    void Connect4ButtonPressed(ActionEvent event) {

    }

    @FXML
    void HowtoPlayButtonPressed(ActionEvent event) {

    }

    @FXML
    void LeaderboardButtonPressed(ActionEvent event) {

    }

    @FXML
    void LogoutButtonPressed(ActionEvent event) {

    }

    @FXML
    void ProfileButtonPressed(ActionEvent event) {

    }

    @FXML
    void SettingsButtonPressed(ActionEvent event) {
    screenManager.switchTo("settings");
    }

    @FXML
    void TicTacToeButtonPressed(ActionEvent event) {

    }

    @FXML
    void ViewStatsButtonPressed(ActionEvent event) {

    }

}
