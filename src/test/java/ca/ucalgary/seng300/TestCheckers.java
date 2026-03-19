package ca.ucalgary.seng300;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
// import static org.junit.jupiter.api.Assertions.*;
// import ca.ucalgary.seng300.Games.Checkers;

public class TestCheckers {
    // private Checkers checkers;

    @BeforeEach
    void setUp() {
        // checkers = new Checkers();
    }

    @Test
    void isGameOverInitFalse() {
        // assertFalse(checkers.isGameOver());
    }

    @Test
    void isGameOverTrueAfterSet() {
        // setField("gameOver", true);
        // assertTrue(checkers.isGameOver());
    }

    @Test
    void getWinnerInitNull() {
        // assertNull(checkers.getWinner());
    }

    @Test
    void getWinnerReturnsBlack() {
        // setField("winnerUsername", "BLACK");
        // assertEquals("BLACK", checkers.getWinner());
    }

    @Test
    void getWinnerReturnsRed() {
        // setField("winnerUsername", "RED");
        // assertEquals("RED", checkers.getWinner());
    }

    @Test
    void applyMoveInitFalse() {
        // assertFalse(checkers.applyMove());
    }

    @Test
    void applyMoveTrueAfterSet() {
        // setField("appliedMove", true);
        // assertTrue(checkers.applyMove());
    }
}
