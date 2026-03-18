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
}
