package ca.ucalgary.seng300.Games;

public interface GameEngine {
    void createInitialState();
    void validateMove();
    void applyMove();
    void evaluateEnd();

}
