package ca.ucalgary.seng300;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class LobbyController extends BaseController{
    @FXML
    private Button HomeButton;

    @FXML
    private Button HostButton;

    @FXML
    private TextField IPAddress;

    @FXML
    private Button JoinButton;

    @FXML
    private Button LeaderboardButton;

    @FXML
    private Button LogoutButton;

    @FXML
    private Button ProfileButton;

    @FXML
    private Button SettingsButton;

    @FXML
    void HomeButtonPressed(ActionEvent event) {
        screenManager.switchTo("Homepage");
    }

    @FXML
    void HostButtonPressed(ActionEvent event) {
        screenManager.switchTo("hostView");
    }

    private static final int SERVER_PORT = 12345;

    @FXML
    void JoinButtonPressed(ActionEvent event) {
        String ip = IPAddress.getText().trim();
        if (ip.isEmpty()) return;

        Player currentPlayer = screenManager.getCurrentPlayer();
        if (currentPlayer == null) return;

        JoinButton.setDisable(true);

        new Thread(() -> {
            ClientHandler newHandler = new ClientHandler();
            boolean connected = newHandler.connectServer(ip, SERVER_PORT);

            if (!connected) {
                Platform.runLater(() -> {
                    JoinButton.setDisable(false);
                    screenManager.showErrorAlert("Connection Failed", "Could not connect to server at " + ip);
                });
                return;
            }

            UserAuthenticate auth = new UserAuthenticate(newHandler);
            Player loggedInPlayer = auth.loginAccount(currentPlayer.getUsername(), currentPlayer.getPassword());

            Platform.runLater(() -> {
                JoinButton.setDisable(false);
                if (loggedInPlayer == null) {
                    screenManager.showErrorAlert("Login Failed", "Could not authenticate on server at " + ip);
                    return;
                }
                screenManager.setClientHandler(newHandler);
                screenManager.setCurrentPlayer(loggedInPlayer);
                screenManager.switchTo("MatchmakingRoom");
            });
        }).start();
    }

    @FXML
    void LeaderboardButtonPressed(ActionEvent event) {
        screenManager.switchTo("Leaderboard");
    }

    @FXML
    void LogoutButtonPressed(ActionEvent event) {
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

}
