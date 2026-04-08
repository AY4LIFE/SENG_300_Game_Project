package ca.ucalgary.seng300;

import java.util.ArrayList;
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
        this.lobbyManager = centralServer.getLobbyManager();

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
    if (lobbyManager == null || players == null || players.isEmpty()) {
        return null;
    }
    String hostUsername = players.get(0).getUsername();
    Lobby lobby = lobbyManager.createPrivateLobby("Matched Lobby", hostUsername, players.size(), "default");
    for (Player player : players) {
        lobby.addPlayer(player.getUsername());
    }
    notifyPlayersOfMatch(lobby.getLobbyID(), players);
    return lobby;
}

/**
 * Notifies players of a match result
 */
public void notifyPlayersOfMatch(int lobbyID, List<Player> players) {
    for (Player player : players) {
        for (ClientHandler client : centralServer.getConnectedClients()) {
            if (client.getPlayer() != null &&
                    client.getPlayer().getUsername().equals(player.getUsername())) {
                client.sendMessage(Protocol.MATCH_FOUND + Protocol.DELIMITER + lobbyID);
            }
        }
    }
}

public List<Player> findBestMatch() {
    if (waitingPlayers.size() < 2) {
        return null;
    }

    List<Player> queueList = new ArrayList<>(waitingPlayers);
    Player bestPlayer1 = null;
    Player bestPlayer2 = null;
    double bestScore = -1;

    for (int i = 0; i < queueList.size(); i++) {
        for (int j = i + 1; j < queueList.size(); j++) {
            double score = calculateMatchScore(queueList.get(i), queueList.get(j));
            if (score > bestScore) {
                bestScore = score;
                bestPlayer1 = queueList.get(i);
                bestPlayer2 = queueList.get(j);
            }
        }
    }

    if (bestPlayer1 != null && bestPlayer2 != null) {
        List<Player> matched = new ArrayList<>();
        matched.add(bestPlayer1);
        matched.add(bestPlayer2);
        return matched;
    }
    return null;
}






}