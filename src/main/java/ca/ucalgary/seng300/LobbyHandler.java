package ca.ucalgary.seng300;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class LobbyHandler {

    private Lobby currentLobby;
    private ClientHandler  clientHandler;
    private Player player;
    private boolean inQueue;

    public LobbyHandler(Lobby lobby, ClientHandler clientHandler){
        this.currentLobby = null;
        this.clientHandler = clientHandler;
        this.inQueue = false;
        this.player = player;
    }

    /**
     * Sends a request to the server to create a new private lobby, returning false if already in one.
     */
    public boolean createPrivateLobby(String lobbyName, int maxPlayer){
        if (currentLobby != null){
            return false;
        }
        String message = Protocol.CREATE_LOBBY
                + Protocol.DELIMITER + lobbyName
                + Protocol.DELIMITER + maxPlayer;
        clientHandler.sendMessage(message);
        return true;
    }

    /**
     * Sends a request to join an existing lobby by ID, returning false if already in a lobby.
     */
    public boolean joinLobby(int lobbyID){
        if (currentLobby != null){
            return false;
        }
        String message = Protocol.JOIN_PRIVATE_LOBBY
                + Protocol.DELIMITER + lobbyID;
        clientHandler.sendMessage(message);
        return true;
    }

    /**
     * Sends a request to the server to leave the current lobby.
     */
    public void leaveLobby(){
        if (currentLobby == null){
            return;
        }
        String message = Protocol.LEAVE_LOBBY + Protocol.DELIMITER + currentLobby.getLobbyID();
        clientHandler.sendMessage(message);
    }

    /**
     * Returns the lobby the player is currently in, or null if not in one.
     */
    public Lobby getCurrentLobby(){
        return currentLobby;
    }

    /**
     * Prints the current lobby information to the console, or a message if not in a lobby.
     */
    public void displayLobbyInfo(){
        if (currentLobby == null){
            System.out.println("No current lobby");
            return;
        }
        System.out.println("Current Lobby: " + currentLobby);
    }

    /**
     * Sends a request to join the matchmaking queue, returning false if already queued.
     */
    public boolean joinMatchmaking(){
        if (inQueue){
            return false;
        }
        clientHandler.sendMessage(Protocol.JOIN_QUEUE);
        inQueue = true;
        return true;
    }

    /**
     * Sends a request to leave the matchmaking queue, returning false if not currently queued.
     */
    public boolean leaveMatchmaking(){
        if (!inQueue){
            return false;
        }
        clientHandler.sendMessage(Protocol.LEAVE_QUEUE);
        inQueue = false;
        return true;
    }

    /**
     * Sends a request to kick the specified player from the current lobby.
     */
    public boolean kickPlayer(String username){
        if (currentLobby == null){
            return false;
        }
        String message = Protocol.KICK_PLAYER  +
                Protocol.DELIMITER + username+
                Protocol.DELIMITER + currentLobby.getLobbyID();
        clientHandler.sendMessage(message);
        return true;
    }

    /**
     * Returns true if the player is currently in the matchmaking queue.
     */
    public boolean isInQueue(){
        return inQueue;
    }

    /**
     * Sends a request to the server to retrieve and display the current lobby status.
     */
    public void notifyLobbyUpdate(){
        if (currentLobby == null){
            System.out.println("No current lobby");
            return;
        }
        String message = Protocol.LOBBY_UPDATE +
                Protocol.DELIMITER + player;
        clientHandler.sendMessage(message);
    }

    /**
     * Called when the server confirms a match has been found and prints the lobby ID.
     */
    public void onMatchFound(int lobbyID){
        System.out.println("Match found: " + lobbyID + " ... Starting Game");
    }

    public void requestLobbyList() {
        clientHandler.sendMessage(Protocol.GET_LOBBY_LIST);
    }
}

