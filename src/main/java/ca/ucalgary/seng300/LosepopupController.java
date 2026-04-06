package ca.ucalgary.seng300;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class LosepopupController extends BaseController {
    @FXML
    private Button BackToHomeButton;

    @FXML
    private Button BackToLobbyButton;

    @FXML
    private Label StatusText;

    @FXML
    void BackToHomeButtonPressed(ActionEvent event) {
        screenManager.switchTo("Homepage");
    }

    @FXML
    void BackToLobbyButtonPressed(ActionEvent event) {
        screenManager.switchTo("MatchmakingRoom");
    }

    private void changeText(String username) {
        StatusText.setText(username + " Beat You...");
    }

}
