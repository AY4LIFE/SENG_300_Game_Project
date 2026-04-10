package ca.ucalgary.seng300;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.util.List;

/**
 * Host runs the LAN server; this screen uses a localhost client connection only to show live lobby lists.
 * Players create lobbies from the matchmaking screen after joining the host IP.
 */
public class HostViewController extends BaseController {

    @FXML
    private GridPane checkersGridPane;

    @FXML
    private GridPane connect4GridPane;

    @FXML
    private Button endHostingButton;

    @FXML
    private Button refreshLobbiesButton;

    @FXML
    private Label hostServerIP;

    @FXML
    private Label hostInstructionsLabel;

    public void updateLobby(GridPane grid, List<Player> players) {
        grid.getChildren().clear();
        int row = 0;
        for (Player p : players) {
            Label username = new Label(p.getUsername());
            Label rank = new Label("Rank " + p.getWins());
            username.setStyle("-fx-text-fill: white; -fx-font-size: 14px;-fx-font-family: 'Comic Sans MS'; -fx-padding: 0 0 0 30");
            rank.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-family: 'Comic Sans MS'; -fx-padding: 0 0 0 30");
            grid.add(username, 0, row);
            grid.add(rank, 1, row);
            row++;
        }
    }

    @FXML
    void refreshLobbiesPressed() {
        loadLobbyGridsFromServer();
    }

    @FXML
    void endHosting() {
        ClientHandler ch = screenManager != null ? screenManager.getClientHandler() : null;
        if (ch != null) {
            ch.disconnect();
        }
        if (screenManager != null) {
            screenManager.setClientHandler(null);
            screenManager.switchTo("mainLogin");
        }
    }

    private void loadLobbyGridsFromServer() {
        ClientHandler clientHandler = screenManager != null ? screenManager.getClientHandler() : null;
        if (clientHandler == null) {
            return;
        }

        new Thread(() -> {
            List<String[]> entries = clientHandler.requestLobbyList();

            Platform.runLater(() -> {
                if (entries == null) {
                    return;
                }

                List<Player> checkerPlayers = new java.util.ArrayList<>();
                List<Player> connect4Players = new java.util.ArrayList<>();

                for (String[] entry : entries) {
                    if (entry.length < 4) {
                        continue;
                    }
                    Player p = new Player();
                    p.setUsername("#" + entry[0] + " " + entry[1]);
                    try {
                        p.setWins(Integer.parseInt(entry[2].trim()));
                    } catch (NumberFormatException e) {
                        p.setWins(0);
                    }
                    String gt = entry[3];
                    if (gt.equalsIgnoreCase("Checkers")) {
                        checkerPlayers.add(p);
                    } else if (gt.equalsIgnoreCase("Connect4")) {
                        connect4Players.add(p);
                    }
                }

                updateLobby(checkersGridPane, checkerPlayers);
                updateLobby(connect4GridPane, connect4Players);
            });
        }).start();
    }

    @Override
    public void onNavigatedTo(Object data) {
        if (screenManager == null) {
            return;
        }
        String lan = LanAddress.getPreferredLanIPv4();
        hostServerIP.setText("LAN SERVER — others connect to: " + lan + "  (port " + Protocol.SERVER_PORT + ")");
        if (hostInstructionsLabel != null) {
            hostInstructionsLabel.setText(
                    "Players join that IP from Play → Join a Lobby, then create or join lobbies there.");
        }
        loadLobbyGridsFromServer();
    }
}
