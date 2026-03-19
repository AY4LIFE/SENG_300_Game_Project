package ca.ucalgary.seng300;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class loginController extends BaseController {

    @FXML
    private Button createAccountButton;

    // When the Create Account button is pressed an action will occur right now it's set to close the app
    public void createAccountButtonOnAction(ActionEvent event){
        Stage stage = (Stage) createAccountButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    private Button loginButton;
    // When the Login button is pressed an action will occur right not it's set to close the app
    public void loginButtonOnAction(ActionEvent event){
        Stage stage = (Stage) loginButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    private PasswordField loginPasswordField;

    @FXML
    private TextField loginUserTextField;

    @FXML
    private Label InvalidMessage;

}