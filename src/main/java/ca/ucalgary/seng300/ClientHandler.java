package ca.ucalgary.seng300;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;
import java.util.function.Consumer;

public class ClientHandler implements Runnable {

    private CentralServer server;
    private Socket socket;
    private String serverIP;
    private int serverPort;
    private BufferedReader inputStream;
    private PrintWriter outputStream;
    private boolean isConnected;
    private Queue<String> inQueue;
    private Database database;
    private Player player;

    private volatile boolean isListening = false;
    private volatile Consumer<String> messageCallback = null;
    private Thread listenerThread = null;

    /**
     * Server-side constructor: called by CentralServer when a client connects.
     */
    public ClientHandler(Socket socket, Database database, CentralServer server) {
        this.server = server;
        this.database = database;

        try {
            this.socket = socket;
            this.inputStream = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.outputStream = new PrintWriter(socket.getOutputStream(), true);
            this.isConnected = true;
            this.inQueue = new LinkedList<>();
        } catch (IOException e) {
            e.printStackTrace();
            this.isConnected = false;
        }
    }

    /**
     * Client-side constructor: call connectServer() after creating.
     */
    public ClientHandler() {
        this.inQueue = new LinkedList<>();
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
            System.out.println("Connect failed to " + serverIP + ":" + port);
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

    public String getServerIP() {
        if (socket != null && !socket.isClosed()) {
            return socket.getInetAddress().getHostAddress();
        }
        return "";
    }

    public void startListening(Consumer<String> callback) {
        messageCallback = callback;
        if (listenerThread != null && listenerThread.isAlive()) return;
        isListening = true;
        listenerThread = new Thread(() -> {
            while (isListening && isConnected) {
                try {
                    String message = inputStream.readLine();
                    if (message == null) { isListening = false; break; }
                    Consumer<String> cb = messageCallback;
                    if (!message.isEmpty() && cb != null) cb.accept(message);
                } catch (IOException e) {
                    if (isListening) e.printStackTrace();
                    break;
                }
            }
        });
        listenerThread.setDaemon(true);
        listenerThread.start();
    }

    public void stopListening() {
        messageCallback = null;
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
        return "";
    }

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
            return response != null && response.equals("LOGIN_SUCCESS");
        }
        return false;
    }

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
        return false;
    }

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
        return isConnected;
    }

    /**
     * Requests the leaderboard from the server.
     * Returns a list of String arrays: [username, wins, losses, matchesPlayed, winRate]
     */
    public java.util.List<String[]> requestLeaderboard() {
        if (!isConnected) return null;
        sendMessage(Protocol.GET_LEADERBOARD);
        String response = receiveMessage();
        if (response == null || !response.startsWith("LEADERBOARD_SUCCESS:")) return null;
        String data = response.substring("LEADERBOARD_SUCCESS:".length());
        java.util.List<String[]> entries = new java.util.ArrayList<>();
        if (data.isEmpty()) return entries;
        for (String entry : data.split("\\|")) {
            entries.add(entry.split(",", 5));
        }
        return entries;
    }

    /**
     * Parses the server response
     * TODO: implement response routing once Protocol handling is defined
     */
    public void parseServerResponse(String response) {
        // TODO: parse and dispatch incoming server messages


        String[] parts = response.split(Protocol.DELIMITER);
        String command = parts[0];

        switch (command) {
            case Protocol.SUCCESS:
                System.out.println("ClientHandler Action successful.");
                break;
            case Protocol.ERROR:
                System.out.println("ClientHandler Error: " + (parts.length > 1 ? parts[1] : "Unknown error"));
                break;
            case Protocol.MATCH_FOUND:
                System.out.println("ClientHandler Match found Lobby ID: " + (parts.length > 1 ? parts[1] : "Unknown"));
                break;
            case Protocol.LOBBY_UPDATE:
                System.out.println("ClientHandler Lobby updated: " + (parts.length > 1 ? parts[1] : ""));
                break;
            case Protocol.DISCONNECT:
                System.out.println("ClientHandler Disconnected from server.");
                disconnect();
                break;
            default:
                System.out.println("ClientHandler Unknown command: " + command);
                break;
        }
    }


    public Player getPlayer() {
        return player;
    }

    /**
     * Runs the client handler thread.
     * Loops reading messages from the client and dispatches each to handleMessage().
     * Cleans up the connection when the client disconnects or an error occurs.
     */
    @Override
    public void run() {
        try {
            String message;
            while (isConnected && (message = inputStream.readLine()) != null) {
                handleMessage(message);
            }
        } catch (IOException e) {
            System.out.println("[ClientHandler] Connection lost: " + e.getMessage());
        } finally {
            disconnect();
        }
    }

    public java.util.List<String[]> requestQueueList() {
        if (!isConnected) return null;
        sendMessage(Protocol.GET_QUEUE_LIST);
        String response = receiveMessage();
        if (response == null || !response.startsWith(Protocol.QUEUE_LIST_DATA)) return null;
        java.util.List<String[]> entries = new java.util.ArrayList<>();
        String[] parts = response.split(Protocol.DELIMITER);
        for (int i = 1; i < parts.length; i++) {
            entries.add(parts[i].split(",", 3));
        }
        return entries;
    }

    public java.util.List<String[]> requestLobbyList() {
        System.out.println("[DEBUG] requestLobbyList called, isConnected: " + isConnected);
        if (!isConnected) return null;
        sendMessage(Protocol.GET_LOBBY_LIST);
        String response = receiveMessage();
        System.out.println("[DEBUG] response received: " + response);  // ← key line
        if (response == null || !response.startsWith(Protocol.LOBBY_LIST_DATA)) return null;

        java.util.List<String[]> entries = new java.util.ArrayList<>();
        String[] parts = response.split(Protocol.DELIMITER);
        for (int i = 1; i < parts.length; i++) {
            entries.add(parts[i].split(",", 4));
        }
        System.out.println("[DEBUG] entries parsed: " + entries.size());
        return entries;
    }

    /**
     * Parses an incoming message and routes it to the correct handler.
     * Expected format: COMMAND:arg1:arg2
     */
    private void handleMessage(String message) {
        String[] parts = message.split(":", 3);
        String command = parts[0];

        switch (command) {
            case Protocol.LOGIN:
                handleLogin(parts);
                break;
            case Protocol.REGISTER:
                handleRegister(parts);
                break;
            case Protocol.DISCONNECT:
                disconnect();
                break;
            case Protocol.GET_LEADERBOARD:
                handleGetLeaderboard();
                break;
            case Protocol.GET_LOBBY_LIST:
                handleGetLobbyList();
                break;
            case Protocol.GET_QUEUE_LIST:
                handleGetQueueList();
                break;
            case Protocol.JOIN_QUEUE:
                handleJoinQueue(parts);
                break;
            case Protocol.GAME_MOVE:
                handleGameMove(parts);
                break;
            case Protocol.LEAVE_QUEUE:
                handleLeaveQueue();
                break;
            case Protocol.CREATE_LOBBY:
                handleCreateLobby(parts);
                break;
            case Protocol.JOIN_PRIVATE_LOBBY:
                handleJoinLobby(parts);
                break;
            case Protocol.LEAVE_LOBBY:
                handleLeaveLobby();
                break;
            case Protocol.KICK_PLAYER:
                handleKickPlayer(parts);
                break;
            default:
                sendMessage(Protocol.ERROR + ":Unknown command: " + command);
        }
    }

    /**
     * Handles a LOGIN request.
     * Authenticates against the database and responds with player stats on success.
     * Response format: LOGIN_SUCCESS:username:wins:losses:matchesPlayed:winRate
     */
    private void handleLogin(String[] parts) {
        if (parts.length < 3) {
            sendMessage("LOGIN_FAIL:Invalid request format");
            return;
        }
        String username = parts[1];
        String password = parts[2];

        if (database.authenticateUser(username, password)) {
            // Deregister any existing connection for this username so MATCH_FOUND reaches the new handler
            for (ClientHandler existing : server.getConnectedClients()) {
                if (existing != this && existing.getPlayer() != null &&
                        existing.getPlayer().getUsername().equals(username)) {
                    existing.player = null;
                }
            }
            this.player = database.getUserData(username);
            if (player != null) {
                sendMessage("LOGIN_SUCCESS:" + username + ":"
                        + player.getWins() + ":"
                        + player.getLosses() + ":"
                        + player.getMatchesPlayed() + ":"
                        + player.getWinRate());
            } else {
                sendMessage("LOGIN_FAIL:User data not found");
            }
        } else {
            sendMessage("LOGIN_FAIL:Invalid credentials");
        }
    }

    /**
     * Handles a REGISTER request.
     * Creates a new user in the database.
     * Response format: REGISTER_SUCCESS or REGISTER_FAIL:reason
     */
    private void handleRegister(String[] parts) {
        if (parts.length < 3) {
            sendMessage("REGISTER_FAIL:Invalid request format");
            return;
        }
        String username = parts[1];
        String password = parts[2];

        if (database.registerUser(username, password)) {
            sendMessage("REGISTER_SUCCESS");
        } else {
            sendMessage("REGISTER_FAIL:Username already taken");
        }
    }

    /**
     * Handles a GET_LEADERBOARD request.
     * Response format: LEADERBOARD_SUCCESS:user1,wins,losses,matches,winRate|user2,...
     */
    private void handleGetLeaderboard() {
        java.util.List<Player> leaderboard = database.getLeaderboard(20);
        StringBuilder sb = new StringBuilder("LEADERBOARD_SUCCESS:");
        for (int i = 0; i < leaderboard.size(); i++) {
            if (i > 0) sb.append("|");
            Player p = leaderboard.get(i);
            sb.append(p.getUsername()).append(",")
              .append(p.getWins()).append(",")
              .append(p.getLosses()).append(",")
              .append(p.getMatchesPlayed()).append(",")
              .append(p.getWinRate());
        }
        sendMessage(sb.toString());
    }

    /*
     * Handles a GET_QUEUE_LIST request.
     * Response format: QUEUE_LIST_DATA:username,wins,gameType:username,wins,gameType:...
     */
    private void handleGetQueueList() {
        java.util.List<String[]> entries = server.getMatchmakingQueue().getQueueEntries();
        StringBuilder sb = new StringBuilder(Protocol.QUEUE_LIST_DATA);
        for (String[] entry : entries) {
            sb.append(Protocol.DELIMITER).append(entry[0]).append(",").append(entry[1]).append(",").append(entry[2]);
        }
        sendMessage(sb.toString());
    }

    /*
    * Handles a GET_LOBBY_LIST request.
    * Response format: LOBBY_LIST_DATA|lobbyID,username,wins,gameType|...
    */
    private void handleGetLobbyList() {
        List<Lobby> lobbies = server.getLobbyManager().getAllLobbies();
        StringBuilder sb = new StringBuilder(Protocol.LOBBY_LIST_DATA);

        for (Lobby lobby : lobbies) {
            for (String username : lobby.getPlayers()) {
                Player p = database.getUserData(username);
                int wins = (p != null) ? p.getWins() : 0;
                sb.append(Protocol.DELIMITER).append(lobby.getLobbyID()).append(",").append(username).append(",").append(wins).append(",").append(lobby.getGameType());
            }
        }
        sendMessage(sb.toString());
    }

    private void handleJoinQueue(String[] parts) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String gameType = (parts.length > 1) ? parts[1] : "default";
        boolean added = server.getMatchmakingQueue().addToQueue(player, gameType);
        if (added) {
            sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Joined queue");
            server.processMatchmakingQueue();
        } else {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Already in queue");
        }
    }

    private void handleGameMove(String[] parts) {
        if (player == null || parts.length < 3) return;
        int lobbyID;
        try {
            lobbyID = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            return;
        }
        String moveData = parts[2];
        Lobby lobby = server.getLobbyManager().getLobby(lobbyID);
        if (lobby == null) return;
        for (String username : lobby.getPlayers()) {
            if (!username.equals(player.getUsername())) {
                ClientHandler opponent = server.getHandlerForPlayer(username);
                if (opponent != null) {
                    opponent.sendMessage(Protocol.GAME_MOVE + Protocol.DELIMITER + lobbyID + Protocol.DELIMITER + moveData);
                }
                break;
            }
        }
    }

    private void handleLeaveQueue() {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        boolean removed = server.getMatchmakingQueue().removeFromQueue(player.getUsername());
        if (removed) {
            sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Left queue");
        } else {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not in queue");
        }
    }

    private void handleCreateLobby(String[] parts) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        if (parts.length < 3) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid request format");
            return;
        }
        String lobbyName = parts[1];
        int maxPlayers;
        try {
            maxPlayers = Integer.parseInt(parts[2]);
        } catch (NumberFormatException e) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid player count");
            return;
        }

        Lobby lobby = server.getLobbyManager().createPrivateLobby(lobbyName, player.getUsername(), maxPlayers, "default");

        if (lobby != null) {
            sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Lobby created:" + lobby.getLobbyID());
            server.lobbyUpdate();
        } else {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Failed to create lobby");
        }
    }

    private void handleJoinLobby(String[] parts) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        if (parts.length < 2) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid request format");
            return;
        }
        int lobbyID;
        try {
            lobbyID = Integer.parseInt(parts[1]);
        } catch (NumberFormatException e) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid lobby ID");
            return;
        }
        Lobby lobby = server.getLobbyManager().getLobby(lobbyID);
        if (lobby == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Lobby not found");
            return;
        }
        boolean joined = lobby.addPlayer(player.getUsername());
        if (joined) {
            sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Joined lobby:" + lobbyID);
            server.lobbyUpdate();
        } else {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Could not join lobby");
        }
    }

    private void handleLeaveLobby() {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        server.getLobbyManager().removePlayerFromAllLobbies(player.getUsername());
        sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Left lobby");
        server.lobbyUpdate();
    }

    private void handleKickPlayer(String[] parts) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        if (parts.length < 3) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid request format");
            return;
        }
        String targetUsername = parts[1];
        int lobbyID;
        try {
            lobbyID = Integer.parseInt(parts[2]);
        } catch (NumberFormatException e) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid lobby ID");
            return;
        }
        boolean kicked = server.getLobbyManager().kickPlayerFromLobby(lobbyID, targetUsername, player.getUsername());
        if (kicked) {
            sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Player kicked");
            server.lobbyUpdate();
        } else {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Could not kick player");
        }
    }


}
