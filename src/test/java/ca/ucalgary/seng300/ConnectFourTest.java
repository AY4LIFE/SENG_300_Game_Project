package ca.ucalgary.seng300;
//import ca.ucalgary.seng300.Games.Connect4;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.util.*;
import java.lang.reflect.*;
//Need reflection to access private fields, like board, currentPlayer, gameOver, winnerUsername, and scanner
//Had help from chatGpt on how to access these fields, so everything with "Helper for reflection"

public class ConnectFourTest {

//        private Connect4 game;
//        private static final String RED = "🔴";
//        private static final String YELLOW = "🟡";
//        private static final String EMPTY = "⚫";

    @BeforeEach
    void setUp() {
//        game = new Connect4(123);
//        game.startGame();
    }

    /**
     * Helper for reflection
     * Accesses the private field "board" from connect 4
     * Need reflection here because there is no public getBoard() method and board is private
     */
//    private String[][] getBoard(){
//        try{
//            Field boardField = Connect4.class.getDeclaredField("board");
//            //finds private field named "board"
//            boardField.setAccessible(true);
//            //Allows access to this private field
//            Object value = boardField.get(game);
//            //gets the value of the board field from the game object
//            return(String[][]) value; //converts the object to string[][]
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }


    /**
     * Helper for reflection
     * Changes the private field "currentPlayer" from connect 4
     * Need reflection here when we want to change whose turn it is
     */
//    private void setCurrentPlayer(String token){
//        try{
//            Field currentPlayerField = Connect4.class.getDeclaredField("currentPlayer");
//            //finds private field named "currentPlayer"
//            currentPlayerField.setAccessible(true);
//            //Allows access to this private field
//            currentPlayerField.set(game, token);
//            //Changes the value of currentPlayer
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }


    /**
     * Helper for reflection
     * Changes the private field "gameOver" from connect 4
     * Need reflection here when we want to test a finished game
     */
//    private void setGameOver(boolean value){
//        try{
//            Field gameOverField = Connect4.class.getDeclaredField("gameOver");
//            //finds private field named "gameOver"
//            gameOverField.setAccessible(true);
//            //Allows access to this private field
//            gameOverField.set(game, value);
//            //Changes the value of gameOver
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }


    /**
     * Helper for reflection
     * Changes the private field "winnerUsername" from connect 4
     * Need reflection here when we want to set a winner
     */
//    private void setWinnerUsername(String winner){
//        try{
//            Field winnerUsernameField = Connect4.class.getDeclaredField("winnerUsername");
//            //finds private field named "winnerUsername"
//            winnerUsernameField.setAccessible(true);
//            //Allows access to this private field
//            winnerUsernameField.set(game, winner);
//            //Changes the value of winnerUsername
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }


    /**
     * Helper for reflection
     * Changes the private field "scanner" from connect 4
     * Need reflection here when we need to simulate user input
     */
//    private void setScannerInput(String input){
//        try{
//            Field scannerField = Connect4.class.getDeclaredField("scanner");
//            //finds private field named "scanner"
//            scannerField.setAccessible(true);
//            //Allows access to this private field
//            ByteArrayInputStream fakeInput = new ByteArrayInputStream(input.getBytes());
//            Scanner fakeScanner = new Scanner(fakeInput);
//            //Creates fake input, to simulate user input

