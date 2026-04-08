package ca.ucalgary.seng300;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 * LobbyManager.java
 * Manages active lobbies on the server.
 * TODO: implement full lobby creation, lookup, and removal logic.
 */
public class LobbyManager {

    private final HashMap<Integer, Lobby> lobbies;
    private List<Lobby> activeLobbies = new ArrayList<>();

    private int nextLobbyID;

    /**
     * Constructs a LobbyManager with an empty lobby map and starting ID of 1.
     */
    public LobbyManager(){
        this.lobbies = new HashMap<>();
        this.nextLobbyID = 1;
    }

    /**
     * Creates a new private lobby, adds the host as the first player, and registers it.
     */
    public Lobby createPrivateLobby(String lobbyName, String hostUsername, int maxPlayers, String gameType) {
        int id = nextLobbyID++;
        Lobby lobby = new Lobby(id, lobbyName, hostUsername, maxPlayers,true, gameType);
        lobby.addPlayer(hostUsername);
        lobbies.put(id, lobby);
        return lobby;
    }

    /**
     * Removes the lobby with the given ID from the active lobby map.
     */
    public void deleteLobby(int lobbyID){
        lobbies.remove(lobbyID);
    }

    /**
     * Returns the lobby associated with the given ID, or null if not found.
     */
    public Lobby getLobby(int lobbyID){
        return lobbies.get(lobbyID);
    }

    /**
     * Returns a list of all currently active lobbies.
     */
    public List<Lobby> getAllLobbies() {
        return new ArrayList<>(lobbies.values());
    }

    /**
     * Returns the lobby with the given ID, or null if no matching lobby exists.
     */
    public Lobby getLobbyByID(int lobbyID){
        return lobbies.get(lobbyID);
    }

    /**
     * Removes a player from the specified lobby and deletes the lobby if it becomes empty.
     */
    public boolean removePlayerFromLobby(int lobbyID, String Username){
        Lobby lobby = lobbies.get(lobbyID);
        if(lobby == null){
            return false;
        }
        boolean removed = lobby.removePlayer(Username);
        if(removed && lobby.getPlayerCount() == 0){
            lobbies.remove(lobbyID);
        }
        return removed;
    }

    /**
     * Removes a player from the specified lobby only if the requesting user is the host.
     */
    public boolean kickPlayerFromLobby(int lobbyID, String username, String hostUserName){
        Lobby lobby = getLobby(lobbyID);
        if (lobby == null){
            return false;
        }
        if (!lobby.getHostUsername().equals(hostUserName)){
            return false;
        }
        return removePlayerFromLobby(lobbyID, username);
    }

    /**
     * Removes the given player from every lobby they are in and deletes any lobbies that become empty.
     */
    public void removePlayerFromAllLobbies(String username){
        List<Integer> toRemove = new ArrayList<>();
        for (Map.Entry<Integer, Lobby> entry : lobbies.entrySet()){
            Lobby lobby = entry.getValue();
            lobby.removePlayer(username);
            if (lobby.getPlayerCount() == 0){
                toRemove.add(entry.getKey());
            }
        }
        for (Integer i : toRemove){
            lobbies.remove(i);
        }
    }

}
