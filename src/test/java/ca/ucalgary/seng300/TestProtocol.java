package ca.ucalgary.seng300;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestProtocol {
    @Test
    void loginTest() {
        assertEquals("LOGIN", protocol.LOGIN);
    }

    @Test
    void registerTest() {
        assertEquals("REGISTER", protocol.REGISTER);
    }

    @Test
    void createLobbyTest() {
        assertEquals("CREATE_LOBBY", protocol.CREATE_LOBBY);
    }

    @Test
    void joinPrivateLobbyTest() {
        assertEquals("JOIN_PRIVATE_LOBBY", protocol.JOIN_PRIVATE_LOBBY);
    }

    @Test
    void kickPlayerTest() {
        assertEquals("KICK_PLAYER", protocol.KICK_PLAYER);
    }

    @Test
    void joinQueueTest() {
        assertEquals("JOIN_QUEUE", protocol.JOIN_QUEUE);
    }

    @Test
    void leaveQueueTest() {
        assertEquals("LEAVE_QUEUE", protocol.LEAVE_QUEUE);
    }

    @Test
    void matchFoundTest() {
        assertEquals("MATCH_FOUND", protocol.MATCH_FOUND);
    }

    @Test
    void errorTest() {
        assertEquals("ERROR", protocol.ERROR);
    }

    @Test
    void disconnectTest() {
        assertEquals("DISCONNECT", protocol.DISCONNECT);
    }

    @Test
    void delimiterTest() {
        assertEquals("DELIMITER", protocol.DELIMITER);
    }


}
