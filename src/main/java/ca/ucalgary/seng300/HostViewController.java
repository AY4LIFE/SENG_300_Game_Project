package ca.ucalgary.seng300;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.application.Platform;
import java.util.List;


public class HostViewController extends BaseController {
    private static final String SERVER_IP = "155.248.221.156";
    @FXML
    private GridPane checkersGridPane;

    @FXML
    private GridPane connect4GridPane;

    @FXML
    private Button endHostingButton;

    @FXML
    private Label hostServerIP;


    //TODO: Connect username and rank to each gridPane(checkers or connect 4), parameter should be (GridPane grid, (however username/rank are stored))
    //UPDATE LOBBY TAKES SHOULD TAKE TWO ARGUMENTS (type of gridPane either checkersGridPane or connect4GridPane as first parameter and whatever is used to store username/rank (list probably) as parameter)
    public void updateLobby(GridPane grid, List<Player> players) {
        grid.getChildren().clear();

        int row = 0;
        // from the list of users ex [User("Sim",1),User("Sarah",2)]
        for (Player p: players) {
            Label username = new Label(p.getUsername());    //attach username to label
            Label rank = new Label("Rank " + p.getWins());  //attach rank to label

            username.setStyle("-fx-text-fill: black; -fx-font-size: 14px;");    //font/color of text
            rank.setStyle("-fx-text-fill: black; -fx-font-size: 14px;");        //font/color of text

            // arguments are (username/rank, column, row), ONLY TWO COLUMNS 0 for username and 1 for Rank
            grid.add(username, 0, row);
            grid.add(rank, 1, row);

            row++; //increment row each time new user is added

        }
    }
    //TODO: Close the app when "End Hosting button is clicked" -- DONE
    @FXML
    void endHosting() {
        screenManager.switchTo("mainLogin");
    }

    @Override
    public void onNavigatedTo(Object data) {
        if (screenManager == null) return;
        ClientHandler clientHandler = screenManager.getClientHandler();

        String ip = (clientHandler != null) ? clientHandler.getServerIP() : "";
        hostServerIP.setText("SERVER IP ADDRESS: " + (ip.isEmpty() ? SERVER_IP : ip));

        if (clientHandler == null) return;

        new Thread(() -> {
            java.util.List<String[]> entries = clientHandler.requestLobbyList();

            Platform.runLater(() -> {
                if (entries == null) return;

                java.util.List<Player> checkerPlayers = new java.util.ArrayList<>();
                java.util.List<Player> connect4Players = new java.util.ArrayList<>();

                for (String[] entry : entries) {
                    if (entry.length < 4) continue;
                    Player p = new Player();
                    p.setUsername(entry[1]);
                    p.setWins(Integer.parseInt(entry[2]));
                    if (entry[3].equalsIgnoreCase("Checkers")) {
                        checkerPlayers.add(p);
                    } else if (entry[3].equalsIgnoreCase("Connect4")) {
                        connect4Players.add(p);
                    }
                }

                updateLobby(checkersGridPane, checkerPlayers);
                updateLobby(connect4GridPane, connect4Players);
            });
        }).start();
    }


}

