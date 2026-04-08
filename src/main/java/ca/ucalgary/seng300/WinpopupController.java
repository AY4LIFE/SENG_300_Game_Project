package ca.ucalgary.seng300;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class WinpopupController extends BaseController {

    @FXML
    private Button BackToHomeButton;

    @FXML
    private Button BackToLobbyButton;

    @FXML
    private Label StatusText; //change this test to display the username of the player the winner beat

    @FXML
    void BackToHomeButtonPressed(ActionEvent event) { //disconnect player from the current lobby and switch ot the homepage
        screenManager.switchTo("Homepage");
    }

    @FXML
    void BackToLobbyButtonPressed(ActionEvent event) { //bring user back to host/ join a lobby screen, disconnect them from the current lobby
        screenManager.switchTo("MatchmakingRoom");
    }

    //TODO: get the name of the opponent from the game
    private void changeText(String username) {
        StatusText.setText("Congratulations You Beat " + username + "!"); //change this username label to the name of the winner
    }

}
