package ca.ucalgary.seng300;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class MatchmakingQueue {
    private Queue<Player> waitingPlayers = new LinkedList<>();
    private LobbyManager lobbyManager;
    private int maxPlayersPerLobby;
    private int matchmakingThreshold;


    private CentralServer centralServer;

    public MatchmakingQueue(CentralServer centralServer) {
        this.centralServer = centralServer;
        this.waitingPlayers = new LinkedList<>();
    }

/**
 * Adds a player to the matchmaking queue
 */
public boolean addToQueue(Player player){

    if (player != null && !waitingPlayers.contains(player)) {
        waitingPlayers.add(player);
        return true;
    }
    return false;
}

/**
 * Removes a player from the matchmaking queue
 */
public boolean removeFromQueue(String username) {
    for (Player player : waitingPlayers) {
        if (player.getUsername().equals(username)) {
            waitingPlayers.remove(player);
            return true;
        }
    }
    return false;
}

/**
 * Gets the position of a player in the queue
 */
public int getQueuePosition(String username) {
    int position = 0;
    for (Player player : waitingPlayers) {
        if (player.getUsername().equals(username)) {
            return position;
        }
        position++;
    }
    return -1; }

/**
 * Gets the current size of the queue
 */
public int getQueueSize() {
    return waitingPlayers.size();
}



// TODO
/**
 * Calculates the match score between two players
 */
public double calculateMatchScore(Player player1, Player player2) {
    double winRate1 = player1.getWinRate();
    double winRate2 = player2.getWinRate();
    double difference = Math.abs(winRate1 - winRate2);
    return 1.0 - difference;
    }


/**
 * Creates a matched lobby for a list of players
 */
public Lobby createMatchedLobby(List<Player> players) {

    if (lobbyManager != null && players != null) {
        String hostUsername = players.get(0).getUsername();
        Lobby lobby = lobbyManager.createPrivateLobby("Matched Lobby", hostUsername, players.size());
        for (Player player : players) {
            lobby.addPlayer(player.getUsername());
        }
        notifyPlayersOfMatch(lobby.getLobbyID(), players);
        return lobby;
    }
    return null;
}

/**
 * Notifies players of a match result
 */
public void notifyPlayersOfMatch(int lobbyID, List<Player> players) {

    // TODO add getters to client handler to fix error

    for (Player player : players) {
        for (ClientHandler client : centralServer.getConnectedClients()) {
            if (client.getPlayer().getUsername().equals(player.getUsername())) {
                client.sendMessage(Protocol.MATCH_FOUND + Protocol.DELIMITER + lobbyID);
            }
        }
    }
}

}