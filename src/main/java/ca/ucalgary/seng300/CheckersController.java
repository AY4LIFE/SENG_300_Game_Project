package ca.ucalgary.seng300;

import ca.ucalgary.seng300.Games.Checkerboard;
import ca.ucalgary.seng300.Games.Checkers;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class CheckersController extends BaseController {

    @FXML private Label turnLabel;
    @FXML private Label statusLabel;
    @FXML private GridPane boardGrid;
    @FXML private Button backButton;

    private Checkers game;
    private static final int CELL_SIZE = 70;

    private int selectedRow = -1;
    private int selectedCol = -1;
    private boolean hasSelected = false;
    private boolean awaitingChainJump = false;

    private boolean isOnlineGame = false;
    private int lobbyId = -1;
    private boolean isMyTurn = true;

    @Override
    public void onNavigatedTo(Object data) {
        isOnlineGame = false;
        isMyTurn = true;
        selectedRow = -1;
        selectedCol = -1;
        hasSelected = false;
        awaitingChainJump = false;

        if (data instanceof String[]) {
            String[] gameData = (String[]) data;
            // gameData: [lobbyID, gameType, opponentUsername, isFirst]
            lobbyId = Integer.parseInt(gameData[0]);
            String opponentUsername = gameData[2];
            isMyTurn = Boolean.parseBoolean(gameData[3]);
            isOnlineGame = true;

            Player opponentPlayer = new Player();
            opponentPlayer.setUsername(opponentUsername);

            // Construct with correct player order so game token colours match
            if (isMyTurn) {
                game = new Checkers(0, player, opponentPlayer);
            } else {
                game = new Checkers(0, opponentPlayer, player);
            }

            screenManager.getClientHandler().startListening(message -> {
                if (message.startsWith(Protocol.GAME_MOVE + ":")) {
                    // Format: GAME_MOVE:lobbyID:fromRow,fromCol,toRow,toCol,done
                    String[] parts = message.split(":", 3);
                    if (parts.length >= 3) {
                        String[] mv = parts[2].split(",");
                        if (mv.length >= 5) {
                            int fr = Integer.parseInt(mv[0]);
                            int fc = Integer.parseInt(mv[1]);
                            int tr = Integer.parseInt(mv[2]);
                            int tc = Integer.parseInt(mv[3]);
                            boolean done = Boolean.parseBoolean(mv[4]);
                            Platform.runLater(() -> handleOpponentMove(fr, fc, tr, tc, done));
                        }
                    }
                }
            });
        } else {
            Player playerTwo = new Player();
            playerTwo.setUsername("Player 2");
            game = new Checkers(0, player, playerTwo);
        }

        refreshBoard();
        updateTurnLabel();
        updateInputState();
    }

    private StackPane createCell(int row, int col, int piece) {
        StackPane cell = new StackPane();
        Rectangle bg = new Rectangle(CELL_SIZE, CELL_SIZE);
        boolean isDark = (row + col) % 2 == 1;
        bg.setFill(isDark ? Color.web("#5c3317") : Color.web("#f5deb3"));

        if (hasSelected && row == selectedRow && col == selectedCol) {
            bg.setStroke(Color.GOLD);
            bg.setStrokeWidth(3);
        } else if (awaitingChainJump && row == selectedRow && col == selectedCol) {
            bg.setStroke(Color.CYAN);
            bg.setStrokeWidth(3);
        }

        cell.getChildren().add(bg);

        if (piece != Checkerboard.EMPTY) {
            Circle circle = new Circle(CELL_SIZE / 2.0 - 8);
            if (piece == Checkerboard.BLACK || piece == Checkerboard.BLACK_KING) {
                circle.setFill(Color.web("#333333"));
                circle.setStroke(Color.GRAY);
            } else {
                circle.setFill(Color.FIREBRICK);
                circle.setStroke(Color.LIGHTCORAL);
            }
            circle.setStrokeWidth(2);
            cell.getChildren().add(circle);

            if (piece == Checkerboard.BLACK_KING || piece == Checkerboard.RED_KING) {
                Label kingLabel = new Label("K");
                kingLabel.setStyle("-fx-text-fill: gold; -fx-font-weight: bold; -fx-font-size: 18;");
                cell.getChildren().add(kingLabel);
            }
        }

        return cell;
    }

    private void refreshBoard() {
        boardGrid.getChildren().clear();
        int[][] board = game.getCheckerboard().getBoard();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                final int r = row, c = col;
                StackPane cell = createCell(row, col, board[row][col]);
                cell.setOnMouseClicked(e -> handleCellClick(r, c));
                boardGrid.add(cell, col, row);
            }
        }
    }

    private void handleCellClick(int row, int col) {
        if (game.isGameOver()) return;
        if (isOnlineGame && !isMyTurn) return;

        int[][] board = game.getCheckerboard().getBoard();
        int piece = board[row][col];
        int currentColor = game.getCurrentPlayerColor();

        if (awaitingChainJump) {
            int fromRow = selectedRow, fromCol = selectedCol;
            int[] move = {fromRow, fromCol, row, col};
            if (game.applyMove(move)) {
                boolean canJump = safeCanJumpAgain(row, col);
                if (isOnlineGame) {
                    sendMove(fromRow, fromCol, row, col, !canJump);
                    if (!canJump) { isMyTurn = false; updateInputState(); }
                }
                if (canJump) {
                    selectedRow = row;
                    selectedCol = col;
                    statusLabel.setText("Chain jump! Continue jumping.");
                } else {
                    awaitingChainJump = false;
                    hasSelected = false;
                    statusLabel.setText("");
                    if (game.checkAndMarkWinner()) {
                        refreshBoard();
                        showResult(game.getWinner() + " wins!");
                        return;
                    }
                    game.changePlayer();
                    updateTurnLabel();
                }
                refreshBoard();
            } else {
                statusLabel.setText("Invalid move. Try again.");
            }
            return;
        }

        if (!hasSelected) {
            if (isCurrentPlayerPiece(piece, currentColor)) {
                selectedRow = row;
                selectedCol = col;
                hasSelected = true;
                statusLabel.setText("Selected (" + row + "," + col + "). Click destination.");
                refreshBoard();
            }
        } else {
            int fromRow = selectedRow, fromCol = selectedCol;
            int[] move = {fromRow, fromCol, row, col};
            if (game.applyMove(move)) {
                hasSelected = false;
                statusLabel.setText("");
                boolean canJump = safeCanJumpAgain(row, col);
                if (isOnlineGame) {
                    sendMove(fromRow, fromCol, row, col, !canJump);
                    if (!canJump) { isMyTurn = false; updateInputState(); }
                }
                if (canJump) {
                    awaitingChainJump = true;
                    selectedRow = row;
                    selectedCol = col;
                    statusLabel.setText("Chain jump available!");
                    refreshBoard();
                } else {
                    refreshBoard();
                    if (game.checkAndMarkWinner()) {
                        showResult(game.getWinner() + " wins!");
                        return;
                    }
                    game.changePlayer();
                    updateTurnLabel();
                }
            } else {
                if (isCurrentPlayerPiece(piece, currentColor)) {
                    selectedRow = row;
                    selectedCol = col;
                    statusLabel.setText("Selected (" + row + "," + col + "). Click destination.");
                } else {
                    hasSelected = false;
                    statusLabel.setText("Invalid move.");
                }
                refreshBoard();
            }
        }
    }

    private void handleOpponentMove(int fromRow, int fromCol, int toRow, int toCol, boolean done) {
        if (game.isGameOver()) return;
        int[] move = {fromRow, fromCol, toRow, toCol};
        if (!game.applyMove(move)) return;

        refreshBoard();
        if (game.checkAndMarkWinner()) {
            showResult(game.getWinner() + " wins!");
            return;
        }
        if (done) {
            game.changePlayer();
            isMyTurn = true;
            updateInputState();
            updateTurnLabel();
        }
    }

    private void sendMove(int fromRow, int fromCol, int toRow, int toCol, boolean done) {
        String moveData = fromRow + "," + fromCol + "," + toRow + "," + toCol + "," + done;
        screenManager.getClientHandler().sendMessage(
            Protocol.GAME_MOVE + Protocol.DELIMITER + lobbyId + Protocol.DELIMITER + moveData);
    }

    private void updateInputState() {
        boardGrid.setDisable(isOnlineGame && !isMyTurn);
    }

    private boolean isCurrentPlayerPiece(int piece, int currentColor) {
        if (currentColor == Checkerboard.BLACK) {
            return piece == Checkerboard.BLACK || piece == Checkerboard.BLACK_KING;
        } else {
            return piece == Checkerboard.RED || piece == Checkerboard.RED_KING;
        }
    }

    private boolean safeCanJumpAgain(int row, int col) {
        try {
            return game.getCheckerboard().canJumpAgain(row, col);
        } catch (ArrayIndexOutOfBoundsException e) {
            return false;
        }
    }

    private void updateTurnLabel() {
        String colorName = game.getCurrentPlayerColor() == Checkerboard.BLACK ? "(Black)" : "(Red)";
        turnLabel.setText(game.getCurrentPlayer().getUsername() + "'s turn " + colorName);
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
