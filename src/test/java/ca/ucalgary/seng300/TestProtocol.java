package ca.ucalgary.seng300;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestProtocol {
    @Test
    void loginTest() {
        assertEquals("LOGIN", Protocol.LOGIN);
    }

    @Test
    void registerTest() {
        assertEquals("REGISTER", Protocol.REGISTER);
    }

    @Test
    void createLobbyTest() {
        assertEquals("CREATE_LOBBY", Protocol.CREATE_LOBBY);
    }

    @Test
    void joinPrivateLobbyTest() {
        assertEquals("JOIN_PRIVATE_LOBBY", Protocol.JOIN_PRIVATE_LOBBY);
    }

    @Test
    void kickPlayerTest() {
        assertEquals("KICK_PLAYER", Protocol.KICK_PLAYER);
    }

    @Test
    void joinQueueTest() {
        assertEquals("JOIN_QUEUE", Protocol.JOIN_QUEUE);
    }

    @Test
    void leaveQueueTest() {
        assertEquals("LEAVE_QUEUE", Protocol.LEAVE_QUEUE);
    }

    @Test
    void matchFoundTest() {
        assertEquals("MATCH_FOUND", Protocol.MATCH_FOUND);
    }

    @Test
    void errorTest() {
        assertEquals("ERROR", Protocol.ERROR);
    }

    @Test
    void disconnectTest() {
        assertEquals("DISCONNECT", Protocol.DISCONNECT);
    }

    @Test
    void delimiterTest() {
        assertEquals("DELIMITER", Protocol.DELIMITER);
    }
    @Test
    void createPrivateLobbyTest() {
        assertEquals("CREATE_PRIVATE_LOBBY", Protocol.CREATE_PRIVATE_LOBBY);
    }

    @Test
    void leaveLobbyTest() {
        assertEquals("LEAVE_LOBBY", Protocol.LEAVE_LOBBY);
    }

    @Test
    void getLeaderboardTest() {
        assertEquals("GET_LEADERBOARD", Protocol.GET_LEADERBOARD);
    }

    @Test
    void successTest() {
        assertEquals("SUCCESS", Protocol.SUCCESS);
    }

    @Test
    void lobbyUpdateTest() {
        assertEquals("LOBBY_UPDATE", Protocol.LOBBY_UPDATE);
    }


}
