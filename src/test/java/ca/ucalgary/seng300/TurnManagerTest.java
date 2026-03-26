package ca.ucalgary.seng300;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class TurnManagerTest {
//    private TurnManager tm;
//    private ArrayList<String> players;

    @BeforeEach
    void setup(){
//        players = new ArrayList<>();
//        players.add("Alice");
//        players.add("Eve");
//        players.add("Lee");
//
//        tm = new TurnManager(1,players,null);
    }

    /**
     * Tests that getCurrentPlayer returns the first player
     * in the list after construction
     * PURPOSE: To verify the initial state is correct
     */
    @Test
    void firstPlayerStartsGame(){
//        assertEquals("Alice", tm.getCurrentPlayer());

    }

    /**
     * Test that after advancing one turn, the current player
     * moves onto the next player in the list
     */
    @Test
    void getCurrentPlayerAfterOneAdvance(){
//        tm.advanceTurn();
//        assertEquals("Eve", tm.getCurrentPlayer());
    }

    /**
     * Test that after advancing two turns, the current player
     * correctly returns the next player in the list
     */
    @Test
    void getCurrentPlayerAfterTwoAdvances(){
//        tm.advanceTurn();
//        tm.advanceTurn();
//        assertEquals("Lee", tm.getCurrentPlayer());
    }

    /**
     * Tests how getCurrentPlayer acts when there are no players
     * This is to see if the method crashes
     */
    @Test
    void getCurrentPlayerWhenListIsEmpty(){
//        ArrayList<String> emptyPlayers = new ArrayList<>();
//        TurnManager emptyTM = new TurnManager(1, emptyPlayers, null);
//        assertNull(emptyTM.getCurrentPlayer());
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
//        tm.advanceTurn();
//        tm.advanceTurn();
//        tm.advanceTurn();
//        assertEquals("Alice", tm.getCurrentPlayer());
    }

    /**
     * Tests that advanceTurn() correctly increments the turn number
     */
    @Test
    void advanceTurnIncrementsTurnNumber(){
//        assertEquals(0, tm.getTurnNumber());
//
//        tm.advanceTurn();
//        assertEquals(1, tm.getTurnNumber());
//
//        tm.advanceTurn();
//        assertEquals(2, tm.getTurnNumber());
    }

    /**
     * Tests that advanceTurn() does nothing when the player
     * list is empty.
     */
    @Test
    void advanceTurnEmptyPlayerList(){
//        ArrayList<String> emptyPlayers = new ArrayList<>();
//        TurnManager emptyTM = new TurnManager(1, emptyPlayers, null);
//
//        assertNull(emptyTM.getCurrentPlayer());
//        assertEquals(0, emptyTM.getTurnNumber());

//        Seeing if we try to advance, we should still get the same result
//        since the list is empty

//        emptyTM.advanceTurn();
//        assertNull(emptyTM.getCurrentPlayer());
//        assertEquals(0, emptyTM.getTurnNumber());
    }


    /**
     * Tests that isPlayerTurn() returns true for the current player at
     * the start if the game
     */
    @Test
    void isPlayerTurnReturnsTrueForCurrentPlayer(){
//        assertTrue(tm.isPlayerTurn("Alice"));
    }

    /**
     * Tests that isPlayerTurn() updates correctly after advancing turn
     */
    @Test
    void isPlayerTurnAfterAdvance(){
//        tm.advanceTurn();
//        assertTrue(tm.isPlayerTurn("Eve"));
//        assertFalse(tm.isPlayerTurn("Alice"));
    }

    /**
     * Tests that isPLayerTurn() returns false when the player list is empty
     */
    @Test
    void isPlayerTurnWithEmptyList(){
//        ArrayList<String> emptyPlayers = new ArrayList<>();
//        TurnManager emptyTM = new TurnManager(1, emptyPlayers, null);
//        assertFalse(emptyTM.isPlayerTurn("Alice"));
    }

    /**
     * Tests that isPlayerTurn() returns false when the player username is null
     */
    @Test
    void isPlayerTurnWithNullUsername(){
//        assertFalse(tm.isPlayerTurn(null));
    }

    /**
     * Tests that resetTurns() correctly rests the game state
     */
    @Test
    void resetTurnsResetsGameState(){
//        tm.advanceTurn();
//        tm.advanceTurn();
//
//        assertEquals(2, tm.getTurnNumber());
//        tm.resetTurns();
//
//        assertEquals("Alice", tm.getCurrentPlayer());
//        assertEquals(0, tm.getTurnNumber());
    }

    /**
     * Tests that getTurnNumber() returns the correct initial
     * value and updates after advancing turns
     */
    @Test
    void getTurnNumberInitialAndAfterAdvance(){
//        assertEquals(0, tm.getTurnNumber());
//
//        tm.advanceTurn();
//
//        assertEquals(1, tm.getTurnNumber());

    }

    /**
     * Tests that getTurnNumber() resets correctly after calling resetTurns()
     */
    @Test
    void getTurnNumberAfterReset(){
//        tm.advanceTurn();
//        tm.advanceTurn();
//
//        assertEquals(2, tm.getTurnNumber());
//        tm.resetTurns();
//
//        assertEquals(0, tm.getTurnNumber());
    }

    /**
     * Tests that setPlayerOrder() replaces the player list
     * and resets the turn states
     */
    @Test
    void setPlayerOrderReplacesAndResets(){
//        tm.advanceTurn();
//        tm.advanceTurn();
//
//        ArrayList<String> newPlayers = new ArrayList<>();
//        newPlayers.add("Bob");
//        newPlayers.add("Lucy");
//
//        tm.setPlayerOrder(newPlayers);
//
//        assertEquals(newPlayers, tm.getPlayerOrder());
//        assertEquals("Bob", tm.getCurrentPlayer());
//        assertEquals(0, tm.getTurnNumber());
//        assertEquals(0, tm.getCurrentTurnIndex());

    }


    /**
     * Tests that setPlayerOrder() throws an exception when the player
     * list is null ~ Seems like the written code doesn't explicitly handle it
     */
    @Test
    void setPlayerOrderNullException(){
//        boolean exceptionThrown = false;
//        try {
//            tm.setPlayerOrder(null);
//        }catch(NullPointerException e){
//            exceptionThrown = true;
//        }
//        assertTrue(exceptionThrown);
    }

    /**
     * Tests that the TurnManager constructor throws an exception when the player
     * list is null
     */
    @Test
    void TMConstructorNullPlayers(){
//        boolean exceptionThrown = false;
//        try {
//            new TurnManager(1, null, null);
//        }catch(NullPointerException e){
//            exceptionThrown = true;
//        }
//        assertTrue(exceptionThrown);
    }


    /**
     * Tests that removePlayer does not change the current player
     * when removing a player before the current turn index
     */
    @Test
    void removePlayerBeforeTheCurrentPlayer(){
//        tm.advanceTurn();
//        tm.advanceTurn();
//
//        assertEquals("Lee", tm.getCurrentPlayer());
//        tm.removePlayer("Alice");
//        assertEquals("Lee", tm.getCurrentPlayer()); //Removing Alice, should not change Lee's turn
    }


    /**
     * Tests that removePlayer correctly moves on the next player in the list
     * when the current player is removed
     */
    @Test
    void removeCurrentPlayerAndMoveToNextPlayer(){
//        tm.advanceTurn();
//
//        assertEquals("Eve", tm.getCurrentPlayer());
//        tm.removePlayer("Eve");
//        assertEquals("Lee", tm.getCurrentPlayer());
    }

    /**
     * Tests that removePlayer correctly moves on the first player in the list
     * when the current player is the last player and is removed
     */
    @Test
    void removeCurrentLastPlayerAndMoveToFirstPlayer(){
//        tm.advanceTurn();
//        tm.advanceTurn();
//
//        assertEquals("Lee", tm.getCurrentPlayer());
//        tm.removePlayer("Lee");
//        assertEquals("Alice", tm.getCurrentPlayer());
    }


    /**
     * Tests that removePlayer returns false when the player does not exist
     */
    @Test
    void removeNonExistingPlayer(){
//        int OGcount = tm.getPlayerCount();
//        String OGplayer = tm.getCurrentPlayer();
//
//        boolean result = tm.removePlayer("Dan");
//        assertFalse(result);
//        assertEquals(OGcount, tm.getPlayerCount());
//        assertEquals(OGplayer, tm.getCurrentPlayer());
    }


    /**
     * Tests that getPlayerOrder returns the correct player order
     */
    @Test
    void getPlayerOrderReturnsCorrectList(){
//        assertEquals(players, tm.getPlayerOrder());
    }

    /**
     * Tests that getPlayerCount returns the correct number of players
     */
    @Test
    void getPlayerCountReturnsCorrectNumber(){
//        assertEquals(3, tm.getPlayerCount());
    }

    /**
     * Tests that getCurrentTurnIndex updates correctly, as the turns advance
     */
    @Test
    void getCurrentTurnIndex(){
//        assertEquals(0, tm.getCurrentTurnIndex());
//
//        tm.advanceTurn();
//        assertEquals(1, tm.getCurrentTurnIndex());
//
//        tm.advanceTurn();
//        assertEquals(2, tm.getCurrentTurnIndex());
//
//        tm.advanceTurn();
//        assertEquals(0, tm.getCurrentTurnIndex()); //to see if at the end of the list it goes back to the start
    }

}
