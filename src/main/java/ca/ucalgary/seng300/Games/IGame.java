package ca.ucalgary.seng300.Games;

public interface IGame {
    void startGame();
    Boolean applyMove();
    Boolean isGameOver();
    String getWinner();

}
