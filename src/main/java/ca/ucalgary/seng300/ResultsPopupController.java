package ca.ucalgary.seng300;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ResultsPopupController extends BaseController{

    @FXML
    private Button BackToHomeButton;

    @FXML
    private Button BackToLobbyButton;

    @FXML
    private Label LoserText;

    @FXML
    private Label WinnerText;

    @FXML
    void BackToHomeButtonPressed(ActionEvent event) {
        screenManager.switchTo("Homepage");
    }

    @FXML
    void BackToLobbyButtonPressed(ActionEvent event) {
        screenManager.switchTo("MatchmakingRoom");
    }

    //TODO: get the usernames of the winnner and loser of the game
    private void changeText(String winner, String loser) {
        WinnerText.setText("Congratulations " + winner + ", You Won!"); //get the name of the winner and change the Winner text
        LoserText.setText(loser + " Has Lost The Game..."); //get the name of the loser and change the loser text
    }

}
