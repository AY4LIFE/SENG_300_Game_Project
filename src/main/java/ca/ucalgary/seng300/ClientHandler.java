package ca.ucalgary.seng300;
import java.io.IOException;
import java.io.InputStreamReader;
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

    public ClientHandler(Socket socket){
        this.socket = socket;
    }

    /**
     * Connects to the server
     */
    public boolean connectServer(String serverIP, int port) {
        try {
            socket = new Socket(serverIP, port);
            inputStream = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            outputStream = new PrintWriter(socket.getOutputStream(), true);
            isConnected = true;
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    /**
     * Disconnects from the server
     */
    public void disconnect() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
                isConnected = false;
                System.out.println("Disconnected from server.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Sends a message to the server
     */
    public void sendMessage(String message) {
        if (outputStream != null && isConnected) {
            outputStream.println(message);
        }
    }

    /**
     * Receives a message from the server
     */
    public String receiveMessage() {
        try {
            if (inputStream != null && isConnected) {
                return inputStream.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return ""; }

    /**
     * Sends a login request to the server
     */
    public boolean sendLoginRequest(String username, String password) {
        if (isConnected) {
            sendMessage(Protocol.LOGIN + Protocol.DELIMITER + username + Protocol.DELIMITER + password);
            String response = receiveMessage();
            return response != null && response.equals("SUCCESS");
        }
        return false;
    }

    /**
     * Sends a register request to the server
     */
    public boolean sendRegisterRequest(String username, String password) {
        if (isConnected) {
            sendMessage(Protocol.REGISTER + Protocol.DELIMITER + username + Protocol.DELIMITER + password);
            String response = receiveMessage();
            return response != null && response.equals("SUCCESS");
        }
        return false; }

    /**
     * Requests to join a lobby
     */
    public void requestLobbyJoin(int lobbyID) {
        if (isConnected) {
            sendMessage(Protocol.JOIN_LOBBY + Protocol.DELIMITER + lobbyID);
        }
    }

    /**
     * Joins the matchmaking queue
     */
    public boolean joinMatchmakingQueue() {
        if (isConnected) {
            sendMessage(Protocol.JOIN_QUEUE);
            String response = receiveMessage();
            return response != null && response.equals("SUCCESS");
        }
        return false;
        }

    /**
     * Leaves the matchmaking queue
     */
    public boolean leaveMatchmakingQueue() {
        if (isConnected) {
            sendMessage(Protocol.LEAVE_QUEUE);
            String response = receiveMessage();
            return response != null && response.equals("SUCCESS");
        }
        return false; }

    /**
     * Kicks a player from a lobby
     */
    public boolean kickPlayer(String username, String lobbyID) {

        if (isConnected) {
            sendMessage(Protocol.KICK_PLAYER + Protocol.DELIMITER + username + Protocol.DELIMITER + lobbyID);
            String response = receiveMessage();
            return response != null && response.equals("SUCCESS");
        }
        return false;
    }

    /**
     * Checks if the client is connected
     */
    public boolean isConnected() {
        return isConnected; }

//    /**
//     * Parses the server response
//     */
//    public void parseServerResponse(String response) {
//      //  Lobby lobby = new Lobby();
//        if (isConnected) {
//            sendMessage(Protocol.JOIN_LOBBY + Protocol.DELIMITER + lobby.getLobbyID());
//        }
//    }

    public Player getPlayer() {
        return player;
    }

    /**
     * Runs the client handler thread
     */
    @Override
    public void run() {

    }
}
