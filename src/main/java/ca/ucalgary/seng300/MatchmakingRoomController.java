package ca.ucalgary.seng300;

import java.io.IOException;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class MatchmakingRoomController extends BaseController {

    @FXML
    private StackPane rootStack;

    @FXML
    private javafx.scene.layout.BorderPane mainBorderPane;

    @FXML
    private Region dimOverlay;

    @FXML
    private VBox lobbyRoomCard;

    @FXML
    private Label inLobbyTitleLabel;

    @FXML
    private Label inLobbyMetaLabel;

    @FXML
    private VBox lobbyMembersBox;

    @FXML
    private Button startGameButton;

    @FXML
    private Button leaveLobbyRoomButton;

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
    private TextField createLobbyNameField;

    @FXML
    private ComboBox<String> createGameTypeCombo;

    @FXML
    private TextField createMaxPlayersField;

    @FXML
    private Button createLobbyButton;

    @FXML
    private VBox lobbyChatHost;

    private LobbyChatPanelController lobbyRoomChatController;

    private Timeline lobbyPollTimeline;
    private int activeLobbyId = -1;

    private enum RoomOverlay {
        NONE, LOBBY, QUEUE_WAIT
    }

    private RoomOverlay overlay = RoomOverlay.NONE;

    @Override
    public void initialize() {
        super.initialize();
        if (createGameTypeCombo != null) {
            createGameTypeCombo.getItems().setAll("Checkers", "Connect4");
            createGameTypeCombo.getSelectionModel().selectFirst();
        }
        if (createMaxPlayersField != null) {
            createMaxPlayersField.setText(String.valueOf(Protocol.MAX_LOBBY_PLAYERS));
            createMaxPlayersField.setEditable(false);
        }
        if (lobbyChatHost != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/lobbyChatCompact.fxml"));
                Parent chatRoot = loader.load();
                lobbyRoomChatController = loader.getController();
                lobbyChatHost.getChildren().add(chatRoot);
            } catch (IOException e) {
                System.err.println("Failed to load lobby chat: " + e.getMessage());
            }
        }
    }

    @FXML
    void createLobbyPressed() {
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (screenManager == null || clientHandler == null) {
            return;
        }
        String name = createLobbyNameField != null ? createLobbyNameField.getText().trim() : "";
        if (name.isEmpty()) {
            screenManager.showErrorAlert("Create lobby", "Enter a lobby name.");
            return;
        }
        String gameType = createGameTypeCombo != null && createGameTypeCombo.getValue() != null
                ? createGameTypeCombo.getValue()
                : "Checkers";
        int max = Protocol.MAX_LOBBY_PLAYERS;
        if (createMaxPlayersField != null) {
            createMaxPlayersField.setText(String.valueOf(max));
        }

        createLobbyButton.setDisable(true);
        final int maxPlayers = max;
        new Thread(() -> {
            int lobbyId = clientHandler.sendCreateLobbyRequest(name, maxPlayers, gameType);
            Platform.runLater(() -> {
                createLobbyButton.setDisable(false);
                if (lobbyId < 0) {
                    screenManager.showErrorAlert("Create lobby", "Server could not create the lobby.");
                } else {
                    refreshLists();
                    showLobbyOverlay(lobbyId);
                }
            });
        }).start();
    }

    @FXML
    void ExitButtonPressed(ActionEvent event) {
        if (overlay == RoomOverlay.QUEUE_WAIT) {
            cancelQueueSearch(() -> screenManager.switchTo("Homepage"));
            return;
        }
        leaveLobbyIfActive(() -> screenManager.switchTo("Homepage"));
    }

    @FXML
    void MMCheckersButtonPressed(ActionEvent event) {
        runMatchmakingJoin("Checkers");
    }

    @FXML
    void MMConnect4ButtonPressed(ActionEvent event) {
        runMatchmakingJoin("Connect4");
    }

    private void runMatchmakingJoin(String gameType) {
        ClientHandler ch = screenManager.getClientHandler();
        if (ch == null) {
            return;
        }
        ch.setAsyncGameMoveHandler(null);
        ch.setAsyncMatchFoundHandler(this::onMatchFoundFromServer);
        MMCheckersButton.setDisable(true);
        MMConnect4Button.setDisable(true);
        new Thread(() -> {
            boolean ok = ch.joinMatchmakingQueue(gameType);
            Platform.runLater(() -> {
                MMCheckersButton.setDisable(false);
                MMConnect4Button.setDisable(false);
                if (ok) {
                    showQueueWaitingOverlay(gameType);
                } else {
                    ch.setAsyncMatchFoundHandler(null);
                    screenManager.showErrorAlert("Matchmaking", "Could not join the queue (already queued?).");
                }
            });
        }).start();
    }

    private void onMatchFoundFromServer(String message) {
        if (overlay != RoomOverlay.QUEUE_WAIT) {
            return;
        }
        String[] parts = message.split(Protocol.DELIMITER, 5);
        if (parts.length < 5) {
            return;
        }
        try {
            int lobbyId = Integer.parseInt(parts[1].trim());
            String gt = parts[2].trim();
            String opponent = parts[3].trim();
            boolean isFirst = Boolean.parseBoolean(parts[4].trim());
            hideOverlayUi();
            overlay = RoomOverlay.NONE;
            ClientHandler ch = screenManager.getClientHandler();
            if (ch != null) {
                ch.setAsyncMatchFoundHandler(null);
            }
            GameLaunchData launch = new GameLaunchData(lobbyId, gt, opponent, isFirst);
            if (gt.equalsIgnoreCase("Connect4")) {
                screenManager.switchTo("Connect4", launch);
            } else {
                screenManager.switchTo("Checkers", launch);
            }
        } catch (NumberFormatException e) {
            screenManager.showErrorAlert("Matchmaking", "Invalid match data from server.");
        }
    }

    private void showQueueWaitingOverlay(String gameType) {
        overlay = RoomOverlay.QUEUE_WAIT;
        activeLobbyId = -1;
        stopLobbyPolling();
        if (lobbyRoomChatController != null) {
            lobbyRoomChatController.stop();
        }
        dimOverlay.setVisible(true);
        lobbyRoomCard.setVisible(true);
        mainBorderPane.setOpacity(0.42);
        inLobbyTitleLabel.setText("Finding a match");
        inLobbyMetaLabel.setText("Waiting for another player for " + gameType + "…");
        lobbyMembersBox.getChildren().clear();
        Label waitLbl = new Label("You are in the queue.\nWhen someone joins, the game will start.");
        waitLbl.setTextFill(Color.web("#c0c0c0"));
        waitLbl.setFont(Font.font("Comic Sans MS", 16));
        waitLbl.setWrapText(true);
        lobbyMembersBox.getChildren().add(waitLbl);
        if (lobbyChatHost != null) {
            lobbyChatHost.setVisible(false);
            lobbyChatHost.setManaged(false);
        }
        startGameButton.setVisible(false);
        startGameButton.setManaged(false);
        leaveLobbyRoomButton.setText("Cancel search");
    }

    @FXML
    void RefreshButtonPressed(ActionEvent event) {
        refreshLists();
    }

    @FXML
    void startGamePressed() {
        ClientHandler ch = screenManager.getClientHandler();
        if (ch == null || activeLobbyId < 0) {
            return;
        }
        startGameButton.setDisable(true);
        new Thread(() -> {
            boolean ok = ch.sendStartGame(activeLobbyId);
            LobbyDetailsSnapshot snap = ch.requestLobbyDetails(activeLobbyId);
            Platform.runLater(() -> {
                startGameButton.setDisable(false);
                if (!ok) {
                    screenManager.showErrorAlert("Start game", "Only the host can start, with at least 2 players.");
                } else if (snap != null && snap.started) {
                    navigateToGame(snap);
                }
            });
        }).start();
    }

    @FXML
    void leaveLobbyRoomPressed() {
        if (overlay == RoomOverlay.QUEUE_WAIT) {
            cancelQueueSearch(this::refreshLists);
            return;
        }
        leaveLobbyIfActive(() -> refreshLists());
    }

    private void cancelQueueSearch(Runnable afterOnFxThread) {
        ClientHandler ch = screenManager != null ? screenManager.getClientHandler() : null;
        new Thread(() -> {
            if (ch != null) {
                ch.leaveMatchmakingQueue();
                ch.setAsyncMatchFoundHandler(null);
            }
            Platform.runLater(() -> {
                hideOverlayUi();
                overlay = RoomOverlay.NONE;
                restoreLobbyCardChrome();
                MMCheckersButton.setDisable(false);
                MMConnect4Button.setDisable(false);
                if (afterOnFxThread != null) {
                    afterOnFxThread.run();
                }
            });
        }).start();
    }

    private void restoreLobbyCardChrome() {
        if (lobbyChatHost != null) {
            lobbyChatHost.setVisible(true);
            lobbyChatHost.setManaged(true);
        }
        startGameButton.setManaged(true);
        leaveLobbyRoomButton.setText("Leave lobby");
    }

    private void leaveLobbyIfActive(Runnable afterOnFxThread) {
        ClientHandler ch = screenManager != null ? screenManager.getClientHandler() : null;
        if (ch == null || activeLobbyId < 0) {
            if (afterOnFxThread != null) {
                afterOnFxThread.run();
            }
            return;
        }
        new Thread(() -> {
            ch.sendLeaveLobbyRequest();
            Platform.runLater(() -> {
                stopLobbyPolling();
                hideOverlayUi();
                activeLobbyId = -1;
                overlay = RoomOverlay.NONE;
                restoreLobbyCardChrome();
                if (afterOnFxThread != null) {
                    afterOnFxThread.run();
                }
            });
        }).start();
    }

    private void showLobbyOverlay(int lobbyId) {
        activeLobbyId = lobbyId;
        overlay = RoomOverlay.LOBBY;
        restoreLobbyCardChrome();
        dimOverlay.setVisible(true);
        lobbyRoomCard.setVisible(true);
        mainBorderPane.setOpacity(0.42);

        new Thread(() -> {
            ClientHandler ch = screenManager.getClientHandler();
            if (ch == null) {
                return;
            }
            LobbyDetailsSnapshot d = ch.requestLobbyDetails(lobbyId);
            Platform.runLater(() -> {
                if (d == null) {
                    screenManager.showErrorAlert("Lobby", "Could not open lobby details.");
                    hideOverlayUi();
                    activeLobbyId = -1;
                    overlay = RoomOverlay.NONE;
                    return;
                }
                if (d.started) {
                    navigateToGame(d);
                    return;
                }
                applyLobbyDetailsToUi(d);
                if (lobbyRoomChatController != null && screenManager != null) {
                    lobbyRoomChatController.attach(screenManager, screenManager.getCurrentPlayer(), lobbyId);
                }
                startLobbyPolling();
            });
        }).start();
    }

    private void hideOverlayUi() {
        if (lobbyRoomChatController != null) {
            lobbyRoomChatController.stop();
        }
        dimOverlay.setVisible(false);
        lobbyRoomCard.setVisible(false);
        mainBorderPane.setOpacity(1.0);
    }

    private void startLobbyPolling() {
        stopLobbyPolling();
        lobbyPollTimeline = new Timeline(new KeyFrame(Duration.millis(1300), e -> {
            ClientHandler ch = screenManager.getClientHandler();
            if (ch == null || activeLobbyId < 0) {
                return;
            }
            new Thread(() -> {
                LobbyDetailsSnapshot d = ch.requestLobbyDetails(activeLobbyId);
                Platform.runLater(() -> {
                    if (d == null) {
                        stopLobbyPolling();
                        hideOverlayUi();
                        activeLobbyId = -1;
                        overlay = RoomOverlay.NONE;
                        screenManager.showInfoAlert("Lobby", "You left the lobby or were removed.");
                        refreshLists();
                        return;
                    }
                    if (d.started) {
                        navigateToGame(d);
                        return;
                    }
                    applyLobbyDetailsToUi(d);
                });
            }).start();
        }));
        lobbyPollTimeline.setCycleCount(Timeline.INDEFINITE);
        lobbyPollTimeline.play();
    }

    private void stopLobbyPolling() {
        if (lobbyPollTimeline != null) {
            lobbyPollTimeline.stop();
            lobbyPollTimeline = null;
        }
    }

    private void navigateToGame(LobbyDetailsSnapshot d) {
        stopLobbyPolling();
        hideOverlayUi();
        activeLobbyId = -1;
        overlay = RoomOverlay.NONE;
        Player me = screenManager.getCurrentPlayer();
        String myName = me != null ? me.getUsername() : "";
        String opponent = "Opponent";
        for (String m : d.members) {
            if (!m.equals(myName)) {
                opponent = m;
                break;
            }
        }
        boolean localFirst = myName.equals(d.hostUsername);
        GameLaunchData launch = new GameLaunchData(d.lobbyId, d.gameType, opponent, localFirst);
        if (d.gameType != null && d.gameType.equalsIgnoreCase("Connect4")) {
            screenManager.switchTo("Connect4", launch);
        } else {
            screenManager.switchTo("Checkers", launch);
        }
    }

    private void applyLobbyDetailsToUi(LobbyDetailsSnapshot d) {
        inLobbyTitleLabel.setText(d.lobbyName);
        inLobbyMetaLabel.setText("Game: " + d.gameType + "   ·   Players: " + d.members.size() + " / " + d.maxPlayers
                + "   ·   Host: " + d.hostUsername);

        Player me = screenManager.getCurrentPlayer();
        String myName = me != null ? me.getUsername() : "";
        boolean host = d.isHost(myName);

        startGameButton.setVisible(host && d.members.size() >= 2 && !d.started);
        startGameButton.setManaged(host && d.members.size() >= 2 && !d.started);

        lobbyMembersBox.getChildren().clear();
        ClientHandler ch = screenManager.getClientHandler();

        for (String member : d.members) {
            HBox row = new HBox(10);
            row.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
            Label nameLbl = new Label(member + (member.equals(d.hostUsername) ? "  (host)" : ""));
            nameLbl.setTextFill(Color.WHITE);
            nameLbl.setFont(Font.font("Comic Sans MS", 16));
            row.getChildren().add(nameLbl);

            if (host && !member.equals(d.hostUsername) && ch != null) {
                Button kick = new Button("Kick");
                kick.setFont(Font.font("Comic Sans MS", 12));
                kick.setStyle("-fx-background-color: #c62828; -fx-text-fill: white;");
                final String target = member;
                final int lid = d.lobbyId;
                kick.setOnAction(ev -> new Thread(() -> {
                    boolean ok = ch.kickPlayer(target, lid);
                    Platform.runLater(() -> {
                        if (!ok) {
                            screenManager.showErrorAlert("Kick", "Could not remove " + target + ".");
                        }
                    });
                }).start());
                row.getChildren().add(kick);
            }
            lobbyMembersBox.getChildren().add(row);
        }
    }

    private Label labelStyle(String text) {
        Label label = new Label(text);
        label.setTextFill(Color.WHITE);
        label.setFont(Font.font("Comic Sans MS", 18));
        return label;
    }

    private void prepareGrid(GridPane grid) {
        grid.getChildren().clear();
        grid.getColumnConstraints().clear();
        for (int c = 0; c < 4; c++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setHgrow(Priority.SOMETIMES);
            cc.setMinWidth(36);
            grid.getColumnConstraints().add(cc);
        }
        grid.add(labelStyle("Lobby #"), 0, 0);
        grid.add(labelStyle("User"), 1, 0);
        grid.add(labelStyle("Wins"), 2, 0);
        grid.add(labelStyle("Join"), 3, 0);
    }

    private void refreshLists() {
    
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler == null) {
            return;
        }

        new Thread(() -> {
            java.util.List<String[]> entries = clientHandler.requestQueueList();

            Platform.runLater(() -> {
                prepareGrid(CheckersList);
                prepareGrid(Connect4List);

                if (entries == null) {
                    return;
                }

                int checkersRow = 1;
                int connect4Row = 1;

                for (String[] entry : entries) {
                    if (entry.length < 4) {
                        continue;
                    }

                    String lobbyId = entry[0];
                    String username = entry[1];
                    String wins = entry[2];
                    String gameType = entry[3];

                    if (gameType.equalsIgnoreCase("Checkers")) {
                        addLobbyDataRow(CheckersList, checkersRow, lobbyId, username, wins, clientHandler);
                        checkersRow++;
                    } else if (gameType.equalsIgnoreCase("Connect4")) {
                        addLobbyDataRow(Connect4List, connect4Row, lobbyId, username, wins, clientHandler);
                        connect4Row++;
                    }
                }
            });
        }).start();
    }

    private void addLobbyDataRow(GridPane grid, int row, String lobbyId, String username, String wins,
            ClientHandler clientHandler) {
        grid.add(labelStyle(lobbyId), 0, row);
        grid.add(labelStyle(username), 1, row);
        grid.add(labelStyle("Wins: " + wins), 2, row);

        int id;
        try {
            id = Integer.parseInt(lobbyId.trim());
        } catch (NumberFormatException e) {
            grid.add(labelStyle("—"), 3, row);
            return;
        }

        Button join = new Button("Join");
        join.setFont(Font.font("Comic Sans MS", 14));
        join.setStyle("-fx-background-color: #606060; -fx-text-fill: white;");
        final int lobbyIdFinal = id;
        join.setOnAction(e -> new Thread(() -> {
            boolean ok = clientHandler.requestLobbyJoin(lobbyIdFinal);
            Platform.runLater(() -> {
                if (!ok) {
                    screenManager.showErrorAlert("Join failed",
                            "Could not join lobby " + lobbyIdFinal + " (full, in progress, or already in a lobby).");
                } else {
                    refreshLists();
                    showLobbyOverlay(lobbyIdFinal);
                }
            });
        }).start());

        grid.add(join, 3, row);
    }

    @Override
    public void onNavigatedTo(Object data) {
        if (screenManager == null) {
            return;
        }
        ClientHandler clientHandler = screenManager.getClientHandler();
        if (clientHandler != null) {
            clientHandler.setAsyncGameMoveHandler(null);
            clientHandler.setAsyncMatchFoundHandler(null);
            String ip = clientHandler.getServerIP();
            serverIPLabel.setText("Connected to game server: " + (ip.isEmpty() ? "unavailable" : ip));
        }
        if (data instanceof Integer) {
            refreshLists();
            showLobbyOverlay((Integer) data);
            return;
        }
        refreshLists();
    }
}
