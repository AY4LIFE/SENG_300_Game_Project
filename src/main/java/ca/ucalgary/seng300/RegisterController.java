package ca.ucalgary.seng300;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class RegisterController extends BaseController {

    private static final String SERVER_IP = "155.248.221.156";
    private static final int SERVER_PORT = 12345;

    @FXML
    private Button closeButton;

    @FXML
    private PasswordField confirmPasswordTextField;

    @FXML
    private AnchorPane firstnameTextField;

    @FXML
    private TextField lastnameTextField;

    @FXML
    private ImageView logoImageView;

    @FXML
    private PasswordField passwordTextField;

    @FXML
    private Button registerButton;

    @FXML
    private TextField usernameTextField;

    @FXML
    void registerButtonOnAction(ActionEvent event) {
        String username = usernameTextField.getText().trim();
        String password = passwordTextField.getText().trim();
        String confirm = confirmPasswordTextField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            screenManager.showErrorAlert("Registration Failed", "Username and password cannot be empty.");
            return;
        }
        if (!password.equals(confirm)) {
            screenManager.showErrorAlert("Registration Failed", "Passwords do not match.");
            return;
        }

        registerButton.setDisable(true);

        new Thread(() -> {
            ClientHandler clientHandler = new ClientHandler();
            boolean connected = clientHandler.connectServer(SERVER_IP, SERVER_PORT);

            if (!connected) {
                Platform.runLater(() -> {
                    registerButton.setDisable(false);
                    screenManager.showErrorAlert("Connection Error", "Could not connect to server.");
                });
                return;
            }

            UserAuthenticate auth = new UserAuthenticate(clientHandler);
            boolean success = auth.createAccount(username, password);
            clientHandler.disconnect();

            Platform.runLater(() -> {
                registerButton.setDisable(false);
                if (success) {
                    screenManager.showInfoAlert("Account Created", "Account created! You can now log in.");
                    screenManager.switchTo("mainLogin");
                } else {
                    screenManager.showErrorAlert("Registration Failed", "Username already taken. Try a different one.");
                }
            });
        }).start();
    }

    @FXML
    void closeButtonOnAction(ActionEvent event) {
        screenManager.switchTo("mainLogin");
    }
}
