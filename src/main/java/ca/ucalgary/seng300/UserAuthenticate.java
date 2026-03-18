package ca.ucalgary.seng300;

import java.util.Scanner;

public class UserAuthenticate {
    // Attributes
    private ClientHandler clientHandler; // connection to the server
    private Scanner scanner;             // for reading user input

    // Constructor

    /**
     * Creates a UserAuthenticate instance.
     * Called by MainApplication after a ClientHandler connection is established.
     *
     * @param clientHandler the active connection to the server
     */
    public UserAuthenticate(ClientHandler clientHandler) {
        this.clientHandler = clientHandler;
        this.scanner = new Scanner(System.in);
    }

    // Public Methods

    /**
     * Attempts to log in with the given credentials.
     * Sends a LOGIN request to the server via ClientHandler.
     * If successful, returns a populated Player object.
     * If failed, returns null.
     *
     * @param username the username to log in with
     * @param password the plain text password
     * @return a Player object if login succeeded, null if failed
     */
    public Player loginAccount(String username, String password) {
        System.out.println("[Auth] Attempting login for: " + username);

        // Send login request to server
        clientHandler.sendMessage("LOGIN:" + username + ":" + password);

        // Wait for server response
        String response = clientHandler.receiveMessage();

        if (response == null) {
            System.out.println("[Auth] No response from server.");
            return null;
        }

        String[] parts = response.split(":", 3);
        String status = parts[0];

        if (status.equals("LOGIN_SUCCESS")) {
            // Server responded with player data — parse it back into a Player object
            // Expected format: LOGIN_SUCCESS:username:wins:losses:matchesPlayed:winRate
            System.out.println("\n✓ Login successful! Welcome back, " + username + "!");
            return buildPlayerFromResponse(parts, username, password);

        } else if (status.equals("LOGIN_FAIL")) {
            String reason = parts.length > 1 ? parts[1] : "Invalid credentials.";
            System.out.println("\n Login failed: " + reason);
            return null;

        } else {
            System.out.println("[Auth] Unexpected server response: " + response);
            return null;
        }
    }



}
