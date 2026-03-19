package ca.ucalgary.seng300;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class TurnManagerTest {
    //private TurnManager tm;
    //private ArrayList<String> players;

    @BeforeEach
    void setup(){
        //players = new ArrayList<>();
        //players.add("Alice");
        //players.add("Eve");
        //players.add("Lee");

        //tm = new TurnManager(1,players,null);
    }

    /**
     * Tests that getCurrentPlayer returns the first player
     * in the list after construction
     * PURPOSE: To verify the initial state is correct
     */
    @Test
    void firstPlayerStartsGame(){
        //assertEquals("Alice", tm.getCurrentPlayer());

    }

    /**
     * Test that after advancing one turn, the current player
     * moves onto the next player in the list
     */
    @Test
    void getCurrentPlayerAfterOneAdvance(){
        //tm.advanceTurn();
        //assertEquals("Eve", tm.getCurrentPlayer());
    }

    /**
     * Test that after advancing two turns, the current player
     * correctly returns the next player in the list
     */
    @Test
    void getCurrentPlayerAfterTwoAdvances(){
        //tm.advanceTurn();
        //tm.advanceTurn();
        //assertEquals("Lee", tm.getCurrentPlayer());
    }

    /**
     * Tests how getCurrentPlayer acts when there are no players
     * This is to see if the method crashes
     */
    @Test
    void getCurrentPlayerWhenListIsEmpty(){
        ArrayList<String> emptyPlayers = new ArrayList<>();
        //TurnManager emptyTM = new TurnManager(1, emptyPlayers, null);
        //assertNull(emptyTM.getCurrentPlayer());
    }

    /**
     * Tests how getCurrentPlayer acts after reaching the last
     * player.
     * PURPOSE: To see if the turn order loops back to the first
     *          player in the list, instead of stopping/crashing.
     *          Because with games players can have multiple turns,
     *          game should only end with winner
     */
    @Test
    void getCurrentPlayerBehaviourAfterLastPlayer(){
        //tm.advanceTurn();
        //tm.advanceTurn();
        //tm.advanceTurn();
        //assertEquals("Alice", tm.getCurrentPlayer());
    }

    /**
     * Tests that advanceTurn() correctly increments the turn number
     */
    @Test
    void advanceTurnIncrementsTurnNumber(){
        //assertEquals(0, tm.getTurnNumber());

        //tm.advanceTurn();
        //assertEquals(1, tm.getTurnNumber());

        //tm.advanceTurn();
        //assertEquals(2, tm.getTurnNumber());
    }

    /**
     * Tests that advanceTurn() does nothing when the player
     * list is empty.
     */
    @Test
    void advanceTurnEmptyPlayerList(){
        ArrayList<String> emptyPlayers = new ArrayList<>();
        //TurnManager emptyTM = new TurnManager(1, emptyPlayers, null);

        //assertNull(emptyTM.getCurrentPlayer());
        //assertEquals(0, emptyTM.getTurnNumber());

        //Seeing if we try to advance, we should still get the same result
        //since the list is empty

        //emptyTM.advanceTurn();
        //assertNull(emptyTM.getCurrentPlayer());
        //assertEquals(0, emptyTM.getTurnNumber());
    }


    /**
     * Tests that isPLayerTurn() returns true for the current player at
     * the start if the game
     */
    @Test
    void isPLayerTurnReturnsTrueForCurrentPlayer(){
        //assertTrue(tm.isPlayerTurn("Alice"));
    }

    /**
     * Tests that isPLayerTurn() updates correctly after advancing turn
     */
    @Test
    void isPLayerTurnAfterAdvance(){
        //tm.advanceTurn();
        //assertTrue(tm.isPlayerTurn("Eve"));
        //assertFalse(tm.isPlayerTurn("Alice"));
    }

    /**
     * Tests that isPLayerTurn() returns false when the player list is empty
     */
    @Test
    void isPLayerTurnWithEmptyList(){
        ArrayList<String> emptyPlayers = new ArrayList<>();
        //TurnManager emptyTM = new TurnManager(1, emptyPlayers, null);
        //assertFalse(emptyTM.isPlayerTurn("Alice"));
    }

    /**
     * Tests that isPLayerTurn() returns false when the player username is null
     */
    @Test
    void isPLayerTurnWithNullUsername(){
        //assertFalse(tm.isPlayerTurn(null));
    }

    /**
     * Tests that resetTurns() correctly rests the game state
     */
    @Test
    void resetTurnsResetsGameState(){
        //tm.advanceTurn();
        //tm.advanceTurn();

        //assertEquals(2, tm.getTurnNumber());
        //tm.resetTurns();

        //assertEquals("Alice", tm.getCurrentPlayer());
        //assertEquals(0, tm.getTurnNumber());
    }

    /**
     * Tests that getTurnNumber() returns the correct initial
     * value and updates after advancing turns
     */
    @Test
    void getTurnNumberInitialAndAfterAdvance(){
        //assertEquals(0, tm.getTurnNumber());

        //tm.advanceTurn();

        //assertEquals(1, tm.getTurnNumber());

    }

    /**
     * Tests that getTurnNumber() resets correctly after calling resetTurns()
     */
    @Test
    void getTurnNumberAfterReset(){
        //tm.advanceTurn();
        //tm.advanceTurn();

        //assertEquals(2, tm.getTurnNumber());
        //tm.resetTurns();

        //assertEquals(0, tm.getTurnNumber());
    }
    /**
     * TODO:
     *      - setPlayerOrder() -> reset + new order ~ 1 test
     *      - removePlayer() -> remove existing player and remove non-existing player ~ 2 tests/3 empty list?
     *      - getPlayerOrder() -> returns the correct list ~ 1
     *      - getPlayerCount() -> does it return correct # players ~ 1
     *      - getCurrentTurnIndex() -> does the index update correctly as turns advance ~ 1
     *
     */
}
