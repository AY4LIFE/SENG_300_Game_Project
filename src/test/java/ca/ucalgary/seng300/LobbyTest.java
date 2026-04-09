package ca.ucalgary.seng300;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class LobbyTest {
    private Lobby lobby;

    @BeforeEach
    void setUp() {
        // Fixed: added required gameType argument to match 6-arg constructor
        lobby = new Lobby(1, "TestLobby", "host", 4, false, "Chess");
    }

    // getPlayerCount, getPlayers, getStatus, isStarted, isPrivate, getGameType
    // Tests that a newly created lobby has the correct default values
    @Test
    void testInitialState() {
        assertEquals(0, lobby.getPlayerCount());
        assertTrue(lobby.getPlayers().isEmpty());
        assertEquals(LobbyStatus.WAITING, lobby.getStatus());
        assertFalse(lobby.isStarted());
        assertFalse(lobby.isPrivate());
        assertEquals("Chess", lobby.getGameType());
    }

    // addPlayer, getPlayerCount, getPlayers
    // Tests that adding a new player succeeds, increments the count, and appears in the player list
    @Test
    void testAddPlayerReturnsTrue() {
        boolean result = lobby.addPlayer("alice");
        assertTrue(result);
        assertEquals(1, lobby.getPlayerCount());
        assertTrue(lobby.getPlayers().contains("alice"));
    }

    // addPlayer, getPlayerCount
    // Tests that adding the same player twice fails and count stays at 1
    @Test
    void testAddDuplicatePlayerReturnsFalse() {
        lobby.addPlayer("alice");
        boolean result = lobby.addPlayer("alice");
        assertFalse(result);
        assertEquals(1, lobby.getPlayerCount());
    }

    // addPlayer, isFull
    // Tests that adding a player to a full lobby fails
    @Test
    void testAddPlayerToFullLobbyReturnsFalse() {
        // Fixed: added required gameType argument
        lobby = new Lobby(1, "TestLobby", "host", 2, false, "Chess");
        lobby.addPlayer("alice");
        lobby.addPlayer("bob");
        boolean result = lobby.addPlayer("charlie");
        assertFalse(result);
    }

    // addPlayer, setStarted
    // Tests that adding a player to an already started lobby fails
    @Test
    void testAddPlayerToStartedLobbyReturnsFalse() {
        lobby.setStarted(true);
        boolean result = lobby.addPlayer("alice");
        assertFalse(result);
    }

    // addPlayer, getStatus, isFull
    // Tests that the lobby status changes to FULL when the last available slot is filled
    @Test
    void testAddPlayerStatusBecomesFullWhenFilled() {
        // Fixed: added required gameType argument
        lobby = new Lobby(1, "TestLobby", "host", 2, false, "Chess");
        lobby.addPlayer("alice");
        lobby.addPlayer("bob");
        assertEquals(LobbyStatus.FULL, lobby.getStatus());
        assertTrue(lobby.isFull());
    }

    // removePlayer, getPlayerCount, getPlayers
    // Tests that removing an existing player succeeds, decrements the count, and removes them from the list
    @Test
    void testRemovePlayerReturnsTrue() {
        lobby.addPlayer("alice");
        boolean result = lobby.removePlayer("alice");
        assertTrue(result);
        assertEquals(0, lobby.getPlayerCount());
        assertFalse(lobby.getPlayers().contains("alice"));
    }

    // removePlayer
    // Tests that removing a player who is not in the lobby fails
    @Test
    void testRemoveNonExistentPlayerReturnsFalse() {
        boolean result = lobby.removePlayer("ghost");
        assertFalse(result);
    }

    // removePlayer, getStatus, isFull
    // Tests that the lobby status reverts to WAITING when a player leaves a full lobby
    @Test
    void testRemovePlayerStatusRevertsFromFull() {
        // Fixed: added required gameType argument
        lobby = new Lobby(1, "TestLobby", "host", 2, false, "Chess");
        lobby.addPlayer("alice");
        lobby.addPlayer("bob");
        lobby.removePlayer("bob");
        assertEquals(LobbyStatus.WAITING, lobby.getStatus());
        assertFalse(lobby.isFull());
    }

    // removePlayer, isStarted
    // Tests that a player can be removed from a started lobby (no guard in removePlayer)
    @Test
    void testRemovePlayerFromStartedLobbySucceeds() {
        lobby.addPlayer("alice");
        lobby.setStarted(true);
        boolean result = lobby.removePlayer("alice");
        assertTrue(result);
        assertEquals(0, lobby.getPlayerCount());
    }

    // setStarted, isStarted, getStatus
    // Tests that starting the lobby sets isStarted to true and changes the status to IN_PROGRESS
    @Test
    void testSetStartedTrueSetsInProgress() {
        lobby.setStarted(true);
        assertTrue(lobby.isStarted());
        assertEquals(LobbyStatus.IN_PROGRESS, lobby.getStatus());
    }

    // setStarted, isStarted, getStatus
    // Tests that setStarted(false) clears isStarted but does NOT reset status from IN_PROGRESS
    // NOTE: this documents a known implementation gap — setStarted(false) does not restore status
    @Test
    void testSetStartedFalseDoesNotResetStatus() {
        lobby.setStarted(true);
        lobby.setStarted(false);
        assertFalse(lobby.isStarted());
        // Status remains IN_PROGRESS because setStarted(false) has no status reset logic
        assertEquals(LobbyStatus.IN_PROGRESS, lobby.getStatus());
    }

    // isHost
    // Tests that isHost correctly identifies the host and rejects non-host players
    @Test
    void testIsHost() {
        assertTrue(lobby.isHost("host"));
        assertFalse(lobby.isHost("alice"));
    }
}