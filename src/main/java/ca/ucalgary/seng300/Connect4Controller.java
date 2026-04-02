package ca.ucalgary.seng300;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.event.ActionEvent;

// Controller for the Connect 4 board screen
public class Connect4Controller extends BaseController {

    // The turn indicator label at the top of the screen
    @FXML private Label turnLabel;

    // The invalid move indicator label — shown in the bottom left when a move is not allowed
    @FXML private Label invalidMoveLabel;

    // The board grid
    @FXML private GridPane boardGrid;

    // All 42 circles on the board — named by row and column e.g. c23 = row 2 column 3
    @FXML private Circle c00, c01, c02, c03, c04, c05, c06;
    @FXML private Circle c10, c11, c12, c13, c14, c15, c16;
    @FXML private Circle c20, c21, c22, c23, c24, c25, c26;
    @FXML private Circle c30, c31, c32, c33, c34, c35, c36;
    @FXML private Circle c40, c41, c42, c43, c44, c45, c46;
    @FXML private Circle c50, c51, c52, c53, c54, c55, c56;

    // Stores all circles in a 2D array so they can be accessed by row and column index
    private Circle[][] board;

    // Called automatically by JavaFX when the screen finishes loading
    @Override
    public void initialize() {
        // Build the 2D array so circles can be accessed by board[row][col]
        board = new Circle[][] {
                { c00, c01, c02, c03, c04, c05, c06 },
                { c10, c11, c12, c13, c14, c15, c16 },
                { c20, c21, c22, c23, c24, c25, c26 },
                { c30, c31, c32, c33, c34, c35, c36 },
                { c40, c41, c42, c43, c44, c45, c46 },
                { c50, c51, c52, c53, c54, c55, c56 }
        };
    }

    // Called by ScreenManager every time this screen becomes active
    @Override
    public void onNavigatedTo(Object data) {
        // Reset the board to empty every time the screen opens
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

    // Resets all circles back to empty and clears the invalid move label
    // Called at the start of each game
    private void resetBoard() {
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                board[row][col].setFill(Color.web("#1a1a1a"));
            }
        }
        // Reset turn label back to Player 1
        turnLabel.setText("Player 1's Turn");

        // Hide the invalid move label
        invalidMoveLabel.setVisible(false);
    }

    // Called when any column button is clicked
    // Reads the column number from the button's userData
    @FXML
    private void onColumnClicked(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        int column = Integer.parseInt(clickedButton.getUserData().toString());

        // TODO integration team: check it's the player's turn before sending the move
        // TurnManager turnManager = ...
        // if (!turnManager.isPlayerTurn(screenManager.getCurrentPlayer().getUsername())) {
        //     showInvalidMove("It is not your turn.");
        //     return;
        // }

        // TODO integration team: send the move to the server via ClientHandler
        // screenManager.getClientHandler().sendMessage(
        //     "MAKE_MOVE" + Protocol.DELIMITER + column
        // );

        // Temporary visual for testing — drops a red piece in the clicked column
        dropPiece(column, Color.RED);
    }

    // Drops a piece into the lowest empty row in the given column
    // Integration team replaces this with the real board state received from the server
    private void dropPiece(int column, Color color) {
        // Start from the bottom row and work upward to find the first empty cell
        for (int row = 5; row >= 0; row--) {
            if (board[row][column].getFill().equals(Color.web("#1a1a1a"))) {
                board[row][column].setFill(color);
                return;
            }
        }
        // If no empty cell is found the column is full
        showInvalidMove("Column is full. Pick another one.");
    }

    // Updates a specific cell on the board
    // Integration team calls this after each move comes back from the server
    // player 1 = red, player 2 = blue
    public void updateCell(int row, int col, int player) {
        if (player == 1) {
            board[row][col].setFill(Color.RED);
        } else if (player == 2) {
            board[row][col].setFill(Color.BLUE);
        }
    }

    // Updates the turn label — integration team calls this using TurnManager.getCurrentPlayer()
    // e.g. setTurnLabel(turnManager.getCurrentPlayer())
    public void setTurnLabel(String username) {
        turnLabel.setText(username + "'s Turn");
    }

    // Shows the invalid move indicator in the bottom left for 2 seconds then hides it
    // Integration team can also call this directly when the server rejects a move
    public void showInvalidMove(String reason) {
        invalidMoveLabel.setText("INVALID MOVE: " + reason);
        invalidMoveLabel.setVisible(true);

        // Hide it after 2 seconds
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
        // TODO integration team: send game over message to server
        // screenManager.getClientHandler().sendMessage(Protocol.DISCONNECT);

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