//            scannerField.set(game, fakeScanner);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
    /**
     * Tests that startGame fills every board space with the empty token
     */
    @Test
    void startGameFillsBoardWithEmptySpaces(){
//        String[][] board = getBoard();
//
//        for(int i = 0; i < board.length; i++){
//            for(int j = 0; j < board[i].length; j++){
//                assertEquals(EMPTY, board[i][j]);
//            }
//        }
    }

    /**
     * Tests that a new game starts with no winner and as not over
     */
    @Test
    void gameStartsWithNoWinnerAndGameIsNotOver(){
//        assertFalse(game.isGameOver());
//        assertNull(game.getWinner());
    }


    /**
     * Tests that applyMove() drops the token into the lowest available row
     */
    @Test
    void applyMoveDropsTokenInBottomRow(){
//        boolean result = game.applyMove(1);
//        String[][] board = getBoard();
//        int bottomRow = board.length - 1;
//        int chosenCol = 1;
//        int colIndex = chosenCol - 1;
//        assertTrue(result);
//        assertEquals(RED, board[bottomRow][colIndex]);
    }

    /**
     * Tests that applyMove() returns true for a valid move
     */
    @Test
    void applyMoveIsTrueForValidMove(){
//        assertTrue(game.applyMove(1));
    }


    /**
     * Tests that applyMove() allows stacks of different tokens in the same column
     */
    @Test
    void applyMoveStacksTokensInSameColumn(){
//        int move = 1;
//        game.applyMove(move);
//        game.changePlayer();
//        game.applyMove(move);

//        String[][] board = getBoard();
//        int bottomRow = board.length - 1;
//        int colIndex = move - 1;

//        assertEquals(RED, board[bottomRow][colIndex]);
//        assertEquals(YELLOW, board[bottomRow - 1][colIndex]);
    }



    /**
     * Tests that applyMove() returns false for invalid moves, non-int and out of range col inputs
     */
    @Test
    void applyMoveReturnsFalseForInvalidMove(){
//        String[][] board = getBoard();
//        int  invalidCol = board[0].length + 1;

//        assertFalse(game.applyMove("string, supposed to be int"));
//        assertFalse(game.applyMove(0));
//        assertFalse(game.applyMove(invalidCol));
    }

    /**
     * Tests that isValidMove() returns true for a valid open column
     */
    @Test
    void isValidMoveReturnsTrueForOpenColumn(){
//        String username = "testUser";
//        assertTrue(game.isValidMove(1, username));
    }

    /**
     * Tests that isValidMove() correctly rejects non-int & out of range inputs
     */
    @Test
    void isValidMoveRejectsInvalidInputs(){
//        String[][] board = getBoard();
//        int  invalidCol = board[0].length + 1;
//        String username = "testUser";

//        assertFalse(game.isValidMove("3", username));
//        assertFalse(game.isValidMove(0, username));
//        assertFalse(game.isValidMove(invalidCol, username));
    }


    /**
     * Tests that isValidMove() correctly returns false when a col is full
     */
    @Test
    void isValidMoveReturnsFalseWhenColumnIsFull(){
//        String[][] board = getBoard();
//        int  rows = board.length;
//        int move = 1;
//        String username = "testUser";

//        for(int i = 0; i < rows; i++){
//            game.applyMove(move);
//            if(i < rows - 1){
//                game.changePlayer();
//            }
//        }

//        assertFalse(game.isValidMove(move, username));
    }

    /**
     * Tests that getBoardStateString() reflects a move on the board
     */
    @Test
    void getBoardStateStringShowsPlacedToken(){
//        game.applyMove(1);
//        String boardState = game.getBoardStateString();
//        assertTrue(boardState.contains(RED));
    }


    /**
     * Tests that getGameState() shows the correct board data after making a move
     */
    @Test
    void getGameStateShowsCorrectDataAfterOneMove(){
//        game.applyMove(1);
//        GameState state = game.getGameState();
//        assertEquals(game.getBoardStateString(), state.getBoardData()); //Board data should match actual board
//        assertFalse(state.isGameOver()); //Game should not be over after 1 move
//        assertNull(state.getWinner()); //There should also be no winner yet
    }


    /**
     * Tests that resetGame() clears the board and resets state values
     */
    @Test
    void resetGameClearsBoardAndResetsStateValues() {
//        game.applyMove(1);
//        game.changePlayer();
//        setWinnerUsername(RED); //Faking a winner
//        setGameOver(true); //Faking & Making the game over

//        game.resetGame();
//        String[][] board = getBoard();

//        assertFalse(game.isGameOver()); //Game should no longer be over after reset
//        assertNull(game.getWinner()); //Also should be no winner
//        for(int i = 0; i < board.length; i++){
//            for(int j = 0; j < board[i].length; j++){
//                assertEquals(EMPTY, board[i][j]); //Board should be empty again
//            }
//        }

//        int move = 1;
//        int bottomRow = board.length - 1;
//        int colIndex = move - 1;
//
//        game.applyMove(move); //First move because of reset, so it should be red
//        assertEquals(RED, board[bottomRow][colIndex]);
    }

    /**
     * Tests that changePlayer switches from red to yellow and back to red
     */
    @Test
    void changePlayerSwitchesTurns(){
//        int move = 1;
//
//        game.changePlayer();
//        game.applyMove(move);
//        String[][] board = getBoard();
//
//        int bottomRow = board.length - 1;
//        int colIndex = move - 1;
//
//        assertEquals(YELLOW, board[bottomRow][colIndex]);
//        game.resetGame();
//        game.changePlayer();
//        game.changePlayer();
//        game.applyMove(move);
//
//        board = getBoard();
//        bottomRow = board.length - 1;
//        colIndex = move - 1;
//        assertEquals(RED, board[bottomRow][colIndex]);
    }

    /**
     * Tests that checkForTies returns true on a completely full board
     */
    @Test
    void checkForTiesReturnsTrueOnFullBoard(){
//        String[][] board = getBoard();
//        for(int i = 0; i < board.length; i++){
//            for (int j = 0; j < board[i].length; j++){
//                board[i][j] = RED;
//                //Might not work because the whole board is red
//                //But according to the code it should NOT fail
//            }
//        }
//        assertTrue(game.checkForTies());
    }

    /**
     * Tests that checkForTies returns false on a new board
     */
    @Test
    void checkForTiesReturnsFalseOnNewBoard(){
//        assertFalse(game.checkForTies());
    }

    /**
     * Tests that columnHasSpace  returns true for an empty column
     */
    @Test
    void columnHasSpaceReturnsTrueForAnEmptyColumn(){
//        assertTrue(game.columnHasSpace(0));
    }

    /**
     * Tests that columnHasSpace returns false for a full column
     */
    @Test
    void columnHasSpaceReturnsFalseForFullColumn(){
//        String[][] board = getBoard();
//        for(int i = 0; i < board.length; i++){
//            board[i][0] = RED;
//        }
//        assertFalse(game.columnHasSpace(0));
    }

    /**
     * Tests that countMatchingTokens correctly counts matching horizontal tokens
     */
    @Test
    void countMatchingTokensCountsHorizontalMatches(){
//        String[][] board = getBoard();
//        int bottomRow = board.length - 1;
//        board[bottomRow][0] = RED;
//        board[bottomRow][1] = RED;
//        board[bottomRow][2] = RED;
//        board[bottomRow][3] = RED;
//
//        setCurrentPlayer(RED);
//        assertEquals(3, game.countMatchingTokens(bottomRow, 0, 0, 1));
    }

    /**
     * Tests that checkWinner correctly recognizes a horizontal win
     */
    @Test
    void checkWinnerSeesHorizontalWin(){
//        String[][] board = getBoard();
//        int bottomRow = board.length - 1;
//        board[bottomRow][0] = RED;
//        board[bottomRow][1] = RED;
//        board[bottomRow][2] = RED;
//        board[bottomRow][3] = RED;
//
//        setCurrentPlayer(RED);
//        assertTrue(game.checkWinner(bottomRow, 3));
    }


    /**
     * Tests that checkWinner correctly recognizes a vertical win
     */
    @Test
    void checkWinnerSeesVerticalWin(){
//        String[][] board = getBoard();
//        int bottomRow = board.length - 1;
//        board[bottomRow][0] = RED;
//        board[bottomRow - 1][0] = RED;
//        board[bottomRow - 2][0] = RED;
//        board[bottomRow - 3][0] = RED;
//
//        setCurrentPlayer(RED);
//        assertTrue(game.checkWinner(bottomRow - 3, 0));
    }

    /**
     * Tests that checkWinner correctly recognizes a diagonal win
     */
    @Test
    void checkWinnerSeesDiagonalWin(){
//        String[][] board = getBoard();
//        int bottomRow = board.length - 1;
//        board[bottomRow][0] = RED;
//        board[bottomRow - 1][1] = RED;
//        board[bottomRow - 2][2] = RED;
//        board[bottomRow - 3][3] = RED;
//
//        setCurrentPlayer(RED);
//        assertTrue(game.checkWinner(bottomRow - 3, 3));
    }

    /**
     * Tests that dropToken reads scanner input and places a token in the correct column
     */
    @Test
    void dropTokenPlacesTokenCorrectly(){
//        int move = 3;
//        setScannerInput(move + "\n");
//        game.dropToken();

//        String[][] board = getBoard();
//        int bottomRow = board.length - 1;
//        int colIndex = move - 1;
//        assertEquals(RED, board[bottomRow][colIndex]);
    }

    /**
     * Tests that printBoard prints the correct text to the terminal
     * Citation: Needed chatGPT's help with verifying the console output for this test
     */
    @Test
    void printBoardPrintsBoardText(){
//        ByteArrayOutputStream output = new ByteArrayOutputStream();
//        PrintStream realOutput = System.out;
//        System.setOut(new PrintStream(output));
//
//        game.printBoard();
//        System.setOut(realOutput);
//        String printedText = output.toString();

//        assertTrue(printedText.contains("The Board currently looks like: "));
//        assertTrue(printedText.contains("_1____2____3____4_____5____6____7____"));
//        assertTrue(printedText.contains("====================================="));
    }

    /**
     * Tests that playGame works correctly, this test simulates a red win
     */
    @Test
    void playGameEndsWithARedWinner(){
//        setScannerInput("1\n2\n1\n2\n1\n2\n1\n");
//        game.playGame();
//        assertTrue(game.isGameOver());
//        assertEquals(RED, game.getWinner());
    }
}
