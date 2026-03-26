package ca.ucalgary.seng300;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class LobbyHandlerTest {
    static class StubClientHandler extends ClientHandler {
        @Override
        public void sendMessage(String message) {
        }

        @Override
        public String receiveMessage() {
            return null;
        }
    }

    private LobbyHandler lobbyHandler;

    @BeforeEach
    void setUp() {
        lobbyHandler = new LobbyHandler(null, new StubClientHandler());
    }

    // Tests that creating a lobby when not in one returns true
    @Test
    void testCreatePrivateLobbySuccess() {
        boolean result = lobbyHandler.createPrivateLobby("TestLobby", 2);
        assertTrue(result);
    }

    // Tests that creating a lobby when already in one returns false
    @Test
    void testCreatePrivateLobbyWhileInLobbyReturnsFalse() {
        lobbyHandler.createPrivateLobby("TestLobby", 2);
        boolean Result = lobbyHandler.createPrivateLobby("TestLobby2", 2);
        assertFalse(Result);
    }

    // Tests that joining the matchmaking queue when not in one returns true
    @Test
    void testJoinMatchmakingSuccess() {
        boolean result = lobbyHandler.joinMatchmaking();
        assertTrue(result);
        assertTrue(lobbyHandler.isInQueue());
    }

    // Tests that joining the matchmaking queue when already in it returns false
    @Test
    void testJoinMatchmakingWhileInQueueReturnsFalse() {
        lobbyHandler.joinMatchmaking();
        boolean Result = lobbyHandler.joinMatchmaking();
        assertFalse(Result);
    }
}
