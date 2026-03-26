package ca.ucalgary.seng300;

import java.util.*;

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

    public Lobby getLobbyByID(int lobbyID){
        return lobbies.get(lobbyID);
    }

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
