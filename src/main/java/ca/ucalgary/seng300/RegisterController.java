package ca.ucalgary.seng300;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

public class RegisterController extends BaseController {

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
}
