package ca.ucalgary.seng300;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameStateTest {

    //private GameState gameState;

    /**
     * Sets up the gameState before each test
     * A new game created with lobbyID = 123
     */
    @BeforeEach
    void setUp(){
        //gameState = new GameState(123);
    }

    /**
     * Tests the initial values
     */
    @Test
    void setDefaultValues(){
        //assertEquals(GamePhase.WAITING, gameState.getPhase()); //Game should start in this phase
        //assertNull(gameState.getBoardData()); //No board data initially
        //assertNull(gameState.getWinner()); //No winner at the start
        //assertFalse(gameState.isGameOver()); //Game should not be over initially
    }


    /**
     * Tests that getPhase returns the current phase
     */
    @Test
    void getPhaseReturnsCurrentPhase(){
        //assertEquals(GamePhase.WAITING, gameState.getPhase());
    }

    /**
     * Tests that setPhase correctly updates the phase
     */
    @Test
    void setPhaseChangesPhase(){
        //gameState.setPhase(GamePhase.COMPLETED);
        //assertEquals(GamePhase.COMPLETED, gameState.getPhase());
    }

    /**
     * Tests that setPhase allows Null values
     */
    @Test
    void setPhaseNull(){
        //gameState.setPhase(null);
        //assertNull(gameState.getPhase());
    }


    /**
     * Tests that setBoardData stores data correctly
     */
    @Test
    void setBoardDataStoresData(){
        //gameState.setBoardData("board state");
        //assertEquals("board state", gameState.getBoardData());
    }

    /**
     * Tests that setBoardData Allows Null values
     */
    @Test
    void setBoardDataAllowsNull(){
        //gameState.setBoardData(null);
        //assertNull(gameState.getBoardData());
    }


    /**
     * Tests that setWinner sets winner and ends the game
     */
    @Test
    void setWinnerAndEndGame(){
        //gameState.setWinner("Alice");
        //assertEquals("Alice", gameState.getWinner());
        //assertTrue(gameState.isGameOver());
        //assertEquals(GamePhase.COMPLETED, gameState.getPhase());
    }

    /**
     * Tests that setting winner to null does not end the game
     * Because the game should only end when a winner is declared
     */
    @Test
    void setWinnerNull(){
        //gameState.setWinner(null);
        //assertNull(gameState.getWinner());
        //assertFalse(gameState.isGameOver());
        //asserNotEquals(GamePhase.COMPLETED, gameState.getPhase());
    }



    /**
     *
     */
    @Test
    void getWinner(){
        // Just makes sure that it matches the output of setWinner
    }

    /**
     *
     */
    @Test
    void isGameOver(){
        // Maybe one test -> To test if it correctly recognizes that the game is over
        // -> How would this pass, since we're in the infancy of the project
    }

    /**
     *
     */
    @Test
    void setGameOver(){
        // 2 cases:
        // 1) should match the phase in gameOver
        // 2) should NOT match the phase in gameOver
        // -> if it's a list of phases, you can remove the state of gameOver and randomize the rest
        // -> Only if I am reading the functionality correct, however, if the randomize idea is too taxing, just do it direct
    }

    /**
     *
     */
    @Test
    void serialize(){
        // Research and understand what this does, because it apparently leads to the server
        // -> which you would be testing so make sure you understand
    }

    /**
     *
     */
    @Test
    void deserialize(){
        // Research and understand what this does, because it apparently leads to the server
        // -> which you would be testing so make sure you understand
    }


}
