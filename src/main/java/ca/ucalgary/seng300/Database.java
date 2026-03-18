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
    private static final String DATABASE_NAME     = "seng300_platform";
    private static final String USERS_COLLECTION  = "users";
    private static final String MATCHES_COLLECTION = "matches";

}
