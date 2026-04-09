package ca.ucalgary.seng300;

import java.lang.reflect.Field;
import java.net.ServerSocket;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class CentralServerTest {
    private CentralServer server;

    @BeforeEach
    void setUp(){
        server = new CentralServer();
    }

    /**
     * Helper for reflection
     * Changes a private field in CentralServer
     * Need this helper function for private fields like serverIP and serverSocket
     * Had help from chatGpt on how to access these fields, these fields have no setters
     */
    private void setField(String fieldName, Object value){
        try{
            Field field = CentralServer.class.getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(server, value);
        }catch(Exception e){
            throw new RuntimeException("Error setting field " + fieldName, e);
        }
    }

    /**
     * Tests that getServerIP returns null when no IP has been set
     */
    @Test
    void getServerIPReturnsNullInitially(){
        assertNull(server.getServerIP());
    }

    /**
     * Tests that getServerIP returns the correct IP when assigned one
     */
    @Test
    void getServerIPReturnsCorrectIp(){
        setField("serverIP", "192.168.0.10");
        assertEquals("192.168.0.10", server.getServerIP());
    }

    /**
     * Tests getPort returns the server port from Protocol
     */
    @Test
    void getPortReturnsCorrectPort(){
        assertEquals(Protocol.SERVER_PORT, server.getPort());
    }

    /**
     * Tests getConnectedClients starts as an empty list
     */
    @Test
    void getConnectedClientsEmptyInitially(){
        assertNotNull(server.getConnectedClients());
        assertEquals(0, server.getConnectedClients().size());
    }

    /**
     * Tests getConnectedClients returns the
     * correct number of clients that were added, null is used because
     * creating real clientHandler objects require extra stuff. So this test
     * just focuses on size
     */
    @Test
    void getConnectedClientsReturnsAddedClients(){
        List<ClientHandler> clients = new ArrayList<>();
        clients.add(null);
        clients.add(null);
        clients.add(null);
        setField("connectedClients", clients);
        assertEquals(3, server.getConnectedClients().size());
    }

    /**
     * Tests closeServer closes an open server socket
     */
    @Test
    void closeServerClosesOpenSocket() throws Exception{
        ServerSocket socket = new ServerSocket(0);
        setField("serverSocket", socket);
        server.closeServer();
        assertTrue(socket.isClosed());
    }

    /**
     * Tests getLobbyManager returns null initially
     */
    @Test
    void getLobbyManagerReturnsNullInitially(){
        assertNull(server.getLobbyManager());
    }

    /**
     * Tests getLobbyManager returns the correct lobbyManager
     * when one is created
     */
    @Test
    void getLobbyManagerReturnsCorrectValue(){
        LobbyManager lobbyManager = new LobbyManager();
        setField("lobbyManager", lobbyManager);
        assertSame(lobbyManager, server.getLobbyManager());
    }

    /**
     * Tests getMatchmakingQueue returns null initially
     */
    @Test
    void getMatchmakingQueueReturnsNullInitially(){
        assertNull(server.getMatchmakingQueue());
    }

    /**
     * Tests getMatchmakingQueue returns the correct
     * matchmakingQueue when one is assigned
     */
    @Test
    void getMatchmakingQueueReturnsCorrectValue(){
        MatchmakingQueue queue = new MatchmakingQueue(server);
        setField("matchmakingQueue", queue);
        assertSame(queue, server.getMatchmakingQueue());
    }

    /**
     * Tests getLobbyChatPayload returns empty string when no chat exists for a lobby
     */
    @Test
    void getLobbyChatPayloadReturnsEmptyStringInitially(){
        assertEquals("", server.getLobbyChatPayload(1));
    }

    /**
     * Tests getLobbyChatPayload returns the correct formatted chat
     * line after adding one
     */
    @Test
    void getLobbyChatPayloadReturnsCorrectLine(){
        server.appendLobbyChatLine(1, "Alice", "Hello");
        assertEquals("Alice|Hello", server.getLobbyChatPayload(1));
    }

    /**
     * Tests getLobbyChatPayload correctly returns multiple chat lines
     */
    @Test
    void getLobbyChatPayloadReturnsMultipleLines(){
        server.appendLobbyChatLine(1, "Alice", "Hello");
        server.appendLobbyChatLine(1, "Bob", "Hi");
        assertEquals("Alice|Hello~Bob|Hi", server.getLobbyChatPayload(1));
    }

    /**
     * Tests getLobbyChatPayload returns the empty string after chat is
     * cleared
     */
    @Test
    void getLobbyChatPayloadReturnsEmptyStringAfterClearingChat(){
        server.appendLobbyChatLine(1, "Alice", "Hello");
        server.clearLobbyChat(1);
        assertEquals("", server.getLobbyChatPayload(1));
    }

    /**
     * Tests how lobbyUpdate handles empty Client list
     */
    @Test
    void lobbyUpdateEmptyClientList(){
        setField("lobbyManager", new LobbyManager());
        server.lobbyUpdate(); //If lobbyUpdate throws an error then test fails
    }
}
