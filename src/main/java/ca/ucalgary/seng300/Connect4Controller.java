package ca.ucalgary.seng300;

import ca.ucalgary.seng300.Games.Connect4;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Connect4Controller extends BaseController {

    @FXML private Label turnLabel;
    @FXML private GridPane boardGrid;
    @FXML private HBox columnButtonsBox;
    @FXML private Button backButton;

    private Connect4 game;
    private Circle[][] circles;

    private boolean isOnlineGame = false;
    private int lobbyId = -1;
    private boolean isMyTurn = true;

    @Override
    public void onNavigatedTo(Object data) {
        isOnlineGame = false;
        isMyTurn = true;

        if (data instanceof String[]) {
            String[] gameData = (String[]) data;
            // gameData: [lobbyID, gameType, opponentUsername, isFirst]
            lobbyId = Integer.parseInt(gameData[0]);
            String opponentUsername = gameData[2];
            isMyTurn = Boolean.parseBoolean(gameData[3]);
            isOnlineGame = true;

            Player opponentPlayer = new Player();
            opponentPlayer.setUsername(opponentUsername);
            if (isMyTurn) {
                game = new Connect4(0, player, opponentPlayer);
            } else {
                game = new Connect4(0, opponentPlayer, player);
            }

            screenManager.getClientHandler().startListening(message -> {
                if (message.startsWith(Protocol.GAME_MOVE + ":")) {
                    String[] parts = message.split(":", 3);
                    if (parts.length >= 3) {
                        int col = Integer.parseInt(parts[2].trim());
                        Platform.runLater(() -> handleOpponentMove(col));
                    }
                }
            });
        } else {
            Player playerTwo = new Player();
            playerTwo.setUsername("Player 2");
            game = new Connect4(0, player, playerTwo);
        }

        game.startGame();
        buildBoard();
        buildColumnButtons();
        updateTurnLabel();
        updateInputState();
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
        if (game.isGameOver()) return;
        if (isOnlineGame && !isMyTurn) return;
        if (!game.applyMove(col)) return;

        refreshBoard();

        if (isOnlineGame) {
            screenManager.getClientHandler().sendMessage(
                Protocol.GAME_MOVE + Protocol.DELIMITER + lobbyId + Protocol.DELIMITER + col);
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
    }

    private void handleOpponentMove(int col) {
        if (game.isGameOver()) return;
        if (!game.applyMove(col)) return;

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
        isMyTurn = true;
        updateInputState();
        updateTurnLabel();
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
        if (isOnlineGame) screenManager.getClientHandler().stopListening();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
        screenManager.switchTo("Homepage");
    }

    @FXML
    void backButtonPressed(ActionEvent event) {
        if (isOnlineGame) screenManager.getClientHandler().stopListening();
        screenManager.switchTo("Homepage");
    }
}
