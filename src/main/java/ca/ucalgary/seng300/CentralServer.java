package ca.ucalgary.seng300;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class CentralServer {

    private String serverIP;
    private ServerSocket serverSocket;
    private final CountDownLatch bindLatch = new CountDownLatch(1);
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
            serverSocket = new ServerSocket(Protocol.SERVER_PORT);
            bindLatch.countDown();
            matchmakingQueue = new MatchmakingQueue(this);
            System.out.println("Server started on port " + Protocol.SERVER_PORT);
            acceptConnections();
        }catch (IOException e){
            bindLatch.countDown();
            e.printStackTrace();
        }
    }

    /**
     * Blocks until the server socket is bound (or start failed). Used when hosting in-process.
     */
    public void awaitReady() throws InterruptedException {
        bindLatch.await();
    }

    /**
     * Removes a disconnected client from the broadcast list.
     */
    public void removeClient(ClientHandler handler) {
        connectedClients.remove(handler);
    }

    public int getPort() {
        return Protocol.SERVER_PORT;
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
        System.out.println("Port: " + Protocol.SERVER_PORT);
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



}
