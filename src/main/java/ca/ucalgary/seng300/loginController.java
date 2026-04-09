package ca.ucalgary.seng300;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.event.*;

public class loginController extends BaseController {

    private static final String SERVER_IP = "155.248.221.156";

    @FXML
    private Button createAccountButton;

    public void createAccountButtonOnAction(ActionEvent event){
        screenManager.switchTo("register");
    }

    @FXML
    private Button loginButton;
    @FXML
    private Button hostButton;

    @FXML
    void hostButtonPressed(ActionEvent event) {
        InvalidMessage.setVisible(false);
        hostButton.setDisable(true);
        new Thread(() -> {
            try {
                EmbeddedServer.ensureStarted();
                ClientHandler h = new ClientHandler();
                if (!h.connectServer("127.0.0.1", Protocol.SERVER_PORT)) {
                    Platform.runLater(() -> {
                        hostButton.setDisable(false);
                        InvalidMessage.setText("Could not connect to local game server.");
                        InvalidMessage.setVisible(true);
                    });
                    return;
                }
                Platform.runLater(() -> {
                    hostButton.setDisable(false);
                    screenManager.setClientHandler(h);
                    screenManager.switchTo("hostView");
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    hostButton.setDisable(false);
                    InvalidMessage.setText(e.getMessage() != null ? e.getMessage() : "Could not start LAN server.");
                    InvalidMessage.setVisible(true);
                });
            }
        }).start();
    }

    public void loginButtonOnAction(ActionEvent event) {
        String username = loginUserTextField.getText().trim();
        String password = loginPasswordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            InvalidMessage.setText("Please enter a username and password.");
            InvalidMessage.setVisible(true);
            return;
        }

        InvalidMessage.setVisible(false);
        loginButton.setDisable(true);

        new Thread(() -> {
            ClientHandler clientHandler = new ClientHandler();
            boolean connected = clientHandler.connectServer(SERVER_IP, Protocol.SERVER_PORT);

            if (!connected) {
                Platform.runLater(() -> {
                    InvalidMessage.setText("Could not connect to server.");
                    InvalidMessage.setVisible(true);
                    loginButton.setDisable(false);
                });
                return;
            }

            UserAuthenticate auth = new UserAuthenticate(clientHandler);
            Player loggedInPlayer = auth.loginAccount(username, password);

            Platform.runLater(() -> {
                loginButton.setDisable(false);
                if (loggedInPlayer != null) {
                    screenManager.setClientHandler(clientHandler);
                    screenManager.setCurrentPlayer(loggedInPlayer);
                    screenManager.switchTo("Homepage");
                } else {
                    InvalidMessage.setText("Invalid username or password.");
                    InvalidMessage.setVisible(true);
                    clientHandler.disconnect();
                }
            });
        }).start();
    }

    @FXML
    private PasswordField loginPasswordField;

    @FXML
    private TextField loginUserTextField;

    @FXML
    private Label InvalidMessage;

    @Override
    public void initialize() {
        InvalidMessage.setVisible(false);
    }

}