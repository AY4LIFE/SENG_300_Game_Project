package ca.ucalgary.seng300;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class LobbyController extends BaseController {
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
        HostButton.setDisable(true);
        new Thread(() -> {
            try {
                EmbeddedServer.ensureStarted();
                ClientHandler h = new ClientHandler();
                if (!h.connectServer("127.0.0.1", Protocol.SERVER_PORT)) {
                    Platform.runLater(() -> {
                        HostButton.setDisable(false);
                        screenManager.showErrorAlert("Host failed", "Could not connect to the local game server.");
                    });
                    return;
                }

                Player cp = screenManager.getCurrentPlayer();
                Player loggedIn = null;
                if (cp != null) {
                    UserAuthenticate auth = new UserAuthenticate(h);
                    loggedIn = auth.loginAccount(cp.getUsername(), cp.getPassword());
                    if (loggedIn == null) {
                        h.disconnect();
                        Platform.runLater(() -> {
                            HostButton.setDisable(false);
                            screenManager.showErrorAlert("Host failed",
                                    "Could not log in on the local server. Use an account that exists on this machine's game database.");
                        });
                        return;
                    }
                }

                final Player loggedForUi = loggedIn;
                final ClientHandler handler = h;
                Platform.runLater(() -> {
                    HostButton.setDisable(false);
                    ClientHandler previous = screenManager.getClientHandler();
                    if (previous != null) {
                        previous.disconnect();
                    }
                    screenManager.setClientHandler(handler);
                    if (loggedForUi != null) {
                        screenManager.setCurrentPlayer(loggedForUi);
                    }
                    screenManager.switchTo("hostView");
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    HostButton.setDisable(false);
                    screenManager.showErrorAlert("Host failed",
                            e.getMessage() != null ? e.getMessage() : "Could not start LAN server.");
                });
            }
        }).start();
    }

    @FXML
    void JoinButtonPressed(ActionEvent event) {
        String ip = IPAddress.getText().trim();
        if (ip.isEmpty()) return;

        Player currentPlayer = screenManager.getCurrentPlayer();
        if (currentPlayer == null) return;

        JoinButton.setDisable(true);

        new Thread(() -> {
            ClientHandler newHandler = new ClientHandler();
            boolean connected = newHandler.connectServer(ip, Protocol.SERVER_PORT);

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
