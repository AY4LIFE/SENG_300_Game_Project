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

    // Resets all circles back to empty — called at the start of each game
    private void resetBoard() {
        for (int row = 0; row < 6; row++) {
            for (int col = 0; col < 7; col++) {
                board[row][col].setFill(Color.web("#1a1a1a"));
            }
        }
        // Reset turn label back to Player 1
        turnLabel.setText("Player 1's Turn");
    }

}