package ca.ucalgary.seng300;

import java.io.IOException;
import java.util.Optional;

import ca.ucalgary.seng300.Games.Connect4;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Connect4Controller extends BaseController {

    @FXML
    private BorderPane gameBorderPane;
    @FXML
    private Label turnLabel;
    @FXML
    private GridPane boardGrid;
    @FXML
    private HBox columnButtonsBox;
    @FXML
    private Button backButton;
    @FXML
    private VBox gameChatHost;

    private LobbyChatPanelController gameChatController;
    private int lobbyId = -1;
    private boolean isOnlineGame;
    private boolean isMyTurn;

    private Connect4 game;
    private Circle[][] circles;

    @FXML
    @Override
    public void initialize() {
        super.initialize();
        if (gameChatHost != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/lobbyChatCompact.fxml"));
                Parent chatRoot = loader.load();
                gameChatController = loader.getController();
                gameChatHost.getChildren().add(chatRoot);
            } catch (IOException e) {
                System.err.println("Failed to load game chat: " + e.getMessage());
            }
        }
    }

    private void clearGameMoveHandler() {
        if (screenManager != null && screenManager.getClientHandler() != null) {
            screenManager.getClientHandler().setAsyncGameMoveHandler(null);
        }
    }

    @Override
    public void onNavigatedTo(Object data) {
        clearGameMoveHandler();
        lobbyId = -1;
        isOnlineGame = false;
        isMyTurn = true;
        if (gameChatController != null) {
            gameChatController.stop();
        }
        if (gameChatHost != null) {
            gameChatHost.setVisible(false);
        }

        Player opponentPlayer = new Player();
        if (data instanceof GameLaunchData g) {
            lobbyId = g.lobbyId;
            isOnlineGame = true;
            opponentPlayer.setUsername(g.opponentUsername);
            if (g.localPlaysAsPlayerOne) {
                game = new Connect4(0, player, opponentPlayer);
            } else {
                game = new Connect4(0, opponentPlayer, player);
            }
            isMyTurn = player.getUsername().equals(game.getCurrentPlayer().getUsername());
            if (backButton != null) {
                backButton.setText("Forfeit");
            }
            if (gameChatHost != null) {
                gameChatHost.setVisible(true);
                if (gameChatController != null && screenManager != null) {
                    gameChatController.attach(screenManager, screenManager.getCurrentPlayer(), lobbyId);
                }
            }
            ClientHandler ch = screenManager != null ? screenManager.getClientHandler() : null;
            if (ch != null) {
                ch.setAsyncGameMoveHandler(this::ingestRemoteConnect4Move);
            }
        } else {
            opponentPlayer.setUsername("Player 2");
            game = new Connect4(0, player, opponentPlayer);
            if (backButton != null) {
                backButton.setText("← Back");
            }
        }

        game.startGame();
        buildBoard();
        buildColumnButtons();
        updateTurnLabel();
        updateInputState();
    }

    private void ingestRemoteConnect4Move(String message) {
        if (!isOnlineGame || lobbyId < 0 || !message.startsWith(Protocol.GAME_MOVE + Protocol.DELIMITER)) {
            return;
        }
        String[] head = message.split(Protocol.DELIMITER, 3);
        if (head.length < 3) {
            return;
        }
        int lid;
        try {
            lid = Integer.parseInt(head[1].trim());
        } catch (NumberFormatException e) {
            return;
        }
        if (lid != lobbyId) {
            return;
        }
        try {
            int col = Integer.parseInt(head[2].trim());
            handleOpponentMove(col);
        } catch (NumberFormatException e) {
            // ignore
        }
    }

    private void buildBoard() {
        boardGrid.getChildren().clear();
        circles = new Circle[6][7];
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                Circle circle = new Circle(34);
                circle.setFill(Color.web("#303030"));
                circle.setStroke(Color.web("#1a40a0"));
                circle.setStrokeWidth(2);
                circles[row][col] = circle;
                boardGrid.add(circle, col, row);
            }
        }
    }

    private void buildColumnButtons() {
        columnButtonsBox.getChildren().clear();
        for (int col = 1; col <= 7; col++) {
            final int c = col;
            Button btn = new Button("\u25BC");
            btn.setStyle("-fx-background-color: #ff7aa8; -fx-text-fill: white; -fx-font-size: 16; -fx-background-radius: 4;");
            btn.setPrefWidth(76);
            btn.setOnAction(e -> handleColumnClick(c));
            columnButtonsBox.getChildren().add(btn);
        }
    }

    private void handleColumnClick(int col) {
        if (game.isGameOver()) {
            return;
        }
        if (isOnlineGame && !isMyTurn) {
            return;
        }
        if (!game.applyMove(col)) {
            return;
        }

        refreshBoard();

        if (isOnlineGame) {
            ClientHandler ch = screenManager.getClientHandler();
            if (ch != null) {
                ch.sendMessage(Protocol.GAME_MOVE + Protocol.DELIMITER + lobbyId + Protocol.DELIMITER + col);
            }
            isMyTurn = false;
            updateInputState();
        }

        int[] lastMove = game.getMostRecentMove();
        if (game.checkWinner(lastMove[0], lastMove[1])) {
            game.markCurrentPlayerAsWinner();
            showResult(game.getWinner() + " wins!");
            return;
        }
        if (game.checkForTies()) {
            game.markTie();
            showResult("It's a tie!");
            return;
        }
        game.changePlayer();
        updateTurnLabel();
        if (!isOnlineGame) {
            updateInputState();
        }
    }

    private void handleOpponentMove(int col) {
        if (game.isGameOver()) {
            return;
        }
        if (!game.applyMove(col)) {
            return;
        }

        refreshBoard();

        int[] lastMove = game.getMostRecentMove();
        if (game.checkWinner(lastMove[0], lastMove[1])) {
            game.markCurrentPlayerAsWinner();
            showResult(game.getWinner() + " wins!");
            return;
        }
        if (game.checkForTies()) {
            game.markTie();
            showResult("It's a tie!");
            return;
        }
        game.changePlayer();
        isMyTurn = player.getUsername().equals(game.getCurrentPlayer().getUsername());
        updateTurnLabel();
        updateInputState();
    }

    private void updateInputState() {
        columnButtonsBox.setDisable(isOnlineGame && !isMyTurn);
    }

    private void refreshBoard() {
        String[][] board = game.getBoard();
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                String cell = board[row][col];
                if (cell.equals(Connect4.PLAYER_ONE_TOKEN)) {
                    circles[row][col].setFill(Color.RED);
                    circles[row][col].setStroke(Color.DARKRED);
                } else if (cell.equals(Connect4.PLAYER_TWO_TOKEN)) {
                    circles[row][col].setFill(Color.YELLOW);
                    circles[row][col].setStroke(Color.GOLDENROD);
                } else {
                    circles[row][col].setFill(Color.web("#303030"));
                    circles[row][col].setStroke(Color.web("#1a40a0"));
                }
            }
        }
    }

    private void updateTurnLabel() {
        turnLabel.setText(game.getCurrentPlayer().getUsername() + "'s turn");
    }

    private void showResult(String message) {
        clearGameMoveHandler();
        if (gameChatController != null) {
            gameChatController.stop();
        }
        if (isOnlineGame && lobbyId >= 0 && screenManager != null && screenManager.getClientHandler() != null) {
            ClientHandler ch = screenManager.getClientHandler();
            Player p = screenManager.getCurrentPlayer();
            String winner = game.getWinner();
            final int lid = lobbyId;
            new Thread(() -> {
                ch.sendGameOver(lid, winner);
                if (p != null) {
                    ch.syncPlayerStats(p);
                }
            }).start();
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
        if (isOnlineGame && lobbyId >= 0) {
            screenManager.switchTo("MatchmakingRoom", Integer.valueOf(lobbyId));
        } else {
            screenManager.switchTo("Homepage");
        }
    }

    @FXML
    void backButtonPressed(ActionEvent event) {
        if (lobbyId >= 0 && screenManager != null && screenManager.getClientHandler() != null) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Forfeit");
            confirm.setHeaderText(null);
            confirm.setContentText("Forfeit this match? Your opponent will get the win.");
            Optional<ButtonType> r = confirm.showAndWait();
            if (r.isEmpty() || r.get() != ButtonType.OK) {
                return;
            }
            clearGameMoveHandler();
            if (gameChatController != null) {
                gameChatController.stop();
            }
            ClientHandler ch = screenManager.getClientHandler();
            Player p = screenManager.getCurrentPlayer();
            final int lid = lobbyId;
            new Thread(() -> {
                boolean ok = ch.sendForfeitGame(lid);
                if (ok && p != null) {
                    ch.syncPlayerStats(p);
                }
                javafx.application.Platform.runLater(() -> {
                    if (ok) {
                        screenManager.switchTo("MatchmakingRoom", Integer.valueOf(lid));
                    } else {
                        screenManager.showErrorAlert("Forfeit", "Could not forfeit (try again).");
                    }
                });
            }).start();
        } else {
            screenManager.switchTo("Homepage");
        }
    }
}

