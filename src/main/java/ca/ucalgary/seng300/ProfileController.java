package ca.ucalgary.seng300;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ProfileController extends BaseController {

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
    private Button SaveButton;

    @FXML
    private Button SettingsButton;

    @FXML
    private Label UsernameText;

    @Override
    public void onNavigatedTo(Object data) {
        if (player != null) {
            UsernameText.setText(player.getUsername());
        }
        // Player model has no firstname/lastname fields — clear the FXML placeholders
        FirstnameText.setText("-");
        LastnameText.setText("-");
    }

    @FXML
    void HomeButtonPressed(ActionEvent event) {
        screenManager.switchTo("Homepage");
    }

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
    void LeaderboardButtonPressed(ActionEvent event) {
        screenManager.showInfoAlert("Coming Soon", "Leaderboard is not yet available.");
    }

    @FXML
    void SettingsButtonPressed(ActionEvent event) {
        screenManager.showInfoAlert("Coming Soon", "Settings is not yet available.");
    }

    @FXML
    void SaveButtonPressed(ActionEvent event) {
        // TODO: add editable TextFields to Profile.fxml and wire save logic here
        screenManager.showInfoAlert("Coming Soon", "Profile editing is not yet available.");
    }
}
