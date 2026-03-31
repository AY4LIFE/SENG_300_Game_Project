package ca.ucalgary.seng300;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;


public class LobbyManagerTest {
//    private Lobby lobby1;
//    private Lobby lobby2;

    @BeforeEach
    void setUp(){
//        lobbyManager = new LobbyManager();
//        lobby1 = lobbyManager.createPrivateLobby("Room1", "Lee", 5);
//        lobby2 = lobbyManager.createPrivateLobby("Room2", "Alize", 5);
    }

    /**
     * Tests that createPrivateLobby actually creates lobby
     */
    @Test
    void createPrivateLobbyCreatesLobby(){
//        Lobby newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 3);
//        assertNotNull(newLobby);
    }

    /**
     * Tests that createPrivateLobby actually saves the previously created lobby
     */
    @Test
    void createPrivateLobbySavesLobby(){
//        Lobby newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 4);
//        Lobby findLobby = lobbyManager.getLobbyByID(3);
//        assertEquals(newLobby, findLobby);
    }

    /**
     * Tests that createPrivateLobby increases the ids when lobbies are created
     */
    @Test
    void createPrivateLobbyIncreasesIds(){
//        Lobby newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 4);
//        assertEquals(lobby1, lobbyManager.getLobbyByID(1));
//        assertEquals(lobby2, lobbyManager.getLobbyByID(2));
//        assertEquals(newLobby, lobbyManager.getLobbyByID(3));
    }

    /**
     * Tests that createPrivateLobby saves the correct host name
     */
    @Test
    void createPrivateLobbySavesHostnameCorrectly(){
//        Lobby newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 4);
//        assertEquals("Bob", newLobby.getHostUsername());
    }
    /**
     * Test that the host should automatically be the first player in the lobby
     */
    @Test
    void createPrivateLobbyHostIsTheFirstPlayer(){
//        Lobby newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 4);
//        assertEquals(1, newLobby.getPlayerCount());
    }

    /**
     * Tests createPrivateLobby to see what happens when lobby name is null
     */
    @Test
    void createPrivateLobbyNullLobbyNameBehaviour(){
//        boolean throwsException = false;
//
//        try{
//            lobbyManager.createPrivateLobby(null, "Bob", 4);
//        } catch (Exception e) {
//            throwsException = true;
//        }
//
//        assertTrue(throwsException);
//        assertEquals(2, lobbyManager.getallLobbyList().size());
    }

    /**
     * Tests createPrivateLobby to see what happens when hostname is null
     */
    @Test
    void createPrivateLobbyNullLobbyHostnameBehaviour(){
//        boolean throwsException = false;
//
//        try{
//            newLobby = lobbyManager.createPrivateLobby("Room3", null, 4);
//        } catch (Exception e) {
//            throwsException = true;
//        }
//
//        assertTrue(throwsException);
//        assertEquals(2, lobbyManager.getallLobbyList().size());
    }

    /**
     * Tests createPrivateLobby to see what happens when there are 0 max players
     * How does it handle that case
     */
    @Test
    void createPrivateLobbyWithZeroPlayersThrowsExceptions(){
//        boolean throwsException = false;
//
//        try{
//            newLobby = lobbyManager.createPrivateLobby("Room3", "Bob", 0);
//        } catch (Exception e) {
//            throwsException = true;
//        }
//
//        assertTrue(throwsException);
//        assertEquals(2, lobbyManager.getallLobbyList().size());
    }


    /**
     * Tests createPrivateLobby does not allow a negative amount of players
     */
    @Test
    void createPrivateLobbyRejectsNegativeNumberOfPlayers(){
//        boolean throwsException = false;
//
//        try{
//           lobbyManager.createPrivateLobby("Room3", "Bob", -2);
//        } catch (Exception e) {
//            throwsException = true;
//        }
//        assertTrue(throwsException);
//        assertEquals(2, lobbyManager.getallLobbyList().size());
    }

    /**
     * Tests deleteLobby, actually removes an existing lobby
     */
    @Test
    void deleteLobbyRemovesLobby(){
//        lobbyManager.deleteLobby(1);
//        assertNull(lobbyManager.getLobby(1));
    }

    /**
     * Tests deleteLobby to see how it handles deleting a lobby that does not exist
     */
    @Test
    void deleteLobbyStaysTheSameWhenDeletingNonExistingLobby(){
//        lobbyManager.deleteLobby(58);
//        assertEquals(2, lobbyManager.getallLobbyList().size());
    }

    /**
     * Tests getLobby to see if it returns the correct lobby when given a valid ID
     */
    @Test
    void getLobbyReturnsCorrectLobby(){
//        Lobby findLobby = lobbyManager.getLobby(1);
//        assertEquals(lobby1, findLobby);
    }

    /**
     * Tests getLobby to see if it returns null for an invalid ID
     */
    @Test
    void getLobbyReturnsNullForInvalidID(){
//        Lobby findLobby = lobbyManager.getLobby(58);
//        assertNull(findLobby);
    }


    /**
     * Tests getLobbyByID to see if it returns the correct lobby for a valid ID
     */
    @Test
    void getLobbyByIDReturnsCorrectLobby(){
//        Lobby findLobby = lobbyManager.getLobbyByID(2);
//        assertEquals(lobby2, findLobby);
    }

