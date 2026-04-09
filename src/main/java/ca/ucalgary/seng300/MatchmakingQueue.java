package ca.ucalgary.seng300;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

public class MatchmakingQueue {
    private final Queue<Player> waitingPlayers = new LinkedList<>();
    private final ConcurrentHashMap<String, String> queueGameType = new ConcurrentHashMap<>();
    private LobbyManager lobbyManager;
    private CentralServer centralServer;

    public MatchmakingQueue(CentralServer centralServer) {
        this.centralServer = centralServer;
        this.lobbyManager = centralServer.getLobbyManager();
    }

    /**
     * Adds a player to the matchmaking queue with a game preference (Checkers or Connect4).
     */
    public boolean addToQueue(Player player, String gameType) {
        if (player == null || waitingPlayers.contains(player)) {
            return false;
        }
        String gt = normalizeGameType(gameType);
        waitingPlayers.add(player);
        queueGameType.put(player.getUsername(), gt);
        return true;
    }

    private static String normalizeGameType(String gameType) {
        if (gameType == null) {
            return "Checkers";
        }
        if (gameType.equalsIgnoreCase("Connect4") || gameType.toLowerCase().contains("connect")) {
            return "Connect4";
        }
        return "Checkers";
    }

    /**
     * Removes a player from the matchmaking queue
     */
    public boolean removeFromQueue(String username) {
        for (Player player : waitingPlayers) {
            if (player.getUsername().equals(username)) {
                waitingPlayers.remove(player);
                queueGameType.remove(username);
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
        return -1;
    }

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
     * Creates a matched lobby for a list of players (same game type).
     */
    public Lobby createMatchedLobby(List<Player> players) {
        if (lobbyManager == null || players == null || players.isEmpty()) {
            return null;
        }
        String hostUsername = players.get(0).getUsername();
        String gameType = queueGameType.getOrDefault(hostUsername, "Checkers");
        Lobby lobby = lobbyManager.createPrivateLobby("Matched Lobby", hostUsername, players.size(), gameType);
        for (Player p : players) {
            if (!lobby.getPlayers().contains(p.getUsername())) {
                lobby.addPlayer(p.getUsername());
            }
        }
        notifyPlayersOfMatch(lobby.getLobbyID(), players);
        centralServer.lobbyUpdate();
        return lobby;
    }

    /**
     * Notifies players of a match result
     */
    public void notifyPlayersOfMatch(int lobbyID, List<Player> players) {
        for (Player player : players) {
            for (ClientHandler client : centralServer.getConnectedClients()) {
                if (client.getPlayer() != null
                        && client.getPlayer().getUsername().equals(player.getUsername())) {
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
                Player a = queueList.get(i);
                Player b = queueList.get(j);
                String ga = queueGameType.get(a.getUsername());
                String gb = queueGameType.get(b.getUsername());
                if (ga == null || gb == null || !ga.equals(gb)) {
                    continue;
                }
                double score = calculateMatchScore(a, b);
                if (score > bestScore) {
                    bestScore = score;
                    bestPlayer1 = a;
                    bestPlayer2 = b;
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
