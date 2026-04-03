package ca.ucalgary.seng300;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;

// Controller for the Checkers board screen
public class CheckersController extends BaseController {

    // Turn indicator label
    @FXML private Label turnLabel;

    // Invalid move indicator label — shown in the bottom left
    @FXML private Label invalidMoveLabel;

    // Captured piece counters
    @FXML private Label player1CapturedLabel;
    @FXML private Label player2CapturedLabel;

    // The board grid
    @FXML private GridPane boardGrid;

    // All 64 squares on the board — named by row and column e.g. s23 = row 2 col 3
    @FXML private StackPane s00, s01, s02, s03, s04, s05, s06, s07;
    @FXML private StackPane s10, s11, s12, s13, s14, s15, s16, s17;
    @FXML private StackPane s20, s21, s22, s23, s24, s25, s26, s27;
    @FXML private StackPane s30, s31, s32, s33, s34, s35, s36, s37;
    @FXML private StackPane s40, s41, s42, s43, s44, s45, s46, s47;
    @FXML private StackPane s50, s51, s52, s53, s54, s55, s56, s57;
    @FXML private StackPane s60, s61, s62, s63, s64, s65, s66, s67;
    @FXML private StackPane s70, s71, s72, s73, s74, s75, s76, s77;

    // 2D array of all squares for easy access by row and column
    private StackPane[][] squares;

    // Tracks which square is currently selected — null means nothing is selected
    private StackPane selectedSquare = null;
    private int selectedRow = -1;
    private int selectedCol = -1;

    // Captured piece counts
    private int player1Captured = 0;
    private int player2Captured = 0;

    // Called automatically by JavaFX when the screen finishes loading
    @Override
    public void initialize() {
        // Build the 2D array so squares can be accessed by squares[row][col]
        squares = new StackPane[][] {
                { s00, s01, s02, s03, s04, s05, s06, s07 },
                { s10, s11, s12, s13, s14, s15, s16, s17 },
                { s20, s21, s22, s23, s24, s25, s26, s27 },
                { s30, s31, s32, s33, s34, s35, s36, s37 },
                { s40, s41, s42, s43, s44, s45, s46, s47 },
                { s50, s51, s52, s53, s54, s55, s56, s57 },
                { s60, s61, s62, s63, s64, s65, s66, s67 },
                { s70, s71, s72, s73, s74, s75, s76, s77 }
        };
    }

    // Called by ScreenManager every time this screen becomes active
    @Override
    public void onNavigatedTo(Object data) {
        resetBoard();

        // TODO integration team: receive GameState from server and render the board
        // GameState gameState = (GameState) data;
        // if (gameState != null && gameState.getBoardData() != null) {
        //     renderBoard(gameState.getBoardData());
        // }

        // TODO integration team: show whose turn it is using TurnManager
        // TurnManager turnManager = (TurnManager) data;
        // setTurnLabel(turnManager.getCurrentPlayer());
    }

    // Resets the board back to the starting position
    private void resetBoard() {
        // Clear selection
        selectedSquare = null;
        selectedRow = -1;
        selectedCol = -1;

        // Reset captured counts
        player1Captured = 0;
        player2Captured = 0;
        player1CapturedLabel.setText("0");
        player2CapturedLabel.setText("0");

        // Reset turn label
        turnLabel.setText("Player 1's Turn");

        // Hide invalid move label
        invalidMoveLabel.setVisible(false);

        // Clear all highlights
        clearHighlights();
    }

    // Called when any square is clicked
    @FXML
    private void onSquareClicked(MouseEvent event) {
        StackPane clicked = (StackPane) event.getSource();

        // Figure out which row and col was clicked
        int[] pos = getSquarePosition(clicked);
        int row = pos[0];
        int col = pos[1];

        // If nothing is selected yet — try to select this square
        if (selectedSquare == null) {
            if (hasPiece(clicked)) {
                // Select this piece and highlight it
                selectedSquare = clicked;
                selectedRow = row;
                selectedCol = col;
                highlightSquare(clicked);
            } else {
                showInvalidMove("Select one of your pieces first.");
            }
            return;
        }

        // Clicked the same square — deselect it
        if (clicked == selectedSquare) {
            clearHighlights();
            selectedSquare = null;
            selectedRow = -1;
            selectedCol = -1;
            return;
        }

        // Basic move validation — only allow diagonal moves
        // Integration team replaces this with the full Rules/Validation team's applyMove() check
        int rowDiff = Math.abs(row - selectedRow);
        int colDiff = Math.abs(col - selectedCol);

        if (rowDiff == 0 || colDiff == 0) {
            // Sideways or straight up/down — not a valid checkers move
            showInvalidMove("Pieces can only move diagonally.");
            clearHighlights();
            selectedSquare = null;
            selectedRow = -1;
            selectedCol = -1;
            return;
        }

        if (rowDiff != colDiff) {
            // Not a clean diagonal
            showInvalidMove("That is not a valid move.");
            clearHighlights();
            selectedSquare = null;
            selectedRow = -1;
            selectedCol = -1;
            return;
        }

        // TODO integration team: replace the above basic check with the full Rules/Validation applyMove()
        // boolean valid = checkersGame.applyMove(new int[]{selectedRow, selectedCol, row, col});
        // if (!valid) {
        //     showInvalidMove("That is not a valid move.");
        //     clearHighlights();
        //     selectedSquare = null;
        //     return;
        // }

        // TODO integration team: send the move to the server via ClientHandler
        // screenManager.getClientHandler().sendMessage(
        //     "MAKE_MOVE" + Protocol.DELIMITER + selectedRow + Protocol.DELIMITER
        //     + selectedCol + Protocol.DELIMITER + row + Protocol.DELIMITER + col
        // );

        // Temporary local move for testing — moves the piece visually
        movePiece(selectedRow, selectedCol, row, col);
        clearHighlights();
        selectedSquare = null;
        selectedRow = -1;
        selectedCol = -1;
    }

