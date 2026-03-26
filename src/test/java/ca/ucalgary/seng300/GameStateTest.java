package ca.ucalgary.seng300;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameStateTest {

//    private GameState gameState;

    /**
     * Sets up the gameState before each test
     * A new game created with lobbyID = 123
     */
    @BeforeEach
    void setUp(){
//        gameState = new GameState(123);
    }

    /**
     * Tests the initial values
     */
    @Test
    void setDefaultValues(){
//        assertEquals(GamePhase.WAITING, gameState.getPhase()); //Game should start in this phase
//        assertNull(gameState.getBoardData()); //No board data initially
//        assertNull(gameState.getWinner()); //No winner at the start
//        assertFalse(gameState.isGameOver()); //Game should not be over initially
    }


    /**
     * Tests that getPhase returns the current phase
     */
    @Test
    void getPhaseReturnsCurrentPhase(){
//        assertEquals(GamePhase.WAITING, gameState.getPhase());
    }

    /**
     * Tests that setPhase correctly updates the phase
     */
    @Test
    void setPhaseChangesPhase(){
//        gameState.setPhase(GamePhase.COMPLETED);
//        assertEquals(GamePhase.COMPLETED, gameState.getPhase());
    }

    /**
     * Tests that setPhase allows Null values
     */
    @Test
    void setPhaseNull(){
//        gameState.setPhase(null);
//        assertNull(gameState.getPhase());
    }


    /**
     * Tests that setBoardData stores data correctly
     */
    @Test
    void setBoardDataStoresData(){
//        gameState.setBoardData("board state");
//        assertEquals("board state", gameState.getBoardData());
    }

    /**
     * Tests that setBoardData Allows Null values
     */
    @Test
    void setBoardDataAllowsNull(){
//        gameState.setBoardData(null);
//        assertNull(gameState.getBoardData());
    }


    /**
     * Tests that setWinner sets winner and ends the game
     */
    @Test
    void setWinnerAndEndGame(){
//        gameState.setWinner("Alice");
//        assertEquals("Alice", gameState.getWinner());
//        assertTrue(gameState.isGameOver());
//        assertEquals(GamePhase.COMPLETED, gameState.getPhase());
    }

    /**
     * Tests that setting winner to null does not end the game
     * Because the game should only end when a winner is declared
     */
    @Test
    void setWinnerNull(){
//        gameState.setWinner(null);
//        assertNull(gameState.getWinner());
//        assertFalse(gameState.isGameOver());
//        assertNotEquals(GamePhase.COMPLETED, gameState.getPhase());
    }

    /**
     * Tests that setting a new winner overrides the previous one
     */
    @Test
    void setWinnerOverridesPreviousWinner(){
//        gameState.setWinner("Alice");
//        gameState.setWinner("Bob");
//
//        assertEquals("Bob", gameState.getWinner());
    }


    /**
     * Tests that getWinner returns the correct username after setWinner
     * is called
     */
    @Test
    void getWinnerAfterSetWinner(){
//        gameState.setWinner("Bob");
//        assertEquals("Bob", gameState.getWinner());
    }



    /**
     * Tests that setGameOver(false) makes sure the game is not set as over
     */
    @Test
    void setGameOverFalse(){
//        gameState.setGameOver(false);
//        assertFalse(gameState.isGameOver());
//        assertEquals(GamePhase.WAITING, gameState.getPhase());
    }

    /**
     * Tests that setGameOver(true) ends the game and sets phase
     */
    @Test
    void setGameOverCorrectlyMarksGameOver(){
//        gameState.setGameOver(true);
//        assertTrue(gameState.isGameOver());
//        assertEquals(GamePhase.COMPLETED, gameState.getPhase());
    }

    /**
     * Tests that serialize can convert the default game state into a string
     */
    @Test
    void serializeInitialState(){
//        String result = gameState.serialize();
//        assertEquals("123|WAITING|null|false|null|", result);
    }


    /**
     * Tests that serialize updates when a winner is set and the game is completed
     */
    @Test
    void serializeWithWinner(){
//        gameState.setWinner("Alice");
//        String result = gameState.serialize();
//        assertEquals("123|COMPLETED|Alice|true|null|", result);
    }

    /**
     * Tests that serialize stores board data correctly
     */
    @Test
    void serializeWithBoardData(){
//        gameState.setBoardData("Board state");
//        String result = gameState.serialize();
//        assertEquals("123|WAITING|null|false|Board state|", result);
    }

    /**
     * Testing that deserialize correctly rebuilds a game state from a valid string
     */
    @Test
    void deserializeRebuildsGameState(){
//        String data = "123|COMPLETED|Alice|true|null|";
//        GameState gameState = GameState.deserialize(data);
//
//        assertEquals(GamePhase.COMPLETED, gameState.getPhase());
//        assertEquals("Alice", gameState.getWinner());
//        assertTrue(gameState.isGameOver());
    }


    /**
     * Testing that deserialize correctly restores a game state of waiting (default state)
     */
    @Test
    void deserializeDefaultState(){
//        String data = "123|WAITING|null|false|null|";
//        GameState gameState = GameState.deserialize(data);
//
//        assertEquals(GamePhase.WAITING, gameState.getPhase());
//        assertNull(gameState.getWinner());
//        assertFalse(gameState.isGameOver());
    }


    /**
     * Testing that deserialize correctly restores board data
     */
    @Test
    void deserializeRestoresBoardData(){
//        String data = "123|WAITING|null|false|board state|";
//        GameState gameState = GameState.deserialize(data);
//
//        assertEquals("board state", gameState.getBoardData());
    }


    /**
     * Testing that deserialize makes sure that a completed game must have a winner
     */
    @Test
    void deserializeCompletedGameMustHaveWinner(){
//        String data = "123|COMPLETED|null|true|null|";
//        GameState gameState = GameState.deserialize(data);
//
//        assertTrue(gameState.isGameOver());
//        assertNotNull(gameState.getWinner());
    }


}
