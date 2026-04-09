package ca.ucalgary.seng300;

import ca.ucalgary.seng300.Games.Checkerboard;
import ca.ucalgary.seng300.Games.Checkers;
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
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

import java.io.IOException;
import java.util.Optional;

public class CheckersController extends BaseController {

    @FXML
    private BorderPane gameBorderPane;
    @FXML
    private Label turnLabel;
    @FXML
    private Label statusLabel;
    @FXML
    private GridPane boardGrid;
    @FXML
    private Button backButton;
    @FXML
    private VBox gameChatHost;

    private LobbyChatPanelController gameChatController;
    private int lobbyId = -1;

    private Checkers game;
    private static final int CELL_SIZE = 70;

    private int selectedRow = -1;
    private int selectedCol = -1;
    private boolean hasSelected = false;
    private boolean awaitingChainJump = false;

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

    @Override
    public void onNavigatedTo(Object data) {
        lobbyId = -1;
        if (gameChatController != null) {
            gameChatController.stop();
        }
        if (gameChatHost != null) {
            gameChatHost.setVisible(false);
        }

        Player playerTwo = new Player();
        if (data instanceof GameLaunchData g) {
            lobbyId = g.lobbyId;
            playerTwo.setUsername(g.opponentUsername);
            if (backButton != null) {
                backButton.setText("Forfeit");
            }
            if (gameChatHost != null) {
                gameChatHost.setVisible(true);
                if (gameChatController != null && screenManager != null) {
                    gameChatController.attach(screenManager, screenManager.getCurrentPlayer(), lobbyId);
                }
            }
        } else {
            playerTwo.setUsername("Player 2");
            if (backButton != null) {
                backButton.setText("← Back");
            }
        }

        game = new Checkers(0, player, playerTwo);
        selectedRow = -1;
        selectedCol = -1;
        hasSelected = false;
        awaitingChainJump = false;
        refreshBoard();
        updateTurnLabel();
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
        if (game.isGameOver()) {
            return;
        }

        int[][] board = game.getCheckerboard().getBoard();
        int piece = board[row][col];
        int currentColor = game.getCurrentPlayerColor();

        if (awaitingChainJump) {
            int[] move = {selectedRow, selectedCol, row, col};
            if (game.applyMove(move)) {
                boolean canJump = safeCanJumpAgain(row, col);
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
            int[] move = {selectedRow, selectedCol, row, col};
            if (game.applyMove(move)) {
                hasSelected = false;
                statusLabel.setText("");
                boolean canJump = safeCanJumpAgain(row, col);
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
        if (gameChatController != null) {
            gameChatController.stop();
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
        screenManager.switchTo("Homepage");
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
