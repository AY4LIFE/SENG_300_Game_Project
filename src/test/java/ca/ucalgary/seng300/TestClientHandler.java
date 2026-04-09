package ca.ucalgary.seng300;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestClientHandler {
    private ClientHandler clientHandler;

    @BeforeEach
    void setUp() {
        clientHandler = new ClientHandler();
    }

    @Test
    void isConnectedFalseTest() {
        assertFalse(clientHandler.isConnected());
    }

    @Test
    void connectServerNoServerTest() {
        assertFalse(clientHandler.connectServer("localhost", 9999));
    }

    @Test
    void sendLoginRequestNoConnectTest() {
        assertFalse(clientHandler.sendLoginRequest("Jeff", "1234"));
    }

    @Test
    void sendRegisterRequestNoConnectTest() {
        assertFalse(clientHandler.sendRegisterRequest("Jeff", "1234"));
    }

    @Test
    void joinMatchmakingQueueNoConnectTest() {
        assertFalse(clientHandler.joinMatchmakingQueue());
    }

    @Test
    void leaveMatchmakingQueueNoConnectTest() {
        assertFalse(clientHandler.leaveMatchmakingQueue());
    }

    @Test
    void requestLobbyJoinNoConnectTest() {
        assertFalse(clientHandler.requestLobbyJoin(1));
    }

    @Test
    void kickPlayerNoConnectTest() {
        assertFalse(clientHandler.kickPlayer("Jeff", 1));
    }

    @Test
    void requestLeaderboardNoConnectTest() {
        assertNull(clientHandler.requestLeaderboard());
    }

    @Test
    void requestLobbyListNoConnectTest() {
        assertNull(clientHandler.requestLobbyList());
    }

    @Test
    void sendLeaveLobbyNoConnectTest() {
        assertFalse(clientHandler.sendLeaveLobbyRequest());
    }

    @Test
    void sendStartGameNoConnectTest() {
        assertFalse(clientHandler.sendStartGame(1));
    }


}