    /**
     * Tests getLobbyByID to see if it returns null for a missing lobby ID
     */
    @Test
    void getLobbyByIDReturnsNullForMissingNullID(){
//        Lobby findLobby = lobbyManager.getLobbyByID(58);
//        assertNull(findLobby);
    }

    /**
     * Tests getLobbyByID returns null when there are no lobbies at all
     */
    @Test
    void getLobbyByIDReturnsNullForNoLobbies(){
//        lobbyManager = new LobbyManager();
//        Lobby findLobby = lobbyManager.getLobbyByID(1);
//        assertNull(findLobby);
    }

    /**
     * Tests getallLobbyList to see if it correctly returns a list containing lobby1 & lobby2
     */
    @Test
    void getallLobbyListCorrectlyReturnsAllStoredLobbies(){
//        List<Lobby> lobbies = lobbyManager.getallLobbyList();
//        assertEquals(2, lobbies.size());
    }

    /**
     * Tests getallLobbyList to see if it returns a copy of the list
     */
    @Test
    void getallLobbyListCorrectlyReturnsACopyOfTheList(){
//        List<Lobby> lobbies = lobbyManager.getallLobbyList();
//        lobbies.clear();
//        assertEquals(2, lobbyManager.getallLobbyList().size());
    }

    /**
     * Tests removePlayerFromLobby to see if removing a player from a lobby that does not exist
     * returns false
     */
    @Test
    void removePlayerFromNonExistingLobbyReturnsFalse(){
//        boolean result = lobbyManager.removePlayerFromLobby(99, "Charlie");
//        assertFalse(result);
    }

    /**
     * Tests removePlayerFromLobby to see if removing a player from a real lobby
     * returns true
     */
    @Test
    void removePlayerFromRealLobbyReturnsTrue(){
//        boolean result = lobbyManager.removePlayerFromLobby(2, "Alize");
//        assertTrue(result);
    }

    /**
     * Tests that the lobby is deleted when the last player is removed
     * method: removePlayerFromLobby
     */
    @Test
    void removePlayerFromLobbyDeletesLobbyAfterLastPlayerIsGone(){
//        lobbyManager.removePlayerFromLobby(2, "Alize");
//        assertNull(lobbyManager.getLobby(2));
    }

    /**
     * Tests kickPlayerFromLobby to see that kicking a player from a lobby
     * that does not exist returns false
     */
    @Test
    void kickPlayerFromNonExistingLobbyIsFalse(){
//        boolean result = lobbyManager.kickPlayerFromLobby(52, "bob", "Alize");
//        assertFalse(result);
    }

    /**
     * Tests kickPlayerFromLobby to see if non host players can kick player
     */
    @Test
    void doNonHostPlayersHaveKickPlayerFromLobbyPrivileges(){
//        lobby1.addPlayer("Bob");
//        boolean result = lobbyManager.kickPlayerFromLobby(1, "Bob", "Lucy");
//        assertFalse(result);
//        assertEquals(2, lobby1.getPlayerCount());
    }

    /**
     * Tests kickPlayerFromLobby to see if only the host can kick player
     */
    @Test
    void doesHostHaveThePrivilegeToKickPlayerFromLobby(){
//        lobby1.addPlayer("Bob");
//        boolean result = lobbyManager.kickPlayerFromLobby(1, "Bob", "Lee");
//        assertTrue(result);
//        assertEquals(1, lobby1.getPlayerCount());
    }

    /**
     * Tests kickPlayerFromLobby to see if a kicked player is actually removed
     * from the lobby
     */
    @Test
    void kickPlayerIsReallyRemovedFromLobby(){
//        lobby1.addPlayer("Bob");
//        lobbyManager.kickPlayerFromLobby(1, "Bob", "Lee");
//        boolean removeAgain = lobbyManager.removePlayerFromLobby(1, "Bob");
//        assertFalse(removeAgain);
    }


    /**
     * Tests removePlayerFromAllLobbies to see if a player is really
     * removed from every lobby that they are in
     */
    @Test
    void removePlayerFromAllLobbiesReallyRemovesThePlayer(){
//        lobby1.addPlayer("Bob");
//        lobby2.addPlayer("Bob");
//        lobbyManager.removePlayerFromAllLobbies("Bob");
//
//        boolean removedFromLobby1 = lobby1.removePlayer("Bob");
//        boolean removedFromLobby2 = lobby2.removePlayer("Bob");
//
//        assertFalse(removedFromLobby1);
//        assertFalse(removedFromLobby2);
    }

    /**
     * Tests removePlayerFromAllLobbies to see if lobbies are deleted if
     * removing players makes them empty
     */
    @Test
    void removePlayerFromAllLobbiesDeletesLobbies(){
//        lobbyManager.removePlayerFromAllLobbies("Alize");
//        lobbyManager.removePlayerFromAllLobbies("Lee");
//        assertTrue(lobbyManager.getallLobbyList().isEmpty());
    }

    /**
     * Tests removePlayerFromAllLobbies to see what happens if the username is null
     */
    @Test
    void removePlayerFromAllLobbiesWhenUsernameIsNull(){
//        boolean throwsException = false;
//
//        try{
//            lobbyManager.removePlayerFromAllLobbies(null);
//        } catch (Exception e) {
//            throwsException = true;
//        }
//        assertFalse(throwsException);
    }
}
