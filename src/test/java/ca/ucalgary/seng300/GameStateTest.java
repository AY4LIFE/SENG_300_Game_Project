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
     *
     */
    @Test
    void getPhase(){
        // Test all the game phases and see if getPhase returns the correct phase
        // -> Tests depend on # of phases
        // Also think of extreme cases that you will need to test, so total test may be >= #phases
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
    void setPhase(){ //Fill in tests later
        //gameState.setPhase(GamePhase.COMPLETED);
        //assertEquals(GamePhase.COMPLETED, gameState.getPhase());
    }

    @Test
    void getBoardData(){ //Fill in tests later
        // T
    }

    @Test
    void setBoardData(){ //Fill in tests later
        // T
    }


    @Test
    void setWinner(){ //Fill in tests later
        // Again maybe only two cases
        // 1) it recognizes the correct winner
        // 2) Rejects the false winner
    }


    @Test
    void getWinner(){ //Fill in tests later
        // Just makes sure that it matches the output of setWinner
    }

    @Test
    void isGameOver(){ //Fill in tests later
        // Maybe one test -> To test if it correctly recognizes that the game is over
        // -> How would this pass, since we're in the infancy of the project
    }

    @Test
    void setGameOver(){ //Fill in tests later
        // 2 cases:
        // 1) should match the phase in gameOver
        // 2) should NOT match the phase in gameOver
        // -> if it's a list of phases, you can remove the state of gameOver and randomize the rest
        // -> Only if I am reading the functionality correct, however, if the randomize idea is too taxing, just do it direct
    }

    @Test
    void serialize(){ //Fill in tests later
        // Research and understand what this does, because it apparently leads to the server
        // -> which you would be testing so make sure you understand
    }


    @Test
    void deserialize(){ //Fill in tests later
        // Research and understand what this does, because it apparently leads to the server
        // -> which you would be testing so make sure you understand
    }


}
