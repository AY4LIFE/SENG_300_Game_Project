package ca.ucalgary.seng300;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class CentralServer {

    private String serverIP;
    private static final int PORT = 12345;
    private ServerSocket serverSocket;
    private Database database;
    private LobbyManager lobbyManager;
    private List<ClientHandler> connectedClients = new ArrayList<>();
    private MatchmakingQueue matchmakingQueue;
    private TurnManager turnManager;


    /**
     * Starts the server and begins listening for connections
     */
    public void startServer(){
        try{
            database = new Database();
            lobbyManager = new LobbyManager();
            // TEMPORARY TEST DATA - remove later
            Lobby testLobby = lobbyManager.createPrivateLobby("TestLobby", "admin", 4, "Checkers");
            serverSocket = new ServerSocket(PORT);
            matchmakingQueue = new MatchmakingQueue(this);
            System.out.println("Server started on port " + PORT);
            acceptConnections();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * loses the server and stops listening for connections
     */
    public void closeServer() {
        try {
            if (serverSocket != null && !serverSocket.isClosed()){
                serverSocket.close();
                System.out.println("Server Closed");
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }


    /**
     * Accepts incoming client connections and assigns them a ClientHandler
     */
    public void acceptConnections() {
        while (true) {
            try {
                Socket clientSocket = serverSocket.accept(); //waits for a client
                ClientHandler handler = new ClientHandler(clientSocket, database, this);
                connectedClients.add(handler);
                new Thread(handler).start();
                System.out.println("New client connected: " + clientSocket.getInetAddress());
            } catch (IOException e) {
                if (serverSocket.isClosed()) {
                    System.out.println("Server stopped accepting connections.");
                    break;
                }
                e.printStackTrace();
            }
        }
    }

    /**
     * Gets the ip for the server
     * @return serverIP as a string
     */
    public String getServerIP() {
        return serverIP;
    }


    public List<ClientHandler> getConnectedClients() {
        return connectedClients;
    }



    /**
     * Updates the lobby list
     */
    public void lobbyUpdate() {

        if (lobbyManager != null) {
            for (ClientHandler client : connectedClients) {
                client.sendMessage(Protocol.LOBBY_UPDATE + Protocol.DELIMITER);
            }
        }
    }

    /**
     * Shows all connected players,lobbies etc
     */
    public void displayServerStatus() {
        System.out.println("=== Server Status ===");
        System.out.println("Server IP: " + serverIP);
        System.out.println("Port: " + PORT);
        System.out.println("Connected clients: " + connectedClients.size());
        System.out.println("Active lobbies: " + lobbyManager.getAllLobbies().size());
        System.out.println("Queue size: " + matchmakingQueue.getQueueSize());}

    /**
     * Matches players in queue based on their stats
     */
    public void processMatchmakingQueue() {
        if (matchmakingQueue == null || matchmakingQueue.getQueueSize() < 2) {
            return;
        }

        List<Player> matched = matchmakingQueue.findBestMatch();
        if (matched != null) {
            Lobby lobby = matchmakingQueue.createMatchedLobby(matched);
            if (lobby != null) {
                for (Player player : matched) {
                    matchmakingQueue.removeFromQueue(player.getUsername());
                }
                System.out.println("[CentralServer] Match created. Lobby ID: " + lobby.getLobbyID());
            }
        }
    }

    public LobbyManager getLobbyManager() {
        return lobbyManager;
    }

    public MatchmakingQueue getMatchmakingQueue() {
        return matchmakingQueue;
    }

    public ClientHandler getHandlerForPlayer(String username) {
        for (ClientHandler client : connectedClients) {
            if (client.getPlayer() != null && client.getPlayer().getUsername().equals(username)) {
                return client;
            }
        }
        return null;
    }



}
