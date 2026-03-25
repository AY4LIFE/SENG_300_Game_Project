package ca.ucalgary.seng300;


import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.event.*;

public class settingsController extends BaseController {

    @FXML
    private Button smenuChangeUsernameButton;
    public void smenuChangeUsernameButtonPressed(ActionEvent event){screenManager.switchTo("changeUsername");}

    @FXML
    private Button smenuChangeEmailButton;
    public void smenuChangeEmailButtonPressed(ActionEvent event){screenManager.switchTo("changeEmail");}

    @FXML
    private Button smenuChangePasswordButton;
    public void smenuChangePasswordButtonPressed(ActionEvent event){screenManager.switchTo("changePassword");}

    @FXML
    private Button smenuLogoutButton;
    public void smenuLogoutButtonPressed(ActionEvent event){screenManager.switchTo("mainLogin");
    }

    @FXML
    private Button smenuBackButton;
    public void smenuBackButtonPressed(ActionEvent event){screenManager.switchTo("Homepage");}

}
