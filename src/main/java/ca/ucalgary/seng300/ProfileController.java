package ca.ucalgary.seng300;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ProfileController extends BaseController{
    @FXML
    private Label FirstnameText;

    @FXML
    private Button HomeButton;

    @FXML
    private Label LastnameText;

    @FXML
    private Button LeaderboardButton;

    @FXML
    private Button LogoutButton;

    @FXML
    private Button SettingsButton;

    @FXML
    private Label UsernameText;

    @FXML
    void HomeButtonPressed(ActionEvent event) { //switch to the homepage
        screenManager.switchTo("Homepage");
    }

    @FXML
    void LeaderboardButtonPressed(ActionEvent event) { //switch to the leaderboard
        screenManager.switchTo("Leaderboard");
    }

    @FXML
    void LogoutButtonPressed(ActionEvent event) { //switch to the login page
        screenManager.switchTo("mainLogin");
    }

    @FXML
    void SettingsButtonPressed(ActionEvent event) { //switch to the settings page
        screenManager.switchTo("settings");
    }

}
