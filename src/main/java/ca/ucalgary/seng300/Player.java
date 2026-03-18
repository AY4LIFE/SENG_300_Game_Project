package ca.ucalgary.seng300;

import java.net.Socket;
import java.io.*;

public class Player {
    /**
     * Player.java
     * Shared class used by both client and server.
     *
     * Tracks:
     *   - Account info (username, password, playerId)
     *   - Game statistics (wins, losses, matchesPlayed, winRate)
     *   - Lobby state (currentLobbyID, isHost)
     *   - Network connection (socket, in, out) — only set when connected
     *
     * Two constructors:
     *   Player()                            → used by Database when loading from MongoDB
     *   Player(playerId, username, socket)  → used by ClientHandler when player connects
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
            this.socket   = socket;

            try {
                this.out = new PrintWriter(socket.getOutputStream(), true);
                this.in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            } catch (IOException e) {
                System.err.println("[Player] Failed to set up I/O for " + username + ": " + e.getMessage());
            }
        }





    }
