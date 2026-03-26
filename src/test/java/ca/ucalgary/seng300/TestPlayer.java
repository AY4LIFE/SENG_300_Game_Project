package ca.ucalgary.seng300;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestPlayer {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player();
    }

    @Test
    void getUsernameTest() {
        player.setUsername("Jeff");
        assertEquals("Jeff", player.getUsername());
    }

    @Test
    void getPasswordTest() {
        player.setPassword("Jeff22");
        assertEquals("Jeff22", player.getPassword());
    }

    @Test
    void getPlayerIdTest() {
        player.setPlayerId("Jeff-22");
        assertEquals("Jeff-22", player.getPlayerId());
    }

    @Test
    void getWinsTest() {
        player.setWins(6);
        assertEquals(6, player.getWins());
    }

    @Test
    void getLossesTest() {
        player.setLosses(2);
        assertEquals(2, player.getLosses());
    }

    @Test
    void getMatchesPlayedTest() {
        player.setMatchesPlayed(7);
        assertEquals(7, player.getMatchesPlayed());
    }

    @Test
    void getWinRateTest() {
        player.setWinRate(0.55);
        assertEquals(0.55, player.getWinRate());
    }

    @Test
    void getWinRateFormattedTest() {
        player.setWinRate(0.6667);
        assertEquals("66.67%", player.getWinRateFormatted());
    }

}
