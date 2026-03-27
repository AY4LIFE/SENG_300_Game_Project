package ca.ucalgary.seng300;
//import ca.ucalgary.seng300.Games.Connect4;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.util.*;
import java.lang.reflect.*;
//Need reflection to access private fields, like board, currentPlayer, gameOver, winnerUsername, and scanner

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
//        assertFalse(game.isGameOver);
//        assertNull(game.getWinner());
    }
}


