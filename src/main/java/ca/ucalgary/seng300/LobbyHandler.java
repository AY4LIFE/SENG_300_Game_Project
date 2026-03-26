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

}

