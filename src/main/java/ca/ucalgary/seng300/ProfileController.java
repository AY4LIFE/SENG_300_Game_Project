package ca.ucalgary.seng300;
import javafx.application.Platform;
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
    private Label MatchesPlayedText;

    @FXML
    private Label WinRateText;

    @FXML
    private Button LeaderboardButton;

    @FXML
    private Button LogoutButton;

    @FXML
    private Button SettingsButton;

    @FXML
    private Label UsernameText;

    @Override
    public void onNavigatedTo(Object data) {
        if (player == null) {
            return;
        }
        refreshProfileLabels();
        ClientHandler ch = screenManager != null ? screenManager.getClientHandler() : null;
        if (ch != null) {
            new Thread(() -> {
                boolean ok = ch.syncPlayerStats(player);
                Platform.runLater(() -> {
                    if (ok) {
                        refreshProfileLabels();
                    }
                });
            }).start();
        }
    }

    private void refreshProfileLabels() {
        UsernameText.setText(player.getUsername());
        FirstnameText.setText(String.valueOf(player.getWins()));
        LastnameText.setText(String.valueOf(player.getLosses()));
        MatchesPlayedText.setText(String.valueOf(player.getMatchesPlayed()));
        WinRateText.setText(player.getWinRateFormatted());
    }

    @FXML
    void HomeButtonPressed(ActionEvent event) { //switch to the homepage
        screenManager.switchTo("Homepage");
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
    void SettingsButtonPressed(ActionEvent event) { //switch to the settings page
        screenManager.switchTo("settings");
    }

}
