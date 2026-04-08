package ca.ucalgary.seng300;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;



public class MatchmakingQueueTest {
    private MatchmakingQueue matchmakingQueue;
    private CentralServer centralServer;
    private Player player1;
    private Player player2;
    private Player player3;

    @BeforeEach
    void setUp(){
        centralServer = new CentralServer();
        matchmakingQueue = new MatchmakingQueue(centralServer);
        player1 = new Player();
        player1.setUsername("Alice");
        player1.setWinRate(0.80);

        player2 = new Player();
        player2.setUsername("Bob");
        player2.setWinRate(0.60);

        player3 = new Player();
        player3.setUsername("Lee");
        player3.setWinRate(0.80);

    }

    /**
     * Tests addToQueue correctly allows the addition of a valid player
     */
    @Test
    void addToQueueAddsValidPlayer(){
        boolean result = matchmakingQueue.addToQueue(player1);
        assertTrue(result);
        assertEquals(1, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests addToQueue rejects the same player object twice
     */
    @Test
    void addToQueueRejectsDuplicatePlayer(){
        matchmakingQueue.addToQueue(player1);
        boolean result = matchmakingQueue.addToQueue(player1);
        assertFalse(result);
        assertEquals(1, matchmakingQueue.getQueueSize());
    }


    /**
     * Tests that attempting to add exact same player does not change queue size
     */
    @Test
    void addToQueueAddingSamePlayerDoesNotChangeSize(){
        matchmakingQueue.addToQueue(player1);
        matchmakingQueue.addToQueue(player1);
        matchmakingQueue.addToQueue(player2);
        assertEquals(2, matchmakingQueue.getQueueSize());
    }


    /**
     * Tests that if 2 players have the same username, but different stats
     * will they still be added to the queue
     */
    @Test
    void addToQueueAddingSameUsernameDiffStats(){
        Player duplicateUsername = new Player();
        duplicateUsername.setUsername("Alice");
        duplicateUsername.setWinRate(0.40);
        matchmakingQueue.addToQueue(player1);
        boolean result = matchmakingQueue.addToQueue(duplicateUsername);
        assertTrue(result);
        assertEquals(2, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests addToQueue can successfully add many players
     */
    @Test
    void addToQueueAddingManyPlayers(){
        for(int i = 0; i < 100; i++){
            Player player = new Player();
            player.setUsername("user" + i);
            player.setWinRate(0.30);
        assertTrue(matchmakingQueue.addToQueue(player));
        }
        assertEquals(100, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests addToQueue does not allow null players
     */
    @Test
    void addToQueueRejectsNullPlayers(){
        boolean result = matchmakingQueue.addToQueue(null);
        assertFalse(result);
        assertEquals(0, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests that removeFromQueue can successfully remove an existing player in the queue
     */
    @Test
    void removeExistingPlayerFromQueue(){
        matchmakingQueue.addToQueue(player1);
        boolean result = matchmakingQueue.removeFromQueue("Alice");
        assertTrue(result);
        assertEquals(0, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests that removeFromQueue can successfully remove an existing player in the queue
     * Adds check to make sure the player is really gone
     */
    @Test
    void removePlayerFromQueue(){
        matchmakingQueue.addToQueue(player1);
        matchmakingQueue.removeFromQueue("Alice");
        assertEquals(-1, matchmakingQueue.getQueuePosition("Alice"));
        assertEquals(0, matchmakingQueue.getQueueSize());
    }


    /**
     * Tests that removeFromQueue can successfully remove an existing player in the queue
     * And the size decreases with the removal
     */
    @Test
    void removePlayerFromQueueAndDecreasesSize(){
        matchmakingQueue.addToQueue(player1);
        matchmakingQueue.addToQueue(player2);
        matchmakingQueue.addToQueue(player3);
        matchmakingQueue.removeFromQueue("Alice");
        assertEquals(2, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests that removeFromQueue returns false when username is not in the Queue
     */
    @Test
    void removeFromQueueIsFalseForMissingPlayer(){
        matchmakingQueue.addToQueue(player1);
        boolean result = matchmakingQueue.removeFromQueue("Bob");
        assertFalse(result);
        assertEquals(1, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests getQueuePosition returns the correct position
     */
    @Test
    void getQueuePositionReturnsCorrectPosition(){
        matchmakingQueue.addToQueue(player1);
        matchmakingQueue.addToQueue(player2);
        matchmakingQueue.addToQueue(player3);

        assertEquals(0, matchmakingQueue.getQueuePosition("Alice"));
        assertEquals(1, matchmakingQueue.getQueuePosition("Bob"));
        assertEquals(2, matchmakingQueue.getQueuePosition("Lee"));
    }

    /**
     * Tests getQueuePosition returns -1 for player that's not in the queue
     */
    @Test
    void getQueuePositionReturnsCorrectNumberForMissingPlayer(){
        matchmakingQueue.addToQueue(player1);
        assertEquals(-1, matchmakingQueue.getQueuePosition("Bob"));
    }

    /**
     * Tests calculateMatchScore returns 1.0 for equal win rates
     */
    @Test
    void calculateMatchScoreWithSameWinRate(){
        double score = matchmakingQueue.calculateMatchScore(player1, player3);
        assertEquals(1.0, score);
    }

    /**
     * Tests calculateMatchScore to see if it returns correct value for different win rates
     */
    @Test
    void calculateMatchScoreWithDifferentWinRate(){
        double score = matchmakingQueue.calculateMatchScore(player1, player2);
        assertEquals(0.8, score);
    }

    /**
     * Tests createMatchedLobby
     */
//    @Test
//    void createMatchedLobby(){
//
//    }
}
