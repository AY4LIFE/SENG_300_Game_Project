package ca.ucalgary.seng300;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LobbyManager {

    private Map<Integer, Lobby> lobbies;

    private int nextLobbyID;

    public LobbyManager(){
        this.lobbies = new HashMap<>();
        this.nextLobbyID = 1;
    }

    public Lobby createPrivateLobby(String lobbyName, String hostUsername, int maxPlayers) {
        int id = nextLobbyID++;
        Lobby lobby = new Lobby(id, lobbyName, hostUsername, maxPlayers, true);
        lobby.addPlayer(hostUsername);
        lobbies.put(id, lobby);
        return lobby;
    }

    public void deleteLobby(int lobbyID){
        lobbies.remove(lobbyID);
    }

    public Lobby getLobby(int lobbyID){
        return lobbies.get(lobbyID);
    }

    public List<Lobby> getallLobbyList() {
        return new ArrayList<>(lobbies.values());
    }

}
