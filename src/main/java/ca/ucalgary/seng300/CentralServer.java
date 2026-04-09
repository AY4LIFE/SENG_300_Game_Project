package ca.ucalgary.seng300;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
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

    /** Per-lobby chat lines: each element {@code username|message} (message may not contain {@code |} or {@code ~}). */
    private final ConcurrentHashMap<Integer, CopyOnWriteArrayList<String>> lobbyChatLogs = new ConcurrentHashMap<>();

    public void appendLobbyChatLine(int lobbyId, String username, String message) {
        String safeUser = username.replace("|", ".").replace("~", " ");
        String safeMsg = message.replace("|", "/").replace("~", " ");
        String line = safeUser + "|" + safeMsg;
        CopyOnWriteArrayList<String> list = lobbyChatLogs.computeIfAbsent(lobbyId, k -> new CopyOnWriteArrayList<>());
        list.add(line);
        while (list.size() > 200) {
            list.remove(0);
        }
    }

    public String getLobbyChatPayload(int lobbyId) {
        CopyOnWriteArrayList<String> list = lobbyChatLogs.get(lobbyId);
        if (list == null || list.isEmpty()) {
            return "";
        }
        return String.join("~", list);
    }

    public void clearLobbyChat(int lobbyId) {
        lobbyChatLogs.remove(lobbyId);
    }

    /**
     * Formatted console output when a new lobby is created (host machine / terminal).
     */
    public void printLobbyCreated(Lobby lobby) {
        if (lobby == null) {
            return;
        }
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════════════");
        System.out.println("║ NEW LOBBY   id=" + lobby.getLobbyID() + "   \"" + lobby.getLobbyName() + "\"");
        System.out.println("║ Host: " + lobby.getHostUsername()
                + "   Game: " + lobby.getGameType()
                + "   Max players: " + lobby.getMaxPlayers());
        System.out.println("║ Players in lobby: " + lobby.getPlayerCount() + " / " + lobby.getMaxPlayers());
        System.out.println("╚══════════════════════════════════════════════════════════════════");
        System.out.println();
    }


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

    public ClientHandler getHandlerForPlayer(String username) {
        for (ClientHandler client : connectedClients) {
            if (client.getPlayer() != null && client.getPlayer().getUsername().equals(username)) {
                return client;
            }
        }
        return null;
    }



}
