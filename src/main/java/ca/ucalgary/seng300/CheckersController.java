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
// UI side is done — integration team links the game logic to the TODO sections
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

}
