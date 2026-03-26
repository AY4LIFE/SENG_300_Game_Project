package ca.ucalgary.seng300;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import ca.ucalgary.seng300.Games.Checkers;

public class TestCheckers {
    private Checkers checkers;
    private Player playerOne;
    private Player playerTwo;

    @BeforeEach
    void setUp() {
        playerOne = new Player();
        playerOne.setUsername("Jeff");
        playerTwo = new Player();
        playerTwo.setUsername("Joe");
        checkers = new Checkers(1, playerOne, playerTwo);
    }

    @Test
    void isGameOverInitFalse() {
        assertFalse(checkers.isGameOver());
    }

    @Test
    void getWinnerInitNull() {
        assertNull(checkers.getWinner());
    }

    @Test
    void applyMoveValid() {
        int[] move = {2, 1, 3, 2};
        assertTrue(checkers.applyMove(move));
    }

    @Test
    void applyMoveInvalidNotInt() {
        assertFalse(checkers.applyMove("invalid"));
    }

    @Test
    void applyMoveInvalidWrongLength() {
        int[] move = {2, 1, 3};
        assertFalse(checkers.applyMove(move));
    }

    @Test
    void applyMoveOutOfBounds() {
        int[] move = {0, 0, -1, -1};
        assertFalse(checkers.applyMove(move));
    }

    @Test
    void isValidMoveValid() {
        int[] move = {2, 1, 3, 2};
        assertTrue(checkers.isValidMove(move, "Jeff"));
    }

    @Test
    void isValidMoveNotInt() {
        assertFalse(checkers.isValidMove("invalid", "Jeff"));
    }

    @Test
    void isValidMoveWrongLength() {
        int[] move = {2, 1, 3};
        assertFalse(checkers.isValidMove(move, "Jeff"));
    }

    @Test
    void isValidMoveOutOfBounds() {
        int[] move = {0, 0, -1, -1};
        assertFalse(checkers.isValidMove(move, "Jeff"));
    }

    @Test
    void getGameNameIsCheckers() {
        assertEquals("Checkers", checkers.getGameName());
    }

    @Test
    void getBoardStateStringNotNull() {
        assertNotNull(checkers.getBoardStateString());
    }

    @Test
    void getBoardStateStringNotEmpty() {
        assertFalse(checkers.getBoardStateString().isEmpty());
    }

    @Test
    void resetGameGameOver() {
        checkers.resetGame();
        assertFalse(checkers.isGameOver());
    }

    @Test
    void resetGameWinner() {
        checkers.resetGame();
        assertNull(checkers.getWinner());
    }

    @Test
    void resetGameBoardNotNull() {
        checkers.resetGame();
        assertNotNull(checkers.getBoardStateString());
    }

}
