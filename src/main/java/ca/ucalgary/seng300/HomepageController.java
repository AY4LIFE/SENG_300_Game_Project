package ca.ucalgary.seng300;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class HomepageController extends BaseController {


    @FXML
    private Button CheckersButton;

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
    private Button ViewStatsButton;

    @FXML
    void CheckersButtonPressed(ActionEvent event) { //switch to checkers lobby

    }
    @FXML
    void Connect4ButtonPressed(ActionEvent event) { //Run the Connect 4 game after the button is pressed
        screenManager.switchTo("Connect4Lobby");
    } //change this to switch to the lobby before connect 4

    @FXML
    void HowtoPlayButtonPressed(ActionEvent event) { //display a popup for the rules of each game when pressed

    }

    @FXML
    void LeaderboardButtonPressed(ActionEvent event) { //switch to the leaderboard screen after being pressed
        screenManager.switchTo("Leaderboard");
    }

    @FXML
    void LogoutButtonPressed(ActionEvent event) { //quit the program after being pressed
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
        screenManager.switchTo("PersonalStats");
    }

}
