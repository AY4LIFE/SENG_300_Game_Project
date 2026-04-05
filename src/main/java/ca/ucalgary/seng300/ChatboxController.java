package ca.ucalgary.seng300;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


public class ChatboxController extends BaseController {
    @FXML
    private VBox messagesBox;

    @FXML
    private TextField messageField;

    // When either enter is pressed or Send is clicked
    @FXML
    public void sendMessage(ActionEvent event) {
        String message = messageField.getText().trim(); //store whatever was typed in messageField to message
        if (message.isEmpty()) return; //prevents empty messages from being sent
        messageField.clear(); //after message is sent the message field is cleared

        //THIS NEXT 2 LINES CAN BE DELETED WAS USED TO SIMULATE OPPONENT TEXT
        displayMessage(message, true);
        displayMessage("This is a test message", false);
    }

    //TODO: Connect User and Opponent to Chat
    //Logic for separating chat bubbles between user and opponent
    private void displayMessage(String message, boolean isUser){
        HBox messageRow = new HBox(); //create container for ONE message
        messageRow.setMaxWidth(Double.MAX_VALUE); // allow for row to stretch full length of screen needed for alignment of left and right

        Label messageLabel = new Label(message); //creates message text
        messageLabel.setWrapText(true); // long messages move to new line
        messageLabel.setMaxWidth(250); // to ensure messages from user and opponent don't cross each other as they can't go past a certain width size.

        if (isUser) {   //if user then the chat bubble is on the right and is pink color
            messageRow.setAlignment(Pos.CENTER_RIGHT);
            messageLabel.setStyle("-fx-background-color: #ff7aa8; -fx-padding: 8 12; -fx-background-radius: 15;");
        } else {        // if opponent then the chat bubble is on the left side and is gold/yellow
            messageRow.setAlignment(Pos.CENTER_LEFT);
            messageLabel.setStyle("-fx-background-color: #ffdf00; -fx-padding: 8 12; -fx-background-radius: 15;");
        }
        messageRow.getChildren().add(messageLabel); //adds message bubble to the row
        messagesBox.getChildren().add(messageRow);  //adds the row into the chat (displays the message)

    }


}
