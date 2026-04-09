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
     * Tests addToQueue correctly allows the addition of a valid player with checkers
     */
    @Test
    void addToQueueAddsValidPlayerCheckers(){
        boolean result = matchmakingQueue.addToQueue(player1, "Checkers");
        assertTrue(result);
        assertEquals(1, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests addToQueue correctly allows the addition of a valid player with Connect4
     */
    @Test
    void addToQueueAddsValidPlayerConnect4(){
        boolean result = matchmakingQueue.addToQueue(player1, "Connect4");
        assertTrue(result);
        assertEquals(1, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests addToQueue default game is checkers, when game type is null
     */
    @Test
    void addToQueueAddsGameTypeDefault(){
        boolean result = matchmakingQueue.addToQueue(player1, null);
        assertTrue(result);
        assertEquals(1, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests addToQueue rejects the same player object twice
     */
    @Test
    void addToQueueRejectsDuplicatePlayer(){
        matchmakingQueue.addToQueue(player1, "Checkers");
        boolean result = matchmakingQueue.addToQueue(player1, "Checkers");
        assertFalse(result);
        assertEquals(1, matchmakingQueue.getQueueSize());
    }


    /**
     * Tests that attempting to add exact same player does not change queue size
     */
    @Test
    void addToQueueAddingSamePlayerDoesNotChangeSize(){
        matchmakingQueue.addToQueue(player1, "Checkers");
        matchmakingQueue.addToQueue(player1, "Checkers");
        matchmakingQueue.addToQueue(player2, "Checkers");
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
        matchmakingQueue.addToQueue(player1, "Checkers");
        boolean result = matchmakingQueue.addToQueue(duplicateUsername, "Checkers");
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
        assertTrue(matchmakingQueue.addToQueue(player, "Checkers"));
        }
        assertEquals(100, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests addToQueue does not allow null players
     */
    @Test
    void addToQueueRejectsNullPlayers(){
        boolean result = matchmakingQueue.addToQueue(null, "Checkers");
        assertFalse(result);
        assertEquals(0, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests that addToQueue accepts invalid game type strings and defaults
     * to a valid game type
     */
    @Test
    void addToQueueInvalidGameTypeDefaults(){
        boolean result = matchmakingQueue.addToQueue(player1, "Soccer");
        assertTrue(result);
        assertEquals(1, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests that removeFromQueue can successfully remove an existing player in the queue
     */
    @Test
    void removeExistingPlayerFromQueue(){
        matchmakingQueue.addToQueue(player1, "Checkers");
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
        matchmakingQueue.addToQueue(player1, "Checkers");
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
        matchmakingQueue.addToQueue(player1, "Checkers");
        matchmakingQueue.addToQueue(player2, "Checkers");
        matchmakingQueue.addToQueue(player3, "Checkers");
        matchmakingQueue.removeFromQueue("Alice");
        assertEquals(2, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests that removeFromQueue returns false when username is not in the Queue
     */
    @Test
    void removeFromQueueIsFalseForMissingPlayer(){
        matchmakingQueue.addToQueue(player1, "Checkers");
        boolean result = matchmakingQueue.removeFromQueue("Bob");
        assertFalse(result);
        assertEquals(1, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests that removeFromQueue returns false when queue is empty
     */
    @Test
    void removeFromEmptyQueue(){
        boolean result = matchmakingQueue.removeFromQueue("Bob");
        assertFalse(result);
        assertEquals(0, matchmakingQueue.getQueueSize());
    }

    /**
     * Tests getQueuePosition returns the correct position
     */
    @Test
    void getQueuePositionReturnsCorrectPosition(){
        matchmakingQueue.addToQueue(player1, "Checkers");
        matchmakingQueue.addToQueue(player2, "Checkers");
        matchmakingQueue.addToQueue(player3, "Checkers");

        assertEquals(0, matchmakingQueue.getQueuePosition("Alice"));
        assertEquals(1, matchmakingQueue.getQueuePosition("Bob"));
        assertEquals(2, matchmakingQueue.getQueuePosition("Lee"));
    }

    /**
     * Tests getQueuePosition returns -1 for player that's not in the queue
     */
    @Test
    void getQueuePositionReturnsCorrectNumberForMissingPlayer(){
        matchmakingQueue.addToQueue(player1, "Checkers");
        assertEquals(-1, matchmakingQueue.getQueuePosition("Bob"));
    }

    /**
     * Tests getQueuePosition returns -1 when the queue is empty
     */
    @Test
    void getQueuePositionOfEmptyQueue(){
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
        assertEquals(0.8, score, 0.0001);
    }

    /**
     * Tests calculateMatchScore to see how it handles max difference in win rates
     */
    @Test
    void calculateMatchScoreMaxDifferenceInWinRate(){
        Player low = new Player();
        low.setUsername("Low");
        low.setWinRate(0.0);

        Player high = new Player();
        high.setUsername("High");
        high.setWinRate(1.0);

        double score = matchmakingQueue.calculateMatchScore(low, high);
        assertEquals(0.0, score, 0.0001);
    }

    /**
     * Tests findBestMatch returns null when fewer than 2 players are in the queue
     */
    @Test
    void findBestMatchWithInsufficientPlayers(){
        matchmakingQueue.addToQueue(player1, "Checkers");
        assertNull(matchmakingQueue.findBestMatch());
    }

    /**
     * Tests findBestMatch returns two players with same game type
     */
    @Test
    void findBestMatchWithValidPlayers(){
        matchmakingQueue.addToQueue(player1, "Checkers");
        matchmakingQueue.addToQueue(player3, "Checkers");

        List<Player> result = matchmakingQueue.findBestMatch();
        assertNotNull(result);
        assertEquals(2, result.size());
    }

    /**
     * Tests findBestMatch returns null when players have different game types
     */
    @Test
    void findBestMatchDifferentGameTypes(){
        matchmakingQueue.addToQueue(player1, "Checkers");
        matchmakingQueue.addToQueue(player3, "Connect4");
        assertNull(matchmakingQueue.findBestMatch());
    }

    /**
     * Tests findBestMatch selects the best match based on win rate similarities
     */
    @Test
    void findBestMatchSelectsBestScore(){
        Player player4 = new Player();
        player4.setUsername("Mia");
        player4.setWinRate(0.79);

        matchmakingQueue.addToQueue(player1, "Checkers");
        matchmakingQueue.addToQueue(player2, "Checkers");
        matchmakingQueue.addToQueue(player4, "Checkers");

        List<Player> result = matchmakingQueue.findBestMatch();
        assertNotNull(result);
        assertTrue(result.contains(player1));
        assertTrue(result.contains(player4));
    }
}
