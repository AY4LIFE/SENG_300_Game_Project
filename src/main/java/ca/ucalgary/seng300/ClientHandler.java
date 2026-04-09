package ca.ucalgary.seng300;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

import javafx.application.Platform;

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

    /** Client only: single reader thread demultiplexes async pushes from synchronous RPC replies. */
    private final BlockingQueue<String> syncInboundLines = new LinkedBlockingQueue<>();
    private volatile Consumer<String> asyncMatchFoundHandler;
    private volatile Consumer<String> asyncGameMoveHandler;
    private Thread clientInboundReaderThread;
    private volatile boolean clientInboundReaderStop;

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
            startClientInboundReaderAfterConnect();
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
        stopClientInboundReader();
        syncInboundLines.clear();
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

    private void startClientInboundReaderAfterConnect() {
        if (server != null) {
            return;
        }
        stopClientInboundReader();
        syncInboundLines.clear();
        clientInboundReaderStop = false;
        clientInboundReaderThread = new Thread(this::runClientInboundReader, "client-net-inbound");
        clientInboundReaderThread.setDaemon(true);
        clientInboundReaderThread.start();
    }

    private void stopClientInboundReader() {
        clientInboundReaderStop = true;
        if (clientInboundReaderThread != null) {
            clientInboundReaderThread.interrupt();
            clientInboundReaderThread = null;
        }
    }

    private void runClientInboundReader() {
        try {
            while (!clientInboundReaderStop && isConnected && server == null && inputStream != null) {
                String line = inputStream.readLine();
                if (line == null) {
                    break;
                }
                if (line.isEmpty()) {
                    continue;
                }
                if (line.startsWith(Protocol.LOBBY_UPDATE)) {
                    continue;
                }
                if (line.startsWith(Protocol.MATCH_FOUND)) {
                    Consumer<String> h = asyncMatchFoundHandler;
                    if (h != null) {
                        Platform.runLater(() -> h.accept(line));
                    }
                    continue;
                }
                if (line.startsWith(Protocol.GAME_MOVE)) {
                    Consumer<String> h = asyncGameMoveHandler;
                    if (h != null) {
                        Platform.runLater(() -> h.accept(line));
                    }
                    continue;
                }
                syncInboundLines.offer(line);
            }
        } catch (IOException e) {
            if (!clientInboundReaderStop) {
                e.printStackTrace();
            }
        } finally {
            isConnected = false;
        }
    }

    public void setAsyncMatchFoundHandler(Consumer<String> handler) {
        this.asyncMatchFoundHandler = handler;
    }

    public void setAsyncGameMoveHandler(Consumer<String> handler) {
        this.asyncGameMoveHandler = handler;
    }

    public String getServerIP() {
        if (socket != null && !socket.isClosed()) {
            return socket.getInetAddress().getHostAddress();
        }
        return "";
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
     * Reads the next synchronous reply from the server. Async lines ({@link Protocol#LOBBY_UPDATE},
     * {@link Protocol#MATCH_FOUND}, {@link Protocol#GAME_MOVE}) are handled by the inbound reader and never
     * returned here (client mode only).
     */
    public String receiveReplyLine() {
        if (server != null || inputStream == null) {
            return "";
        }
        try {
            while (true) {
                String line = syncInboundLines.poll(250, TimeUnit.MILLISECONDS);
                if (line != null) {
                    return line;
                }
                if (!isConnected && syncInboundLines.isEmpty()) {
                    return "";
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "";
    }

    /**
     * Sends a login request to the server
     */
    public boolean sendLoginRequest(String username, String password) {
        if (isConnected) {
            sendMessage(Protocol.LOGIN + Protocol.DELIMITER + username + Protocol.DELIMITER + password);
            String response = receiveReplyLine();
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
            String response = receiveReplyLine();
            return response != null && response.equals("LOGIN_SUCCESS");
        }
        return false;
    }

    /**
     * Requests to join a lobby by id. Waits for the server response.
     *
     * @return true if the server replied with SUCCESS
     */
    public boolean requestLobbyJoin(int lobbyID) {
        if (!isConnected) {
            return false;
        }
        sendMessage(Protocol.JOIN_LOBBY + Protocol.DELIMITER + lobbyID);
        String response = receiveReplyLine();
        return response != null && response.startsWith(Protocol.SUCCESS);
    }

    /**
     * Creates a lobby on the server. Message format: CREATE_LOBBY:name:maxPlayers:gameType
     * (lobby name must not contain ':').
     *
     * @return the new lobby id, or -1 on failure
     */
    public int sendCreateLobbyRequest(String lobbyName, int maxPlayers, String gameType) {
        if (!isConnected || lobbyName == null || gameType == null) {
            return -1;
        }
        String safeName = lobbyName.replace(":", "_");
        sendMessage(Protocol.CREATE_LOBBY + Protocol.DELIMITER + safeName + Protocol.DELIMITER + maxPlayers
                + Protocol.DELIMITER + gameType);
        String response = receiveReplyLine();
        if (response == null || !response.startsWith(Protocol.SUCCESS)) {
            return -1;
        }
        // SUCCESS:Lobby created:123
        String[] parts = response.split(Protocol.DELIMITER, 3);
        if (parts.length >= 3 && "Lobby created".equals(parts[1])) {
            try {
                return Integer.parseInt(parts[2].trim());
            } catch (NumberFormatException e) {
                return -1;
            }
        }
        return -1;
    }

    /**
     * Joins the matchmaking queue ({@code Checkers} or {@code Connect4}).
     */
    public boolean joinMatchmakingQueue(String gameType) {
        if (isConnected) {
            String gt = (gameType == null || gameType.isEmpty()) ? "Checkers" : gameType;
            sendMessage(Protocol.JOIN_QUEUE + Protocol.DELIMITER + gt);
            String response = receiveReplyLine();
            return response != null && response.startsWith(Protocol.SUCCESS);
        }
        return false;
    }

    /** Joins the Checkers matchmaking queue (default game type). */
    public boolean joinMatchmakingQueue() {
        return joinMatchmakingQueue("Checkers");
    }

    /**
     * Leaves the matchmaking queue
     */
    public boolean leaveMatchmakingQueue() {
        if (isConnected) {
            sendMessage(Protocol.LEAVE_QUEUE);
            String response = receiveReplyLine();
            return response != null && response.startsWith(Protocol.SUCCESS);
        }
        return false;
    }

    /**
     * Leaves the current lobby (all lobbies for this user).
     */
    public boolean sendLeaveLobbyRequest() {
        if (!isConnected) {
            return false;
        }
        sendMessage(Protocol.LEAVE_LOBBY);
        String response = receiveReplyLine();
        return response != null && response.startsWith(Protocol.SUCCESS);
    }

    /**
     * Host starts the game for a lobby (min 2 players).
     */
    public boolean sendStartGame(int lobbyId) {
        if (!isConnected) {
            return false;
        }
        sendMessage(Protocol.START_GAME + Protocol.DELIMITER + lobbyId);
        String response = receiveReplyLine();
        return response != null && response.startsWith(Protocol.SUCCESS);
    }

    /**
     * Full lobby state for members only.
     */
    public LobbyDetailsSnapshot requestLobbyDetails(int lobbyId) {
        if (!isConnected) {
            return null;
        }
        sendMessage(Protocol.GET_LOBBY_DETAILS + Protocol.DELIMITER + lobbyId);
        String response = receiveReplyLine();
        if (response == null || !response.startsWith(Protocol.LOBBY_DETAILS_DATA)) {
            return null;
        }
        String[] p = response.split(":", 8);
        if (p.length < 8) {
            return null;
        }
        try {
            int id = Integer.parseInt(p[1].trim());
            String name = p[2];
            String host = p[3];
            int max = Integer.parseInt(p[4].trim());
            String gt = p[5];
            boolean started = Boolean.parseBoolean(p[6].trim());
            String membersPart = p[7];
            List<String> members = new ArrayList<>();
            if (!membersPart.isEmpty()) {
                for (String m : membersPart.split("\\|")) {
                    if (!m.isEmpty()) {
                        members.add(m);
                    }
                }
            }
            return new LobbyDetailsSnapshot(id, name, host, max, gt, started, members);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Kicks a player from a lobby
     */
    public boolean kickPlayer(String username, int lobbyId) {
        if (isConnected) {
            sendMessage(Protocol.KICK_PLAYER + Protocol.DELIMITER + username + Protocol.DELIMITER + lobbyId);
            String response = receiveReplyLine();
            return response != null && response.startsWith(Protocol.SUCCESS);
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
        String response = receiveReplyLine();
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
            if (server != null) {
                server.removeClient(this);
            }
            disconnect();
        }
    }

    public java.util.List<String[]> requestLobbyList() {
        if (!isConnected) return null;
        sendMessage(Protocol.GET_LOBBY_LIST);
        String response = receiveReplyLine();
        if (response == null || !response.startsWith(Protocol.LOBBY_LIST_DATA)) return null;

        java.util.List<String[]> entries = new java.util.ArrayList<>();
        String[] parts = response.split(Protocol.DELIMITER);
        for (int i = 1; i < parts.length; i++) {
            entries.add(parts[i].split(",", 4));
        }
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
            case Protocol.GET_LOBBY_DETAILS:
                handleGetLobbyDetails(message);
                break;
            case Protocol.START_GAME:
                handleStartGame(message);
                break;
            case Protocol.JOIN_QUEUE:
                handleJoinQueue(message);
                break;
            case Protocol.LEAVE_QUEUE:
                handleLeaveQueue();
                break;
            case Protocol.CREATE_LOBBY:
                handleCreateLobby(message);
                break;
            case Protocol.JOIN_PRIVATE_LOBBY:
            case Protocol.JOIN_LOBBY:
                handleJoinLobby(message);
                break;
            case Protocol.LEAVE_LOBBY:
                handleLeaveLobby();
                break;
            case Protocol.KICK_PLAYER:
                handleKickPlayer(parts);
                break;
            case Protocol.SEND_LOBBY_CHAT:
                handleSendLobbyChat(message);
                break;
            case Protocol.GET_LOBBY_CHAT:
                handleGetLobbyChat(message);
                break;
            case Protocol.FORFEIT_GAME:
                handleForfeitGame(message);
                break;
            case Protocol.GAME_OVER:
                handleGameOver(message);
                break;
            case Protocol.GET_PLAYER_STATS:
                handleGetPlayerStats();
                break;
            case Protocol.GAME_MOVE:
                handleRelayGameMove(message);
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

    /**
     * Relays a move to the other member of the same lobby (used for online Checkers / Connect4).
     */
    private void handleRelayGameMove(String message) {
        if (player == null || server == null) {
            return;
        }
        String[] parts = message.split(Protocol.DELIMITER, 3);
        if (parts.length < 3) {
            return;
        }
        int lobbyID;
        try {
            lobbyID = Integer.parseInt(parts[1].trim());
        } catch (NumberFormatException e) {
            return;
        }
        String moveData = parts[2];
        Lobby lobby = server.getLobbyManager().getLobby(lobbyID);
        if (lobby == null || !lobby.getPlayers().contains(player.getUsername())) {
            return;
        }
        for (String username : lobby.getPlayers()) {
            if (!username.equals(player.getUsername())) {
                for (ClientHandler peer : server.getConnectedClients()) {
                    if (peer.getPlayer() != null && peer.getPlayer().getUsername().equals(username)) {
                        peer.sendMessage(Protocol.GAME_MOVE + Protocol.DELIMITER + lobbyID + Protocol.DELIMITER + moveData);
                        break;
                    }
                }
                break;
            }
        }
    }

    private void handleJoinQueue(String message) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String gameType = "Checkers";
        String[] p = message.split(Protocol.DELIMITER, 2);
        if (p.length >= 2 && !p[1].isEmpty()) {
            gameType = p[1].trim();
        }
        boolean added = server.getMatchmakingQueue().addToQueue(player, gameType);
        if (added) {
            sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Joined queue");
            server.processMatchmakingQueue();
        } else {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Already in queue");
        }
    }

    /**
     * GET_LOBBY_DETAILS:lobbyId — only members receive data.
     */
    private void handleGetLobbyDetails(String message) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String[] p = message.split(Protocol.DELIMITER, 2);
        if (p.length < 2) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid request");
            return;
        }
        int lobbyId;
        try {
            lobbyId = Integer.parseInt(p[1].trim());
        } catch (NumberFormatException e) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid lobby ID");
            return;
        }
        Lobby lobby = server.getLobbyManager().getLobby(lobbyId);
        if (lobby == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Lobby not found");
            return;
        }
        if (!lobby.getPlayers().contains(player.getUsername())) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not in this lobby");
            return;
        }
        String safeName = lobby.getLobbyName().replace(":", "_");
        String membersJoined = String.join("|", lobby.getPlayers());
        String payload = Protocol.LOBBY_DETAILS_DATA + Protocol.DELIMITER + lobby.getLobbyID()
                + Protocol.DELIMITER + safeName
                + Protocol.DELIMITER + lobby.getHostUsername()
                + Protocol.DELIMITER + lobby.getMaxPlayers()
                + Protocol.DELIMITER + lobby.getGameType()
                + Protocol.DELIMITER + lobby.isStarted()
                + Protocol.DELIMITER + membersJoined;
        sendMessage(payload);
    }

    /**
     * START_GAME:lobbyId — host only.
     */
    private void handleStartGame(String message) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String[] p = message.split(Protocol.DELIMITER, 2);
        if (p.length < 2) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid request");
            return;
        }
        int lobbyId;
        try {
            lobbyId = Integer.parseInt(p[1].trim());
        } catch (NumberFormatException e) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid lobby ID");
            return;
        }
        Lobby lobby = server.getLobbyManager().getLobby(lobbyId);
        if (lobby == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Lobby not found");
            return;
        }
        if (!lobby.getHostUsername().equals(player.getUsername())) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Only the host can start");
            return;
        }
        if (lobby.isStarted()) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Game already started");
            return;
        }
        if (lobby.getPlayerCount() < 2) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Need at least 2 players");
            return;
        }
        lobby.setStarted(true);
        sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Game started");
        server.lobbyUpdate();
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

    /**
     * CREATE_LOBBY:lobbyName:maxPlayers:gameType (name must not contain ':')
     */
    private void handleCreateLobby(String message) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String[] parts = message.split(Protocol.DELIMITER, 4);
        if (parts.length < 4) {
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
        String gameType = parts[3];
        if (maxPlayers < Protocol.MIN_LOBBY_PLAYERS || maxPlayers > Protocol.MAX_LOBBY_PLAYERS) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER
                    + "Lobby size must be " + Protocol.MIN_LOBBY_PLAYERS + " for now");
            return;
        }

        server.getLobbyManager().removePlayerFromAllLobbies(player.getUsername());
        Lobby lobby = server.getLobbyManager().createPrivateLobby(lobbyName, player.getUsername(), maxPlayers, gameType);

        if (lobby != null) {
            server.printLobbyCreated(lobby);
            sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Lobby created:" + lobby.getLobbyID());
            server.lobbyUpdate();
        } else {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Failed to create lobby");
        }
    }

    /**
     * JOIN_LOBBY or JOIN_PRIVATE_LOBBY:lobbyId
     */
    private void handleJoinLobby(String message) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String[] parts = message.split(Protocol.DELIMITER, 2);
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
        server.getLobbyManager().removePlayerFromAllLobbies(player.getUsername());
        lobby = server.getLobbyManager().getLobby(lobbyID);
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

    /**
     * SEND_LOBBY_CHAT:lobbyId:message
     */
    private void handleSendLobbyChat(String message) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String[] p = message.split(Protocol.DELIMITER, 3);
        if (p.length < 3) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid chat message");
            return;
        }
        int lobbyId;
        try {
            lobbyId = Integer.parseInt(p[1].trim());
        } catch (NumberFormatException e) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid lobby ID");
            return;
        }
        String chatText = p[2].trim();
        if (chatText.isEmpty()) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Empty message");
            return;
        }
        Lobby lobby = server.getLobbyManager().getLobby(lobbyId);
        if (lobby == null || !lobby.getPlayers().contains(player.getUsername())) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not in this lobby");
            return;
        }
        server.appendLobbyChatLine(lobbyId, player.getUsername(), chatText);
        sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Chat sent");
    }

    /**
     * GET_LOBBY_CHAT:lobbyId
     */
    private void handleGetLobbyChat(String message) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String[] p = message.split(Protocol.DELIMITER, 2);
        if (p.length < 2) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid request");
            return;
        }
        int lobbyId;
        try {
            lobbyId = Integer.parseInt(p[1].trim());
        } catch (NumberFormatException e) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid lobby ID");
            return;
        }
        Lobby lobby = server.getLobbyManager().getLobby(lobbyId);
        if (lobby == null || !lobby.getPlayers().contains(player.getUsername())) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not in this lobby");
            return;
        }
        String payload = server.getLobbyChatPayload(lobbyId);
        sendMessage(Protocol.LOBBY_CHAT_DATA + Protocol.DELIMITER + payload);
    }

    /**
     * FORFEIT_GAME:lobbyId — 2-player: other player wins; updates MongoDB stats; lobby returns to waiting.
     */
    private void handleForfeitGame(String message) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String[] p = message.split(Protocol.DELIMITER, 2);
        if (p.length < 2) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid request");
            return;
        }
        int lobbyId;
        try {
            lobbyId = Integer.parseInt(p[1].trim());
        } catch (NumberFormatException e) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid lobby ID");
            return;
        }
        Lobby lobby = server.getLobbyManager().getLobby(lobbyId);
        if (lobby == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Lobby not found");
            return;
        }
        if (!lobby.getPlayers().contains(player.getUsername())) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not in this lobby");
            return;
        }
        if (!lobby.isStarted()) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "No active game in this lobby");
            return;
        }
        String forfeiter = player.getUsername();
        String winner = null;
        for (String u : lobby.getPlayers()) {
            if (!u.equals(forfeiter)) {
                winner = u;
                break;
            }
        }
        if (winner == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "No opponent to award win");
            return;
        }
        database.updateUserStats(forfeiter, false);
        database.updateUserStats(winner, true);
        lobby.setStarted(false);
        server.appendLobbyChatLine(lobbyId, "__SYSTEM__", "GAME_FORFEIT;" + winner + ";" + forfeiter);
        sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Forfeited");
        server.lobbyUpdate();
    }

    private void handleGameOver(String message) {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        String[] p = message.split(Protocol.DELIMITER, 3);
        if (p.length < 3) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid request");
            return;
        }
        int lobbyId;
        try {
            lobbyId = Integer.parseInt(p[1].trim());
        } catch (NumberFormatException e) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Invalid lobby ID");
            return;
        }
        String winnerUsername = p[2].trim();
        Lobby lobby = server.getLobbyManager().getLobby(lobbyId);
        if (lobby == null || !lobby.isStarted()) {
            // Already resolved (other player sent GAME_OVER first) — still a success.
            sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Already resolved");
            return;
        }
        if (!lobby.getPlayers().contains(player.getUsername())) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not in this lobby");
            return;
        }
        if (!winnerUsername.isEmpty()) {
            String loserUsername = null;
            for (String u : lobby.getPlayers()) {
                if (!u.equals(winnerUsername)) {
                    loserUsername = u;
                    break;
                }
            }
            if (loserUsername != null) {
                database.updateUserStats(winnerUsername, true);
                database.updateUserStats(loserUsername, false);
            }
        }
        lobby.setStarted(false);
        server.lobbyUpdate();
        sendMessage(Protocol.SUCCESS + Protocol.DELIMITER + "Game recorded");
    }

    private void handleGetPlayerStats() {
        if (player == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "Not logged in");
            return;
        }
        Player p = database.getUserData(player.getUsername());
        if (p == null) {
            sendMessage(Protocol.ERROR + Protocol.DELIMITER + "User not found");
            return;
        }
        sendMessage(Protocol.PLAYER_STATS_DATA + Protocol.DELIMITER + p.getWins() + Protocol.DELIMITER
                + p.getLosses() + Protocol.DELIMITER + p.getMatchesPlayed() + Protocol.DELIMITER + p.getWinRate());
    }

    /**
     * Sends a lobby chat line (must be a lobby member).
     */
    public boolean sendLobbyChatMessage(int lobbyId, String text) {
        if (!isConnected || text == null || text.trim().isEmpty()) {
            return false;
        }
        String safe = text.trim().replace(Protocol.DELIMITER, " ");
        sendMessage(Protocol.SEND_LOBBY_CHAT + Protocol.DELIMITER + lobbyId + Protocol.DELIMITER + safe);
        String r = receiveReplyLine();
        return r != null && r.startsWith(Protocol.SUCCESS);
    }

    /**
     * Returns chat lines as {@code username|message}; empty if none or error.
     */
    public java.util.List<String> requestLobbyChatLines(int lobbyId) {
        if (!isConnected) {
            return java.util.Collections.emptyList();
        }
        sendMessage(Protocol.GET_LOBBY_CHAT + Protocol.DELIMITER + lobbyId);
        String r = receiveReplyLine();
        if (r == null || !r.startsWith(Protocol.LOBBY_CHAT_DATA + Protocol.DELIMITER)) {
            return java.util.Collections.emptyList();
        }
        String payload = r.substring((Protocol.LOBBY_CHAT_DATA + Protocol.DELIMITER).length());
        if (payload.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        return java.util.Arrays.asList(payload.split("~"));
    }

    /**
     * Reports a natural game-over result to the server. Idempotent — safe to call from both players.
     */
    public boolean sendGameOver(int lobbyId, String winnerUsername) {
        if (!isConnected) {
            return false;
        }
        String safeWinner = (winnerUsername == null) ? "" : winnerUsername;
        sendMessage(Protocol.GAME_OVER + Protocol.DELIMITER + lobbyId + Protocol.DELIMITER + safeWinner);
        String resp = receiveReplyLine();
        return resp != null && resp.startsWith(Protocol.SUCCESS);
    }

    public boolean sendForfeitGame(int lobbyId) {
        if (!isConnected) {
            return false;
        }
        sendMessage(Protocol.FORFEIT_GAME + Protocol.DELIMITER + lobbyId);
        String resp = receiveReplyLine();
        return resp != null && resp.startsWith(Protocol.SUCCESS);
    }

    /**
     * Refreshes {@code target} from the database (wins, losses, matches, win rate).
     */
    public boolean syncPlayerStats(Player target) {
        if (target == null || !isConnected) {
            return false;
        }
        sendMessage(Protocol.GET_PLAYER_STATS);
        String r = receiveReplyLine();
        if (r == null) {
            return false;
        }
        String prefix = Protocol.PLAYER_STATS_DATA + Protocol.DELIMITER;
        if (!r.startsWith(prefix)) {
            return false;
        }
        String payload = r.substring(prefix.length()).trim();
        String[] tok = payload.split(Protocol.DELIMITER, -1);
        if (tok.length < 4) {
            return false;
        }
        String rateStr = tok[3];
        for (int i = 4; i < tok.length; i++) {
            rateStr += Protocol.DELIMITER + tok[i];
        }
        try {
            target.setWins(Integer.parseInt(tok[0].trim()));
            target.setLosses(Integer.parseInt(tok[1].trim()));
            target.setMatchesPlayed(Integer.parseInt(tok[2].trim()));
            target.setWinRate(Double.parseDouble(rateStr.trim()));
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }


}
