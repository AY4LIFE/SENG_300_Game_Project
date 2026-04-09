package ca.ucalgary.seng300;

import java.util.Collections;
import java.util.List;

/**
 * Parsed {@link Protocol#LOBBY_DETAILS_DATA} payload for UI.
 */
public class LobbyDetailsSnapshot {
    public final int lobbyId;
    public final String lobbyName;
    public final String hostUsername;
    public final int maxPlayers;
    public final String gameType;
    public final boolean started;
    public final List<String> members;

    public LobbyDetailsSnapshot(int lobbyId, String lobbyName, String hostUsername, int maxPlayers,
            String gameType, boolean started, List<String> members) {
        this.lobbyId = lobbyId;
        this.lobbyName = lobbyName;
        this.hostUsername = hostUsername;
        this.maxPlayers = maxPlayers;
        this.gameType = gameType;
        this.started = started;
        this.members = members != null ? members : Collections.emptyList();
    }

    public boolean isHost(String username) {
        return username != null && username.equals(hostUsername);
    }
}
