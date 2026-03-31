package ca.ucalgary.seng300;


import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;

public class settingsController extends BaseController {
    //smenu is just to know these are coming from the settings menu
    @FXML
    private Button smenuChangeUsernameButton;

    @FXML
    private Button smenuChangeEmailButton;

    @FXML
    private Button smenuChangePasswordButton;

    @FXML
    private Button logoutButton;

    @FXML
    private Button smenubackButton;

    @FXML
    private Button backButton;

    @FXML
    private Button saveButton;

    @FXML
    private TextField newUsernameTextField;

    @FXML
    private TextField confirmUsernameTextField;

    @FXML
    private TextField confirmEmailTextField;

    @FXML
    private TextField newEmailTextField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private PasswordField newPasswordField;




    public void smenuChangeUsernameButtonPressed(ActionEvent event){screenManager.switchTo("changeUsername");}

    public void smenuChangeEmailButtonPressed(ActionEvent event){screenManager.switchTo("changeEmail");}

    public void smenuChangePasswordButtonPressed(ActionEvent event){screenManager.switchTo("changePassword");}

    public void logoutButtonPressed(ActionEvent event){screenManager.switchTo("mainLogin");}

    //for the settings menu back button
    public void smenuBackButtonPressed(ActionEvent event){screenManager.switchTo("Homepage");}

    //backButton is for all "change ___" screens
    public void backButtonPressed(ActionEvent event){screenManager.switchTo("settings");}

    public void saveButtonPressed(ActionEvent actionEvent) {
    }
}
