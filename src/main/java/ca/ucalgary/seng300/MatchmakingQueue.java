package ca.ucalgary.seng300;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class MatchmakingQueue {
    private Queue<Player> waitingPlayers = new LinkedList<>();
    private Map<String, String> playerGameTypes = new HashMap<>();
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
     * Adds a player to the matchmaking queue with their preferred game type.
     */
    public boolean addToQueue(Player player, String gameType) {
        if (player != null && !waitingPlayers.contains(player)) {
            waitingPlayers.add(player);
            playerGameTypes.put(player.getUsername(), gameType);
            return true;
        }
        return false;
    }

    /**
     * Removes a player from the matchmaking queue.
     */
    public boolean removeFromQueue(String username) {
        for (Player player : waitingPlayers) {
            if (player.getUsername().equals(username)) {
                waitingPlayers.remove(player);
                playerGameTypes.remove(username);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the position of a player in the queue.
     */
    public int getQueuePosition(String username) {
        int position = 0;
        for (Player player : waitingPlayers) {
            if (player.getUsername().equals(username)) {
                return position;
            }
            position++;
        }
        return -1;
    }

    /**
     * Gets the current size of the queue.
     */
    public int getQueueSize() {
        return waitingPlayers.size();
    }

    /**
     * Returns a snapshot of queued players as [username, gameType] pairs.
     */
    public List<String[]> getQueueEntries() {
        List<String[]> entries = new ArrayList<>();
        for (Player p : waitingPlayers) {
            String gameType = playerGameTypes.getOrDefault(p.getUsername(), "default");
            entries.add(new String[]{p.getUsername(), String.valueOf(p.getWins()), gameType});
        }
        return entries;
    }

    /**
     * Calculates the match score between two players.
     */
    public double calculateMatchScore(Player player1, Player player2) {
        double winRate1 = player1.getWinRate();
        double winRate2 = player2.getWinRate();
        double difference = Math.abs(winRate1 - winRate2);
        return 1.0 - difference;
    }

    /**
     * Creates a matched lobby for a list of players using their preferred game type.
     */
    public Lobby createMatchedLobby(List<Player> players) {
        if (lobbyManager == null || players == null || players.isEmpty()) {
            return null;
        }
        String gameType = playerGameTypes.getOrDefault(players.get(0).getUsername(), "default");
        String hostUsername = players.get(0).getUsername();
        Lobby lobby = lobbyManager.createPrivateLobby("Matched Lobby", hostUsername, players.size(), gameType);
        for (Player player : players) {
            lobby.addPlayer(player.getUsername());
        }
        notifyPlayersOfMatch(lobby, players);
        return lobby;
    }

    /**
     * Notifies both players of a match, including lobby ID, game type, opponent, and turn order.
     * Format: MATCH_FOUND:lobbyID:gameType:opponentUsername:isFirst
     */
    public void notifyPlayersOfMatch(Lobby lobby, List<Player> players) {
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            String opponentUsername = players.get(1 - i).getUsername();
            boolean isFirst = (i == 0);
            for (ClientHandler client : centralServer.getConnectedClients()) {
                if (client.getPlayer() != null &&
                        client.getPlayer().getUsername().equals(p.getUsername())) {
                    client.sendMessage(Protocol.MATCH_FOUND
                            + Protocol.DELIMITER + lobby.getLobbyID()
                            + Protocol.DELIMITER + lobby.getGameType()
                            + Protocol.DELIMITER + opponentUsername
                            + Protocol.DELIMITER + isFirst);
                }
            }
        }
    }

    /**
     * Finds the best-matched pair of players who want the same game type.
     */
    public List<Player> findBestMatch() {
        if (waitingPlayers.size() < 2) return null;

        List<Player> queueList = new ArrayList<>(waitingPlayers);
        Player bestPlayer1 = null;
        Player bestPlayer2 = null;
        double bestScore = -1;

        for (int i = 0; i < queueList.size(); i++) {
            for (int j = i + 1; j < queueList.size(); j++) {
                Player p1 = queueList.get(i);
                Player p2 = queueList.get(j);
                String t1 = playerGameTypes.getOrDefault(p1.getUsername(), "default");
                String t2 = playerGameTypes.getOrDefault(p2.getUsername(), "default");
                if (!t1.equals(t2)) continue;
                double score = calculateMatchScore(p1, p2);
                if (score > bestScore) {
                    bestScore = score;
                    bestPlayer1 = p1;
                    bestPlayer2 = p2;
                }
            }
        }

        if (bestPlayer1 != null) {
            List<Player> matched = new ArrayList<>();
            matched.add(bestPlayer1);
            matched.add(bestPlayer2);
            return matched;
        }
        return null;
    }
}
