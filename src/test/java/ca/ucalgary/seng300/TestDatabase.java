package ca.ucalgary.seng300;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestDatabase {

    private Database database;

    @BeforeEach
    void setUp() {
        database = new Database();
    }

    @Test
    void registerUserPassTest() {
        assertTrue(database.registerUser("Jeff3", "1234"));
    }

    @Test
    void registerUserDupTest() {
        database.registerUser("Jeff3", "1234");
        assertFalse(database.registerUser("Jeff3", "1234"));
    }

    @Test
    void authenticateUserPassTest() {
        database.registerUser("Jeff3", "1234");
        assertTrue(database.authenticateUser("Jeff3", "1234"));
    }

    @Test
    void authenticateUserFailTest() {
        database.registerUser("Jeff3", "1234");
        assertFalse(database.authenticateUser("Jeff3", "1235"));
    }

}
