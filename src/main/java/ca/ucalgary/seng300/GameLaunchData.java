package ca.ucalgary.seng300;

/**
 * Passed to game screens when starting from a multiplayer lobby or matchmaking.
 * {@code localPlaysAsPlayerOne} means this client is Checkers black (player one) / Connect4 first player (red).
 */
public class GameLaunchData {
    public final int lobbyId;
    public final String gameType;
    public final String opponentUsername;
    public final boolean localPlaysAsPlayerOne;

    public GameLaunchData(int lobbyId, String gameType, String opponentUsername) {
        this(lobbyId, gameType, opponentUsername, true);
    }

    public GameLaunchData(int lobbyId, String gameType, String opponentUsername, boolean localPlaysAsPlayerOne) {
        this.lobbyId = lobbyId;
        this.gameType = gameType != null ? gameType : "Checkers";
        this.opponentUsername = opponentUsername != null ? opponentUsername : "Opponent";
        this.localPlaysAsPlayerOne = localPlaysAsPlayerOne;
    }
}
