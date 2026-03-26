package ca.ucalgary.seng300;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class LobbyHandlerTest {
    static class StubClientHandler extends ClientHandler {
        @Override
        public void sendMessage(String message) {
        }

        // Fixed: overrides receiveReplyLine() instead of receiveMessage(),
        // since ClientHandler.receiveReplyLine() is the method used by the client-side code
        @Override
        public String receiveReplyLine() {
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
        boolean result = lobbyHandler.createPrivateLobby("TestLobby2", 2);
        assertFalse(result);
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
        boolean result = lobbyHandler.joinMatchmaking();
        assertFalse(result);
    }

    // leaveMatchmaking
    // Tests that leaving the queue when in it returns true and clears the queue state
    @Test
    void testLeaveMatchmakingSuccess() {
        lobbyHandler.joinMatchmaking();
        boolean result = lobbyHandler.leaveMatchmaking();
        assertTrue(result);
        assertFalse(lobbyHandler.isInQueue());
    }

    // leaveMatchmaking
    // Tests that leaving the queue when not in it returns false
    @Test
    void testLeaveMatchmakingWhenNotInQueueReturnsFalse() {
        boolean result = lobbyHandler.leaveMatchmaking();
        assertFalse(result);
    }

    // joinLobby
    // Tests that joining a lobby when not already in one returns true
    @Test
    void testJoinLobbySuccess() {
        boolean result = lobbyHandler.joinLobby(42);
        assertTrue(result);
    }

    // joinLobby
    // Tests that joining a lobby when already in one returns false
    @Test
    void testJoinLobbyWhileInLobbyReturnsFalse() {
        lobbyHandler.createPrivateLobby("TestLobby", 2);
        boolean result = lobbyHandler.joinLobby(42);
        assertFalse(result);
    }
}