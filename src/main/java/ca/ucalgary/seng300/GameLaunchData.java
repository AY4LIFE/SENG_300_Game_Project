package ca.ucalgary.seng300;

/**
 * Passed to game screens when starting from a multiplayer lobby.
 */
public class GameLaunchData {
    public final int lobbyId;
    public final String gameType;
    public final String opponentUsername;

    public GameLaunchData(int lobbyId, String gameType, String opponentUsername) {
        this.lobbyId = lobbyId;
        this.gameType = gameType != null ? gameType : "Checkers";
        this.opponentUsername = opponentUsername != null ? opponentUsername : "Opponent";
    }
}
