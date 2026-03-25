package ca.ucalgary.seng300;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class LeaderboardController extends BaseController{

    @FXML
    private Button HomeButton;

    @FXML
    private Button LogoutButton;

    @FXML
    private TableColumn<?, ?> LossesColumn;

    @FXML
    private TableColumn<?, ?> MatchesPlayedColumn;

    @FXML
    private TableColumn<?, ?> PositionColumn;

    @FXML
    private Button ProfileButton;

    @FXML
    private Button RefreshButton;

    @FXML
    private Button SettingsButton;

    @FXML
    private TableView<?> TableView;

    @FXML
    private TableColumn<?, ?> UsernameColumn;

    @FXML
    private TableColumn<?, ?> WinRateColumn;

    @FXML
    private TableColumn<?, ?> WinsColumn;

    @FXML
    void HomeButtonPressed(ActionEvent event) { //switch to the homepage screen after pressing the Home button from the Leaderboard
        screenManager.switchTo("Homepage");
    }

    @FXML
    void LogoutButtonPressed(ActionEvent event) { //quit the program after pressing the logout button from the leaderboard screen

    }

    @FXML
    void ProfileButtonPressed(ActionEvent event) { //switch to the profile page after pressing the Profile button from the Leaderboard screen
        screenManager.switchTo("Profile");
    }

    @FXML
    void SettingsButtonPressed(ActionEvent event) { //switch to the settings page after pressing the Settings button from the leaderboard screen

    }

}
