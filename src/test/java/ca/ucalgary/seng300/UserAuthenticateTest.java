package ca.ucalgary.seng300;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class UserAuthenticateTest {

    static class StubClientHandler extends ClientHandler {
        private String response;

        public void setResponse(String response) {
            this.response = response;
        }

        @Override
        public void sendMessage(String message) {}

        // Fixed: overrides receiveReplyLine() instead of receiveMessage(),
        // since UserAuthenticate calls clientHandler.receiveReplyLine() internally
        @Override
        public String receiveReplyLine() {
            return response;
        }
    }

    private StubClientHandler clientHandler;
    private UserAuthenticate userAuthenticate;

    @BeforeEach
    void setUp() {
        clientHandler = new StubClientHandler();
        userAuthenticate = new UserAuthenticate(clientHandler);
    }

    // Tests that a successful login response returns a non-null Player with correct username and stats
    @Test
    void testLoginAccountSuccess() {
        clientHandler.setResponse("LOGIN_SUCCESS:alice:10:2:12:0.83");

        Player result = userAuthenticate.loginAccount("alice", "pass123");

        assertNotNull(result);
        assertEquals("alice", result.getUsername());
        assertEquals(10, result.getWins());
        assertEquals(2, result.getLosses());
        assertEquals(12, result.getMatchesPlayed());
        assertEquals(0.83, result.getWinRate(), 0.001);
    }

    // Tests that a failed login response returns null
    @Test
    void testLoginAccountFailure() {
        clientHandler.setResponse("LOGIN_FAIL:Invalid credentials.");
        Player result = userAuthenticate.loginAccount("alice", "pass1234");
        assertNull(result);
    }

    // Tests that a null server response during login returns null
    @Test
    void testLoginAccountNullResponseReturnsNull() {
        clientHandler.setResponse(null);
        Player result = userAuthenticate.loginAccount("alice", "pass123");
        assertNull(result);
    }

    // Tests that an unexpected server response during login returns null
    @Test
    void testLoginAccountUnexpectedResponseReturnsNull() {
        clientHandler.setResponse("UNKNOWN_STATUS:something");
        Player result = userAuthenticate.loginAccount("alice", "pass123");
        assertNull(result);
    }

    // Tests that a login success response with missing stats still returns a valid Player defaulting to 0
    @Test
    void testLoginAccountMissingStatsDefaultsToZero() {
        clientHandler.setResponse("LOGIN_SUCCESS:alice");
        Player result = userAuthenticate.loginAccount("alice", "pass123");
        assertNotNull(result);
        assertEquals("alice", result.getUsername());
        assertEquals(0, result.getWins());
        assertEquals(0, result.getLosses());
        assertEquals(0, result.getMatchesPlayed());
        assertEquals(0.0, result.getWinRate(), 0.001);
    }

    // Tests that a successful registration response returns true
    @Test
    void testCreateAccountSuccess() {
        clientHandler.setResponse("REGISTER_SUCCESS");
        boolean result = userAuthenticate.createAccount("alice", "pass123");
        assertTrue(result);
    }

    // Fixed: was missing the method call and assertion entirely
    // Tests that a failed registration response returns false
    @Test
    void testCreateAccountFailure() {
        clientHandler.setResponse("REGISTER_FAIL:Username already taken");
        boolean result = userAuthenticate.createAccount("alice", "pass123");
        assertFalse(result);
    }

    // Tests that a null server response during registration returns false
    @Test
    void testCreateAccountNullResponseReturnsFalse() {
        clientHandler.setResponse(null);
        boolean result = userAuthenticate.createAccount("alice", "pass123");
        assertFalse(result);
    }

    // Tests that an unexpected server response during registration returns false
    @Test
    void testCreateAccountUnexpectedResponseReturnsFalse() {
        clientHandler.setResponse("UNKNOWN_STATUS:something");
        boolean result = userAuthenticate.createAccount("alice", "pass123");
        assertFalse(result);
    }
}