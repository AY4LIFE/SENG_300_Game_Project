package ca.ucalgary.seng300;

import java.util.Queue;

public class MatchmakingQueue {
    private Queue<Player> waitingPlayer;
    private LobbyManager lobbyManager;
    private int maxPlayersPerLobby;
    private int matchmakingThreshold;


/**
 * Adds a player to the matchmaking queue
 */
public boolean addToQueue(Player player){
    return false;
}

/**
 * Removes a player from the matchmaking queue
 */
public boolean removeFromQueue(String username) { return false; }

/**
 * Gets the position of a player in the queue
 */
public int getQueuePosition(String username) { return 0; }

/**
 * Gets the current size of the queue
 */
public int getQueueSize() { return 0; }

/**
 * Calculates the match score between two players
 */
public double calculateMatchScore(Player player1, Player player2) { return 0.0; }

/**
 * Creates a matched lobby for a list of players
 */
public Lobby createMatchedLobby(List<Player> players) { return null; }

/**
 * Notifies players of a match result
 */
public void notifyPlayersOfMatch(int lobbyID, List<Player> players) {}


}