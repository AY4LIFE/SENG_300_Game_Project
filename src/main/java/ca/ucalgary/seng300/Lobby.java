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
    private String gameType;

    /**
     * Constructs a new Lobby with the given configuration and sets its initial status to WAITING.
     */
    public Lobby(int LobbyID, String LobbyName, String hostUsername, int maxPlayerCount, boolean isPrivate, String gameType) {
        this.LobbyID = LobbyID;
        this.LobbyName = LobbyName;
        this.hostUsername = hostUsername;
        this.currentPlayerCount = 0;
        this.isPrivate = isPrivate;
        this.players = new ArrayList<>();
        this.isStarted = false;
        this.maxPlayers = maxPlayerCount;
        this.status = LobbyStatus.WAITING;
        this.gameType = gameType;
    }

    /**
     * Returns the unique ID of this lobby.
     */
    public int getLobbyID() {
        return LobbyID;
    }

    /**
     * Returns the display name of this lobby.
     */
    public String getLobbyName() {
        return LobbyName;
    }

    /**
     * Returns the username of the host of this lobby.
     */
    public String getHostUsername() {
        return hostUsername;
    }

    /**
     * Returns the list of usernames of players currently in this lobby.
     */
    public List<String> getPlayers() {
        return players;
    }

    /**
     * Returns the maximum number of players allowed in this lobby.
     */
    public int getMaxPlayers() {
        return maxPlayers;
    }

    /**
     * Returns the current number of players in this lobby.
     */
    public int getPlayerCount() {
        return currentPlayerCount;
    }

    /**
     * Returns the current status of this lobby.
     */
    public LobbyStatus getStatus() {
        return status;
    }

    /**
     * Returns the current type of game played.
     */
    public String getGameType() {
        return gameType;
    }

    /**
     * Returns true if the game in this lobby has started.
     */
    public boolean isStarted() {
        return isStarted;
    }

    /**
     * Returns true if this lobby is private.
     */
    public boolean isPrivate() {
        return isPrivate;
    }

    /**
     * Returns true if the lobby has reached its maximum player capacity.
     */
    public boolean isFull() {
        return players.size() == maxPlayers;
    }

    /**
     * Adds a player to the lobby if it is not full or already started, returning true on success.
     */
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

    /**
     * Removes a player from the lobby and resets status to WAITING if the lobby was previously full.
     */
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

    /**
     * Marks the lobby as started and updates the status to IN_PROGRESS.
     */
    public void setStarted(boolean started){
        this.isStarted = started;
        if(started){
            this.status = LobbyStatus.IN_PROGRESS;
        }
    }

    /**
     * Sets the lobby status to the given value.
     */
    public void setStatus(LobbyStatus status){
        this.status = status;
    }

    /**
     * Sets whether this lobby is private.
     */
    public void setPrivate(boolean isPrivate){
        this.isPrivate = isPrivate;
    }

    /**
     * Returns true if the given username matches the host of this lobbyHad
     */
    public boolean isHost(String username){
        if(hostUsername.equals(username)){
            return true;
        }
        return false;
    }

    /**
     * Returns a string representation of this lobby and all its current state.
     */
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
