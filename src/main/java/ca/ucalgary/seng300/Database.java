package ca.ucalgary.seng300;

import com.mongodb.client.*;
import com.mongodb.client.model.*;
import org.bson.Document;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * Database.java
 * Server-side only. Manages all MongoDB interactions for the platform.
 * Handles user accounts (users collection) and match history (matches collection).
 * Database: seng300_platform
 * Collections: users, matches
 */

public class Database {

    // Attributes

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> usersCollection;
    private MongoCollection<Document> matchesCollection;

    // Connection string - update host/port if needed
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "seng300_platform";
    private static final String USERS_COLLECTION = "users";
    private static final String MATCHES_COLLECTION = "matches";

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /**
     * Creates a Database instance and connects to MongoDB.
     * Called by CentralServer on startup.
     */
    public Database() {
        mongoClient = MongoClients.create(CONNECTION_STRING);
        database = mongoClient.getDatabase(DATABASE_NAME);
        usersCollection = database.getCollection(USERS_COLLECTION);
        matchesCollection = database.getCollection(MATCHES_COLLECTION);

        // Create unique index on username so duplicates are rejected at DB level
        usersCollection.createIndex(Indexes.ascending("username"),
                new IndexOptions().unique(true));

        System.out.println("[Database] Connected to MongoDB: " + DATABASE_NAME);
    }

    // -------------------------------------------------------------------------
    // User Account Methods
    // -------------------------------------------------------------------------

    /**
     * Registers a new user account.
     * Stores password as plain text.
     *
     * @param username desired username
     * @param password plain text password
     * @return true if registration succeeded, false if username already exists
     */
    public boolean registerUser(String username, String password) {
        // Check if username already exists
        Document existing = usersCollection.find(Filters.eq("username", username)).first();
        if (existing != null) {
            System.out.println("[Database] Registration failed - username already exists: " + username);
            return false;
        }

        Document newUser = new Document()
                .append("username", username)
                .append("password", password)
                .append("wins", 0)
                .append("losses", 0)
                .append("matchesPlayed", 0)
                .append("winRate", 0.0);

        usersCollection.insertOne(newUser);
        System.out.println("[Database] Registered new user: " + username);
        return true;
    }

    /**
     * Authenticates a user by checking username and password match.
     *
     * @param username the username to check
     * @param password the plain text password to verify
     * @return true if credentials are valid
     */
    public boolean authenticateUser(String username, String password) {
        Document user = usersCollection.find(
                Filters.and(
                        Filters.eq("username", username),
                        Filters.eq("password", password)
                )
        ).first();

        if (user != null) {
            System.out.println("[Database] Authentication success: " + username);
            return true;
        }

        System.out.println("[Database] Authentication failed: " + username);
        return false;
    }

    /**
     * Retrieves a Player object populated with data from the database.
     *
     * @param username the username to look up
     * @return a populated Player object, or null if user not found
     */
    public Player getUserData(String username) {
        Document doc = usersCollection.find(Filters.eq("username", username)).first();

        if (doc == null) {
            System.out.println("[Database] User not found: " + username);
            return null;
        }

        Player player = new Player();
        player.setUsername(doc.getString("username"));
        player.setPassword(doc.getString("password"));

        // MongoDB stores ints - handle both Integer and potential Long from BSON
        player.setWins(   getIntSafe(doc, "wins"));
        player.setLosses( getIntSafe(doc, "losses"));

        return player;
    }

    /**
     * Updates a user's wins, losses, matchesPlayed, and recalculates winRate
     * after a game ends. Called by CentralServer when a game completes.
     *
     * @param username the player whose stats to update
     * @param won      true if the player won, false if they lost
     */
    public void updateUserStats(String username, boolean won) {
        Document user = usersCollection.find(Filters.eq("username", username)).first();
        if (user == null) {
            System.out.println("[Database] updateUserStats - user not found: " + username);
            return;
        }

        int wins          = getIntSafe(user, "wins") + (won ? 1 : 0);
        int losses        = getIntSafe(user, "losses") + (won ? 0 : 1);
        int matchesPlayed = getIntSafe(user, "matchesPlayed") + 1;
        double winRate    = (matchesPlayed > 0) ? (double) wins / matchesPlayed : 0.0;

        usersCollection.updateOne(
                Filters.eq("username", username),
                Updates.combine(
                        Updates.set("wins", wins),
                        Updates.set("losses", losses),
                        Updates.set("matchesPlayed", matchesPlayed),
                        Updates.set("winRate", winRate)
                )
        );

        System.out.println("[Database] Updated stats for " + username
                + " | Wins: " + wins + " | Losses: " + losses
                + " | Played: " + matchesPlayed
                + " | WinRate: " + String.format("%.2f", winRate * 100) + "%");
    }

    /**
     * Returns the top players for the leaderboard, sorted by wins descending,
     * then winRate descending, then matchesPlayed descending.
     *
     * @param limit max number of players to return (e.g. top 10)
     * @return list of Player objects in leaderboard order
     */
    public List<Player> getLeaderboard(int limit) {
        List<Player> leaderboard = new ArrayList<>();

        FindIterable<Document> results = usersCollection
                .find()
                .sort(Sorts.orderBy(
                        Sorts.descending("wins"),
                        Sorts.descending("winRate"),
                        Sorts.descending("matchesPlayed")
                ))
                .limit(limit);

        for (Document doc : results) {
            Player player = new Player();
            player.setUsername(doc.getString("username"));
            player.setPassword(doc.getString("password"));
            player.setWins(   getIntSafe(doc, "wins"));
            player.setLosses( getIntSafe(doc, "losses"));
            leaderboard.add(player);
        }

        return leaderboard;
    }

    /**
     * Updates a user's username. Checks that the new username is not taken.
     *
     * @param oldUsername current username
     * @param newUsername desired new username
     * @return true if update succeeded, false if newUsername is already taken
     */
    public boolean updateUsername(String oldUsername, String newUsername) {
        // Check new username isn't already taken
        Document conflict = usersCollection.find(Filters.eq("username", newUsername)).first();
        if (conflict != null) {
            System.out.println("[Database] updateUsername failed - " + newUsername + " already taken");
            return false;
        }

        usersCollection.updateOne(
                Filters.eq("username", oldUsername),
                Updates.set("username", newUsername)
        );

        System.out.println("[Database] Username updated: " + oldUsername + " -> " + newUsername);
        return true;
    }


}
