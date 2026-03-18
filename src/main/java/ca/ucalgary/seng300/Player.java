package ca.ucalgary.seng300;

import java.net.Socket;
import java.io.*;

public class Player {
    /**
     * Player.java
     * Shared class used by both client and server.
     * <p>
     * Tracks:
     * - Account info (username, password, playerId)
     * - Game statistics (wins, losses, matchesPlayed, winRate)
     * - Lobby state (currentLobbyID, isHost)
     * - Network connection (socket, in, out) — only set when connected
     * <p>
     * Two constructors:
     * Player()                            → used by Database when loading from MongoDB
     * Player(playerId, username, socket)  → used by ClientHandler when player connects
     */
    public class Player {

        // -------------------------------------------------------------------------
        // Account Info
        // -------------------------------------------------------------------------
        private String playerId;   // UUID generated at connection time
        private String username;   // Display name, stored in MongoDB
        private String password;   // Plain text password, stored in MongoDB

        // -------------------------------------------------------------------------
        // Game Statistics — persisted in MongoDB users collection
        // -------------------------------------------------------------------------
        private int wins;
        private int losses;
        private int matchesPlayed; // stored explicitly, not derived, for clean DB queries
        private double winRate;    // stored for fast leaderboard sorting (recalculated on each update)

        // -------------------------------------------------------------------------
        // Lobby State — runtime only, not stored in MongoDB
        // -------------------------------------------------------------------------
        private int currentLobbyID = -1; // -1 = not in any lobby
        private boolean isHost = false;

        // -------------------------------------------------------------------------
        // Network — runtime only, not stored in MongoDB
        // -------------------------------------------------------------------------
        private Socket socket;
        private PrintWriter out;
        private BufferedReader in;

        // -------------------------------------------------------------------------
        // Constructors
        // -------------------------------------------------------------------------

        /**
         * No-arg constructor.
         * Used by Database.java to build a Player from MongoDB data.
         * No socket or streams — this is a data-only object in that context.
         */

        public Player() {
        }

        /**
         * Network constructor.
         * Used by ClientHandler when a client connects to the server.
         * Automatically sets up I/O streams from the socket.
         *
         * @param playerId UUID for this session
         * @param username the player's username
         * @param socket   the connected client socket
         */
        public Player(String playerId, String username, Socket socket) {
            this.playerId = playerId;
            this.username = username;
            this.socket = socket;

            try {
                this.out = new PrintWriter(socket.getOutputStream(), true);
                this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            } catch (IOException e) {
                System.err.println("[Player] Failed to set up I/O for " + username + ": " + e.getMessage());
            }
        }

        // -------------------------------------------------------------------------
        // Network
        // -------------------------------------------------------------------------

        /**
         * Sends a message to this player over their socket connection.
         * Null-safe — does nothing if the player has no active connection.
         *
         * @param message the message to send
         */
        public void sendMessage(String message) {
            if (out != null) {
                out.println(message);
            }
        }

        // -------------------------------------------------------------------------
        // Account Getters & Setters
        // -------------------------------------------------------------------------

        public String getPlayerId() {
            return playerId;
        }

        public void setPlayerId(String playerId) {
            this.playerId = playerId;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String newUsername) {
            this.username = newUsername;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String newPassword) {
            this.password = newPassword;
        }

        // -------------------------------------------------------------------------
        // Game Stats Getters & Setters
        // -------------------------------------------------------------------------

        public int getWins() {
            return wins;
        }

        public void setWins(int wins) {
            this.wins = wins;
        }

        public int getLosses() {
            return losses;
        }

        public void setLosses(int losses) {
            this.losses = losses;
        }

        public int getMatchesPlayed() {
            return matchesPlayed;
        }

        public void setMatchesPlayed(int matchesPlayed) {
            this.matchesPlayed = matchesPlayed;
        }

        public double getWinRate() {
            return winRate;
        }

        public void setWinRate(double winRate) {
            this.winRate = winRate;
        }

