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
 * TODO: implement once CentralServer.getConnectedClients() and ClientHandler.getPlayer() exist
 */
public Lobby createMatchedLobby(List<Player> players) {
    // TODO: notify matched clients and create lobby via LobbyManager
    return null;
}

/**
 * Notifies players of a match result
 * TODO: implement once CentralServer.getConnectedClients() and ClientHandler.getPlayer() exist
 */
public void notifyPlayersOfMatch(int lobbyID, List<Player> players) {
    // TODO: notify matched clients via their ClientHandler
}

}