package ca.ucalgary.seng300;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.*;

public class loginController extends BaseController {

    @FXML
    private Button createAccountButton;

    // When the Create Account button is pressed an action will occur right now it's set to close the app
    public void createAccountButtonOnAction(ActionEvent event){
        screenManager.switchTo("register");
    }

    @FXML
    private Button loginButton;
    // When the Login button is pressed an action will occur right not it's set to close the app

    public void loginButtonOnAction(ActionEvent event){
        screenManager.switchTo("Homepage");
    }

    @FXML
    private PasswordField loginPasswordField;

    @FXML
    private TextField loginUserTextField;

    @FXML
    private Label InvalidMessage;

    public void hostButtonPressed(ActionEvent actionEvent) {
        screenManager.switchTo("hostView");
    }
}