        /**
         * Returns win rate as a display-friendly percentage string.
         * e.g. 0.6667 → "66.67%"
         */
        public String getWinRateFormatted() {
            return String.format("%.2f%%", winRate * 100);
        }

        /**
         * Increments wins or losses locally and recalculates winRate.
         * Note: the authoritative stat update is done server-side in Database.updateUserStats().
         * This method is for local/UI use only.
         *
         * @param won true if won, false if lost
         */
        public void updateStats(boolean won) {
            if (won) wins++;
            else losses++;
            matchesPlayed++;
            winRate = (matchesPlayed > 0) ? (double) wins / matchesPlayed : 0.0;
        }

        // -------------------------------------------------------------------------
        // Network
        // -------------------------------------------------------------------------

        /**
         * Sends a message to this player over their socket connection.
         * Null-safe — does nothing if the player has no active connection.
         *
         * @param message the message to send
         */
        public void sendMessage(String message) {
            if (out != null) {
                out.println(message);
            }
        }

        // -------------------------------------------------------------------------
        // Account Getters & Setters
        // -------------------------------------------------------------------------

        public String getPlayerId() { return playerId; }
        public void setPlayerId(String playerId) { this.playerId = playerId; }

        public String getUsername() { return username; }
        public void setUsername(String newUsername) { this.username = newUsername; }

        public String getPassword() { return password; }
        public void setPassword(String newPassword) { this.password = newPassword; }

        // -------------------------------------------------------------------------
        // Game Stats Getters & Setters
        // -------------------------------------------------------------------------

        public int getWins() { return wins; }
        public void setWins(int wins) { this.wins = wins; }

        public int getLosses() { return losses; }
        public void setLosses(int losses) { this.losses = losses; }

        public int getMatchesPlayed() { return matchesPlayed; }
        public void setMatchesPlayed(int matchesPlayed) { this.matchesPlayed = matchesPlayed; }

        public double getWinRate() { return winRate; }
        public void setWinRate(double winRate) { this.winRate = winRate; }

        /**
         * Returns win rate as a display-friendly percentage string.
         * e.g. 0.6667 → "66.67%"
         */
        public String getWinRateFormatted() {
            return String.format("%.2f%%", winRate * 100);
        }

        /**
         * Increments wins or losses locally and recalculates winRate.
         * Note: the authoritative stat update is done server-side in Database.updateUserStats().
         * This method is for local/UI use only.
         *
         * @param won true if won, false if lost
         */
        public void updateStats(boolean won) {
            if (won) wins++;
            else losses++;
            matchesPlayed++;
            winRate = (matchesPlayed > 0) ? (double) wins / matchesPlayed : 0.0;
        }

    }

    // -------------------------------------------------------------------------
    // Lobby State Getters & Setters
    // -------------------------------------------------------------------------

    public int getCurrentLobbyID() { return currentLobbyID; }
    public void setCurrentLobbyID(int lobbyID) { this.currentLobbyID = lobbyID; }

    public boolean getIsHost() { return isHost; }
    public void setIsHost(boolean isHost) { this.isHost = isHost; }

    /**
     * Returns true if the player is currently in a lobby.
     * currentLobbyID of -1 means not in any lobby.
     */
    public boolean isInLobby() { return currentLobbyID != -1; }

    // -------------------------------------------------------------------------
    // Network Getters
    // -------------------------------------------------------------------------

    public Socket getSocket() { return socket; }
    public PrintWriter getOut() { return out; }
    public BufferedReader getIn() { return in; }

    // -------------------------------------------------------------------------
    // Utility
    // -------------------------------------------------------------------------

    /**
     * Formatted string for UI display.
     * Example: "menas | W: 10 | L: 5 | Played: 15 | WinRate: 66.67%"
     */
    @Override
    public String toString() {
        return username
                + " | W: " + wins
                + " | L: " + losses
                + " | Played: " + matchesPlayed
                + " | WinRate: " + getWinRateFormatted();
    }
}

}