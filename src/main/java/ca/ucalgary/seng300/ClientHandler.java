package ca.ucalgary.seng300;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.Queue;
import java.util.LinkedList;

public class ClientHandler implements Runnable {

    private Socket socket;
    private String serverIP;
    private int serverPort;
    private BufferedReader inputStream;
    private PrintWriter outputStream;
    private Player player;
    private boolean isConnected;
    private Queue<String> inQueue;

    /**
     * Connects to the server
     */
    public boolean connectServer(String serverIP, int port) { return false; }

    /**
     * Disconnects from the server
     */
    public void disconnect() {}

    /**
     * Sends a message to the server
     */
    public void sendMessage(String message) {}

    /**
     * Receives a message from the server
     */
    public String receiveMessage() { return ""; }

    /**
     * Sends a login request to the server
     */
    public boolean sendLoginRequest(String username, String password) { return false; }

    /**
     * Sends a register request to the server
     */
    public boolean sendRegisterRequest(String username, String password) { return false; }

    /**
     * Requests to join a lobby
     */
    public void requestLobbyJoin(int lobbyID) {}

    /**
     * Joins the matchmaking queue
     */
    public boolean joinMatchmakingQueue() { return false; }

    /**
     * Leaves the matchmaking queue
     */
    public boolean leaveMatchmakingQueue() { return false; }

    /**
     * Kicks a player from a lobby
     */
    public boolean kickPlayer(String username, String lobbyID) { return false; }

    /**
     * Checks if the client is connected
     */
    public boolean isConnected() { return false; }

    /**
     * Parses the server response
     */
    public void parseServerResponse(String response) {}


    /**
     * Runs the client handler thread
     */
    @Override
    public void run() {}
}
