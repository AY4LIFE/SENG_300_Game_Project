package ca.ucalgary.seng300;

/**
 * This is the enum representing the possible phases of a game session
 * This would also be shared between the client and server
 */


public enum GamePhase {
    WAITING, // Game is not started yet, i.e. in the lobby
    IN_PROGRESS, // Game is currently being played
    PAUSED, //Game is temporarily paused (if that is a possible option)
    COMPLETED, // Game is finished
}
