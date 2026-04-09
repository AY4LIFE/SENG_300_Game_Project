package ca.ucalgary.seng300;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class MatchmakingRoomController extends BaseController {
    private boolean matchmakingActive = false;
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
    void MMCheckersButtonPressed(ActionEvent event) {
        startMatchmaking("Checkers", MMCheckersButton);
    }

    @FXML
    void MMConnect4ButtonPressed(ActionEvent event) {
        startMatchmaking("Connect4", MMConnect4Button);
    }

    private void startMatchmaking(String gameType, Button button) {
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler == null) return;

        matchmakingActive = true;
        button.setDisable(true);
        button.setText("Waiting for opponent...");

        clientHandler.sendMessage(Protocol.JOIN_QUEUE + Protocol.DELIMITER + gameType);

        if (player != null) {
            GridPane targetList = gameType.equalsIgnoreCase("Checkers") ? CheckersList : Connect4List;
            int row = targetList.getChildren().size() / 2;
            targetList.add(labelStyle(player.getUsername()), 0, row);
            targetList.add(labelStyle("Wins: " + player.getWins()), 1, row);
        }

        clientHandler.startListening(message -> {
            if (message.startsWith(Protocol.MATCH_FOUND)) {
                // Format: MATCH_FOUND:lobbyID:gameType:opponentUsername:isFirst
                String[] parts = message.split(":");
                if (parts.length >= 5) {
                    String[] gameData = {parts[1], parts[2], parts[3], parts[4]};
                    Platform.runLater(() -> {
                        matchmakingActive = false;
                        clientHandler.stopListening();
                        String screen = parts[2].equalsIgnoreCase("Checkers") ? "Checkers" : "Connect4";
                        screenManager.switchTo(screen, gameData);
                    });
                }
            }
        });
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
        //if (matchmakingActive) return;
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler == null) return;

        new Thread(() -> {
            java.util.List<String[]> entries = clientHandler.requestQueueList();

            Platform.runLater(() -> {
                CheckersList.getChildren().clear();
                Connect4List.getChildren().clear();

                if (entries == null) return;

                int checkersRow = 0;
                int connect4Row = 0;

                for (String[] entry : entries) {
                    if (entry.length < 3) continue;

                    String username = entry[0];
                    String wins = "Wins: " + entry[1];
                    String gameType = entry[2];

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
