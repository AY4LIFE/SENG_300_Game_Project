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

    /**
     * Attempts to register a new account with the given credentials.
     * Sends a REGISTER request to the server via ClientHandler.
     *
     * @param username desired username
     * @param password desired plain text password
     * @return true if registration succeeded, false if username is taken or failed
     */
    public boolean createAccount(String username, String password) {
        System.out.println("[Auth] Attempting to register: " + username);

        // Send register request to server
        clientHandler.sendMessage("REGISTER:" + username + ":" + password);

        // Wait for server response
        String response = clientHandler.receiveMessage();

        if (response == null) {
            System.out.println("[Auth] No response from server.");
            return false;
        }

        String[] parts = response.split(":", 2);
        String status = parts[0];

        if (status.equals("REGISTER_SUCCESS")) {
            System.out.println("\n Account created successfully! You can now log in.");
            return true;

        } else if (status.equals("REGISTER_FAIL")) {
            String reason = parts.length > 1 ? parts[1] : "Username already taken.";
            System.out.println("\n Registration failed: " + reason);
            return false;

        } else {
            System.out.println("[Auth] Unexpected server response: " + response);
            return false;
        }
    }

    // UI Prompt Methods

    /**
     * Displays the login prompt and handles retries.
     * Keeps prompting until login succeeds or the user chooses to register instead.
     * Returns the authenticated Player object on success.
     *
     * @return authenticated Player, or null if user chose to go back
     */
    public Player loginPrompt() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║              LOGIN                       ║");
        System.out.println("╚══════════════════════════════════════════╝");

        while (true) {
            System.out.print("Username: ");
            String username = scanner.nextLine().trim();

            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            if (username.isEmpty() || password.isEmpty()) {
                System.out.println("Username and password cannot be empty. Try again.");
                continue;
            }

            Player player = loginAccount(username, password);

            if (player != null) {
                return player; // login succeeded
            }

            // Login failed — give the user options
            System.out.println("\nWhat would you like to do?");
            System.out.println("  1. Try again");
            System.out.println("  2. Go back");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("2")) {
                return null;
            }
            // Otherwise loop and try again
        }
    }

    /**
     * Displays the registration prompt and handles retries.
     * Validates that username and password are not empty.
     * Returns true if account was created successfully.
     *
     * @return true if registration succeeded, false if user chose to go back
     */
    public boolean registerPrompt() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║           CREATE ACCOUNT                 ║");
        System.out.println("╚══════════════════════════════════════════╝");

        while (true) {
            System.out.print("Choose a username: ");
            String username = scanner.nextLine().trim();

            System.out.print("Choose a password: ");
            String password = scanner.nextLine().trim();

            System.out.print("Confirm password: ");
            String confirm = scanner.nextLine().trim();

            // Basic validation
            if (username.isEmpty() || password.isEmpty()) {
                System.out.println("Username and password cannot be empty. Try again.");
                continue;
            }

            if (!password.equals(confirm)) {
                System.out.println("Passwords do not match. Try again.");
                continue;
            }

            boolean success = createAccount(username, password);

            if (success) {
                return true;
            }

            // Registration failed — give the user options
            System.out.println("\nWhat would you like to do?");
            System.out.println("  1. Try a different username");
            System.out.println("  2. Go back");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("2")) {
                return false;
            }
            // Otherwise loop and try again
        }
    }

    /**
     * Shows the main authentication menu (Login or Register).
     * Called by MainApplication on startup.
     * Returns the authenticated Player once the user successfully logs in.
     *
     * @return authenticated Player object
     */
    public Player showAuthMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║         WELCOME TO THE PLATFORM          ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║  1. Login                                ║");
            System.out.println("║  2. Create Account                       ║");
            System.out.println("║  3. Exit                                 ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    Player player = loginPrompt();
                    if (player != null) {
                        return player; // successfully authenticated
                    }
                    break;

                case "2":
                    boolean registered = registerPrompt();
                    if (registered) {
                        // After registering, send them straight to login
                        System.out.println("Please log in with your new account.");
                        Player newPlayer = loginPrompt();
                        if (newPlayer != null) {
                            return newPlayer;
                        }
                    }
                    break;

                case "3":
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }

    // Private Helpers

    /**
     * Builds a Player object from a LOGIN_SUCCESS server response.
     * Expected format: LOGIN_SUCCESS:wins:losses:matchesPlayed:winRate
     *
     * If the server response doesn't include stats (e.g. older server version),
     * defaults to zero stats — the player object is still valid for the session.
     *
     * @param parts    the split response parts
     * @param username the username that just logged in
     * @param password the password used (stored locally for session use)
     * @return a populated Player object
     */
    private Player buildPlayerFromResponse(String[] parts, String username, String password) {
        Player player = new Player();
        player.setUsername(username);
        player.setPassword(password);

        // Try to parse stats from the response if the server sent them
        // Format after split: [LOGIN_SUCCESS, username, wins:losses:matchesPlayed:winRate]
        try {
            if (parts.length >= 3) {
                String[] stats = parts[2].split(":");
                if (stats.length >= 4) {
                    player.setWins(Integer.parseInt(stats[0]));
                    player.setLosses(Integer.parseInt(stats[1]));
                    player.setMatchesPlayed(Integer.parseInt(stats[2]));
                    player.setWinRate(Double.parseDouble(stats[3]));
                }
            }
        } catch (NumberFormatException e) {
            // Stats parsing failed — not a problem, defaults to 0
            System.out.println("[Auth] Could not parse player stats from response, defaulting to 0.");
        }

        return player;
    }
}


