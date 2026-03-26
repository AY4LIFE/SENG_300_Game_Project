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

    public boolean joinLobby(int lobbyID){
        if (currentLobby != null){
            return false;
        }
        String message = Protocol.JOIN_PRIVATE_LOBBY
                + Protocol.DELIMITER + lobbyID;
        clientHandler.sendMessage(message);
        return true;
    }

    public void leaveLobby(){
        if (currentLobby != null){
            return;
        }
        String message = Protocol.LEAVE_LOBBY + currentLobby.getLobbyID();
        clientHandler.sendMessage(message);
    }

    public Lobby getCurrentLobby(){
        return currentLobby;
    }

    public void displayLobbyInfo(){
        if (currentLobby == null){
            System.out.println("No current lobby");
            return;
        }
        System.out.println("Current Lobby: " + currentLobby);
    }

    public boolean joinMatchmaking(){
        if (inQueue){
            return false;
        }
        clientHandler.sendMessage(Protocol.JOIN_QUEUE);
        inQueue = true;
        return true;
    }

    public boolean leaveMatchmaking(){
        if (inQueue){
            return false;
        }
        clientHandler.sendMessage(Protocol.LEAVE_QUEUE);
        inQueue = false;
        return true;
    }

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

    public boolean isInQueue(){
        return inQueue;
    }

    public void notifyLobbyUpdate(){
        if (currentLobby == null){
            System.out.println("No current lobby");
            return;
        }
        String message = Protocol.LOBBY_UPDATE +
                Protocol.DELIMITER + player.;
        clientHandler.sendMessage(message);
    }

    public void onMatchFound(int lobbyID){
        System.out.println("Match found: " + lobbyID + " ... Starting Game");

    }
}

