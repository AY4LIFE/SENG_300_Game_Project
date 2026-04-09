package ca.ucalgary.seng300;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;


public class LobbyManagerTest {
    private LobbyManager lobbyManager;
    private Lobby lobby1;
    private Lobby lobby2;

    @BeforeEach
    void setUp(){
        lobbyManager = new LobbyManager();
        lobby1 = lobbyManager.createPrivateLobby("Room1", "Lee", 5, "Connect4");
        lobby2 = lobbyManager.createPrivateLobby("Room2", "Alize", 4, "Checkers");
    }

    /**
     * Tests that createPrivateLobby creates and stores a new lobby
     */
    @Test
    void createPrivateLobbyCreatesLobby(){
        Lobby newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 6, "Connect4");
        assertNotNull(newLobby);
        assertEquals(newLobby, lobbyManager.getLobby(3));
        assertEquals(3, lobbyManager.getAllLobbies().size());
    }

    /**
     * Tests that createPrivateLobby actually saves the previously created lobby
     */
    @Test
    void createPrivateLobbySavesLobby(){
        Lobby newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 4, "Connect4");
        Lobby findLobby = lobbyManager.getLobbyByID(3);
        assertEquals(newLobby, findLobby);
    }

    /**
     * Test that createPrivateLobby adds the host as the first player
     */
    @Test
    void createPrivateLobbyHostIsTheFirstPlayer(){
        Lobby newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 6, "Checkers");
        assertEquals("Bob", newLobby.getHostUsername());
        assertEquals(1, newLobby.getPlayerCount());
        assertTrue(newLobby.getPlayers().contains("Bob")); //Relies on lobby class for getPlayers()
    }

    /**
     * Tests createPrivateLobby to see if each created lobby has a unique ID
     */
    @Test
    void createPrivateLobbyUniqueIDs(){
        assertEquals(1, lobby1.getLobbyID());
        assertEquals(2, lobby2.getLobbyID());
    }

    /**
     * Tests createPrivateLobby increases Lobby Ids when more lobbies are created
     */
    @Test
    void createPrivateLobbyIncrementsIDs(){
        Lobby newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 6, "Connect4");
        assertEquals(3, newLobby.getLobbyID());
    }

    /**
     * Tests that createPrivateLobby correctly stores the game type
     */
    @Test
    void createPrivateLobbyStoresCorrectGameType(){
        Lobby l1 = lobbyManager.createPrivateLobby("Room3", "Bob", 6, "Connect4");
        Lobby l2 = lobbyManager.createPrivateLobby("Room4", "Mia", 3, "Checkers");
        assertEquals("Connect4", l1.getGameType());
        assertEquals("Checkers", l2.getGameType());
    }

    /**
     * Tests deleteLobby, actually removes an existing lobby
     */
    @Test
    void deleteLobbyRemovesLobby(){
        lobbyManager.deleteLobby(1);
        assertNull(lobbyManager.getLobby(1));
        assertEquals(1, lobbyManager.getAllLobbies().size());
    }

    /**
     * Tests deleteLobby to see how it handles deleting a lobby that does not exist
     */
    @Test
    void deleteLobbyStaysTheSameWhenDeletingNonExistingLobby(){
        lobbyManager.deleteLobby(58);
        assertEquals(2, lobbyManager.getAllLobbies().size());
        assertNotNull(lobbyManager.getLobby(1));
        assertNotNull(lobbyManager.getLobby(2));
    }

    /**
     * Tests getLobby to see if it returns the correct lobby when given a valid ID
     */
    @Test
    void getLobbyReturnsCorrectLobby(){
        assertEquals(lobby1, lobbyManager.getLobby(1));
        assertEquals(lobby2, lobbyManager.getLobby(2));
    }

    /**
     * Tests getLobby to see if it returns null for an invalid ID
     */
    @Test
    void getLobbyReturnsNullForInvalidID(){
        Lobby findLobby = lobbyManager.getLobby(58);
        assertNull(findLobby);
    }

    /**
     * Tests getLobbyByID returns null when there are no lobbies at all
     */
    @Test
    void getLobbyByIDReturnsNullForNoLobbies(){
        lobbyManager = new LobbyManager();
        Lobby findLobby = lobbyManager.getLobbyByID(1);
        assertNull(findLobby);
    }

    /**
     * Tests getAllLobbies to see if it correctly returns a list containing lobby1 & lobby2
     */
    @Test
    void getAllLobbiesCorrectlyReturnsAllStoredLobbies(){
        List<Lobby> allLobbies = lobbyManager.getAllLobbies();
        assertEquals(2, allLobbies.size());
        assertTrue(allLobbies.contains(lobby1));
        assertTrue(allLobbies.contains(lobby2));
    }

    /**
     * Tests getAllLobbies to see if it returns a copy of the list
     */
    @Test
    void getAllLobbiesCorrectlyReturnsACopyOfTheList(){
        List<Lobby> list = lobbyManager.getAllLobbies();
        list.clear();
        assertEquals(2, lobbyManager.getAllLobbies().size());
    }

    /**
     * Tests removePlayerFromLobby to see if removing a player from a lobby that does not exist
     * returns false
     */
    @Test
    void removePlayerFromNonExistingLobbyReturnsFalse(){
        boolean result = lobbyManager.removePlayerFromLobby(99, "Charlie");
        assertFalse(result);
    }

    /**
     * Tests removePlayerFromLobby is false when the player is not in the lobby
     */
    @Test
    void removePlayerFromLobbyReturnsFalseWhenPlayerNotInLobby(){
        boolean result = lobbyManager.removePlayerFromLobby(1, "Charlie");
        assertFalse(result);
        assertEquals(1, lobby1.getPlayerCount());
    }

    /**
     * Tests removePlayerFromLobby to see if removing a player from a real lobby
     * returns true
     */
    @Test
    void removeExistingPlayerFromRealLobby(){
        lobby1.addPlayer("Bob");
        boolean result = lobbyManager.removePlayerFromLobby(1, "Bob");
        assertTrue(result);
        assertEquals(1, lobby1.getPlayerCount());
        assertFalse(lobby1.getPlayers().contains("Bob"));
    }

    /**
     * Tests that the lobby is deleted when the last player is removed
     * method: removePlayerFromLobby
     */
    @Test
    void removePlayerFromLobbyDeletesLobbyAfterLastPlayerIsGone(){
        boolean result = lobbyManager.removePlayerFromLobby(2, "Alize");
        assertTrue(result);
        assertNull(lobbyManager.getLobby(2));
    }

    /**
     * Tests kickPlayerFromLobby to see that kicking a player from a lobby
     * that does not exist returns false
     */
    @Test
    void kickPlayerFromNonExistingLobbyIsFalse(){
        boolean result = lobbyManager.kickPlayerFromLobby(52, "Bob", "Alize");
        assertFalse(result);
    }

    /**
     * Tests kickPlayerFromLobby to see if non host players can kick player
     */
    @Test
    void doNonHostPlayersHaveKickPlayerFromLobbyPrivileges(){
        lobby1.addPlayer("Bob");
        boolean result = lobbyManager.kickPlayerFromLobby(1, "Bob", "Lucy");
        assertFalse(result);
        assertEquals(2, lobby1.getPlayerCount());
        assertTrue(lobby1.getPlayers().contains("Bob"));
    }

    /**
     * Tests kickPlayerFromLobby to see if only the host can kick player
     */
    @Test
    void doesHostHaveThePrivilegeToKickPlayerFromLobby(){
        lobby1.addPlayer("Bob");
        boolean result = lobbyManager.kickPlayerFromLobby(1, "Bob", "Lee");
        assertTrue(result);
        assertEquals(1, lobby1.getPlayerCount());
        assertFalse(lobby1.getPlayers().contains("Bob"));
    }

    /**
     * Tests kickPlayerFromLobby to see if a kicked player is actually removed
     * from the lobby
     */
    @Test
    void kickPlayerIsReallyRemovedFromLobby(){
        lobby1.addPlayer("Bob");
        lobbyManager.kickPlayerFromLobby(1, "Bob", "Lee");
        boolean removeAgain = lobbyManager.removePlayerFromLobby(1, "Bob");
        assertFalse(removeAgain);
    }


    /**
     * Tests removePlayerFromAllLobbies to see if a player is really
     * removed from every lobby that they are in
     */
    @Test
    void removePlayerFromAllLobbiesReallyRemovesThePlayer(){
        lobby1.addPlayer("Bob");
        lobby2.addPlayer("Bob");
        lobbyManager.removePlayerFromAllLobbies("Bob");

        assertEquals(1, lobby1.getPlayerCount());
        assertEquals(1, lobby2.getPlayerCount());
        assertFalse(lobby1.getPlayers().contains("Bob"));
        assertFalse(lobby2.getPlayers().contains("Bob"));
    }

    /**
     * Tests removePlayerFromAllLobbies to see if lobbies are deleted if
     * removing players makes them empty
     */
    @Test
    void removePlayerFromAllLobbiesDeletesLobbies(){
        lobbyManager.removePlayerFromAllLobbies("Alize");
        lobbyManager.removePlayerFromAllLobbies("Lee");
        assertNull(lobbyManager.getLobby(1));
        assertNull(lobbyManager.getLobby(2));
    }
}
