package ca.ucalgary.seng300;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import java.net.ServerSocket;
import java.net.Socket;


public class TestClientHandler {
    private ClientHandler clientHandler;
    private ServerSocket serverSocket;
    private Socket socket;

    @BeforeEach
    void setUp() throws Exception {
        serverSocket = new ServerSocket(0);
        socket = new Socket("localhost", serverSocket.getLocalPort());
        clientHandler = new ClientHandler(socket);
    }

    @AfterEach
    void tearDown() throws Exception {
        socket.close();
        serverSocket.close();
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


}
