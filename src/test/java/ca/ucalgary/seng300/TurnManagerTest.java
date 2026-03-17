package ca.ucalgary.seng300;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Struct;
import java.util.*;

public class TurnManagerTest {
/**
 * Will be testing:
 * getCurrentPlayer()
 * advanceTurn()
 * isPlayerTurn
 * resetTurns()
 * getTurnNumber()
 */

// TESTS THAT getCurrentPlayer() returns first Player
    @Test
    void firstPlayerStartsGame(){
        List<String> players = new ArrayList<>();
        players.add("Alice");
        players.add("Eve");
        players.add("Lee");

        //GameState gameState = new GameState();
        //int lobbyId = 1;
        //TurnManager turnManager = new TurnManager(players, gameState, lobbyID);

        //String currentPlayer = turnManager.getCurrentPlayer();

        //assertEquals("Alice", currentPlayer);

    }
}
