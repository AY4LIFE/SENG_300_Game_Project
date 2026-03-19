package ca.ucalgary.seng300;
import java.util.List;
import java.util.ArrayList;

public class Lobby {
    private int LobbyID;
    private String LobbyName;
    private String hostUsername;
    private List<String> players;
    private int maxPlayers;
    private int currentPlayerCount;
    private boolean isStarted;
    private LobbyStatus status;
    private boolean isPrivate;

    public Lobby(int LobbyID, String LobbyName, String hostUsername, int maxPlayerCount, boolean isPrivate) {
        this.LobbyID = LobbyID;
        this.LobbyName = LobbyName;
        this.hostUsername = hostUsername;
        this.currentPlayerCount = 0;
        this.isPrivate = isPrivate;
        this.players = new ArrayList<>();
        this.isStarted = false;
        this.maxPlayers = maxPlayerCount;
        this.status = LobbyStatus.WAITING;
    }

    public int getLobbyID() {
        return LobbyID;
    }

    public String getLobbyName() {
        return LobbyName;
    }

    public String getHostUsername() {
        return hostUsername;
    }

    public List<String> getPlayers() {
        return players;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public int getPlayerCount() {
        return currentPlayerCount;
    }

    public LobbyStatus getStatus() {
        return status;
    }

    public boolean isStarted() {
        return isStarted;
    }

    public boolean isPrivate() {
        return isPrivate;
    }

    public boolean isFull() {
        return players.size() == maxPlayers;
    }

    public boolean addPlayer(String username){
        if(isFull() || isStarted()){
            return false;
        }
        if (players.contains(username)){
            return false;
        }
        players.add(username);
        currentPlayerCount++;
        if(isFull()){
            this.status = LobbyStatus.FULL;
        }
        return true;
    }

    public boolean removePlayer(String username){
        boolean removed = players.remove(username);
        if(removed) {
            currentPlayerCount--;
            if (status==LobbyStatus.FULL) {
                this.status = LobbyStatus.WAITING;
            }
        }
        return removed;
    }

    public void setStarted(boolean started){
        this.isStarted = started;
        if(started){
            this.status = LobbyStatus.IN_PROGRESS;
        }
    }

    public void setStatus(LobbyStatus status){
        this.status = status;
    }

    public void setPrivate(boolean isPrivate){
        this.isPrivate = isPrivate;
    }

    public boolean isHost(String username){
        if(hostUsername.equals(username)){
            return true;
        }
        return false;
    }

    @Override
    public String toString(){
        return "LobbyID: " + LobbyID +
                ", LobbyName: " + LobbyName +
                ", hostUsername: " + hostUsername +
                ", Players: " + players +
                ", Max Players: " + maxPlayers +
                ", Number of Players: " + currentPlayerCount +
                ", Is Started: " + isStarted +
                ", status: " + status +
                ", Is Private: " + isPrivate;
    }

}
