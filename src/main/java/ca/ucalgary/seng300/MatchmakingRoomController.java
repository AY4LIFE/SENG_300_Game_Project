package ca.ucalgary.seng300;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class MatchmakingRoomController extends BaseController{
    @FXML
    private Label serverIPLabel;

    @FXML
    private GridPane CheckersList;

    @FXML
    private GridPane Connect4List;

    @FXML
    private Button ExitButton;

    @FXML
    private Button MMCheckersButton;

    @FXML
    private Button MMConnect4Button;

    @FXML
    private Button RefreshButton;

    @FXML
    void ExitButtonPressed(ActionEvent event) { //return to homescreen when pressing exit
        screenManager.switchTo("Homepage");
    }

    @FXML
    void MMCheckersButtonPressed(ActionEvent event) { //after pressing, begin matchmaking for checkers and switch to the checkers board

    }

    @FXML
    void MMConnect4ButtonPressed(ActionEvent event) { //after pressing begin matchmaking for connect4 and switch to the connect 4 board

    }



    @FXML
    void RefreshButtonPressed(ActionEvent event) { //refresh the list of players in a lobby
        refreshLists();
    }

    private Label labelStyle (String text) { //helper function to style the label correctly, input a string and it changes the font, size, and text colour
        Label label = new Label(text);
        label.setTextFill(Color.WHITE);
        label.setFont(Font.font("Comic Sans MS", 20));
        return label;
    }

    //TODO: Properly connect the list to display username and rank of users from the data base.


    private void refreshLists() {
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler == null) return;

        new Thread(() -> {
            java.util.List<String[]> entries = clientHandler.requestLobbyList();

            Platform.runLater(() -> {
                CheckersList.getChildren().clear();
                Connect4List.getChildren().clear();

                if (entries == null) return;

                int checkersRow = 0;
                int connect4Row = 0;

                for (String[] entry : entries) {
                    if (entry.length < 4) continue;

                    String username = entry[1];
                    String wins = "Wins: " + entry[2];
                    String gameType = entry[3];

                    if (gameType.equalsIgnoreCase("Checkers")) {
                        CheckersList.add(labelStyle(username), 0, checkersRow);
                        CheckersList.add(labelStyle(wins),     1, checkersRow);
                        checkersRow++;
                    } else if (gameType.equalsIgnoreCase("Connect4")) {
                        Connect4List.add(labelStyle(username), 0, connect4Row);
                        Connect4List.add(labelStyle(wins),     1, connect4Row);
                        connect4Row++;
                    }
                }
            });
        }).start();
    }

    @Override
    public void onNavigatedTo(Object data){
        if (screenManager == null) return;
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler != null) {
            String ip = clientHandler.getServerIP();
            serverIPLabel.setText("Server IP Address: " + (ip.isEmpty() ? "unavailable" : ip));
        }
        refreshLists();
    }
}