    // Moves a piece from one square to another visually
    // Hides the piece if it lands on a white square
    // Integration team replaces this with real board state from the server
    private void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        StackPane from = squares[fromRow][fromCol];
        StackPane to = squares[toRow][toCol];

        // Get the piece from the source square
        Circle piece = getPiece(from);
        if (piece == null) return;

        // Check destination is empty
        if (hasPiece(to)) {
            showInvalidMove("That square is already occupied.");
            return;
        }

        // Move the piece — remove from source, add to destination
        Color pieceColor = (Color) piece.getFill();
        from.getChildren().removeIf(node -> node instanceof Circle);
        Circle newPiece = new Circle(24, pieceColor);

        // Hide the piece if it lands on a white square
        if (isWhiteSquare(toRow, toCol)) {
            newPiece.setVisible(false);
        }

        to.getChildren().add(newPiece);
    }

    // Returns true if the square at this position is a white square
    // White squares are where row + col is even on this board layout
    private boolean isWhiteSquare(int row, int col) {
        return (row + col) % 2 == 0;
    }

    // Highlights a selected square with a pink border
    private void highlightSquare(StackPane square) {
        square.setStyle("-fx-border-color: #ff7aa8; -fx-border-width: 3;");
    }

    // Clears all square highlights
    private void clearHighlights() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                squares[row][col].setStyle("");
            }
        }
    }

    // Returns the row and column of a given square
    private int[] getSquarePosition(StackPane square) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (squares[row][col] == square) {
                    return new int[]{row, col};
                }
            }
        }
        return new int[]{-1, -1};
    }

    // Returns true if a square has a visible piece on it
    private boolean hasPiece(StackPane square) {
        return square.getChildren().stream()
                .anyMatch(node -> node instanceof Circle && node.isVisible());
    }

    // Returns the visible Circle piece on a square, or null if empty
    private Circle getPiece(StackPane square) {
        return (Circle) square.getChildren().stream()
                .filter(node -> node instanceof Circle && node.isVisible())
                .findFirst()
                .orElse(null);
    }

    // Updates the turn label — integration team calls this using TurnManager.getCurrentPlayer()
    // e.g. setTurnLabel(turnManager.getCurrentPlayer())
    public void setTurnLabel(String username) {
        turnLabel.setText(username + "'s Turn");
    }

    // Updates the captured piece count for a player
    // Integration team calls this when a piece is captured
    // player is 1 or 2
    public void updateCaptured(int player) {
        if (player == 1) {
            player1Captured++;
            player1CapturedLabel.setText(String.valueOf(player1Captured));
        } else if (player == 2) {
            player2Captured++;
            player2CapturedLabel.setText(String.valueOf(player2Captured));
        }
    }

    // Shows the invalid move indicator in the bottom left for 2 seconds
    public void showInvalidMove(String reason) {
        invalidMoveLabel.setText("⚠ " + reason);
        invalidMoveLabel.setVisible(true);

        new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            javafx.application.Platform.runLater(() -> invalidMoveLabel.setVisible(false));
        }).start();
    }

    // Called when the game ends — integration team passes in GameState.getWinner()
    // e.g. onGameOver(gameState.getWinner())
    public void onGameOver(String winnerUsername) {
        // TODO integration team: update local player stats using Player.updateStats()
        // Player currentPlayer = screenManager.getCurrentPlayer();
        // boolean won = winnerUsername.equals(currentPlayer.getUsername());
        // currentPlayer.updateStats(won);

        screenManager.showInfoAlert("Game Over", winnerUsername + " wins!");
    }

    // Exit button — goes back to the homepage
    @FXML
    private void onExitClicked(ActionEvent event) {
        screenManager.switchTo("Homepage");
    }

}