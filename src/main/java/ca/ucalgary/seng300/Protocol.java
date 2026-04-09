package ca.ucalgary.seng300;

public class Protocol
{
    /** TCP port the game server listens on (must match CentralServer). */
    public static final int SERVER_PORT = 12345;

    public static final String LOGIN = "LOGIN";
    public static final String REGISTER = "REGISTER";
    public static final String CREATE_LOBBY = "CREATE_LOBBY";
    public static final String JOIN_PRIVATE_LOBBY = "JOIN_PRIVATE_LOBBY";
    public static final String KICK_PLAYER = "KICK_PLAYER";
    public static final String JOIN_QUEUE = "JOIN_QUEUE";
    public static final String LEAVE_QUEUE = "LEAVE_QUEUE";
    public static final String MATCH_FOUND = "MATCH_FOUND";
    public static final String QUEUE_UPDATE = "QUEUE_UPDATE";
    public static final String WAITING_LINE = "WAITING_LINE";
    public static final String ERROR = "ERROR";
    public static final String DISCONNECT = "DISCONNECT";
    public static final String DELIMITER = ":";
    public static final String CREATE_PRIVATE_LOBBY = "CREATE_PRIVATE_LOBBY";
    public static final String LEAVE_LOBBY = "LEAVE_LOBBY";
    public static final String GET_LEADERBOARD = "GET_LEADERBOARD";
    public static final String SUCCESS = "SUCCESS";
    public static final String LOBBY_UPDATE = "LOBBY_UPDATE";
    public static final String JOIN_LOBBY = "JOIN_LOBBY";
    public static final String GET_LOBBY_LIST = "GET_LOBBY_LIST";
    public static final String LOBBY_LIST_DATA = "LOBBY_LIST_DATA";

    /** Client requests full state for one lobby (must be a member). */
    public static final String GET_LOBBY_DETAILS = "GET_LOBBY_DETAILS";
    /** Server: LOBBY_DETAILS_DATA:id:name:host:max:gameType:started:player1|player2|... */
    public static final String LOBBY_DETAILS_DATA = "LOBBY_DETAILS_DATA";

    /** Host-only: marks lobby as started (min 2 players). */
    public static final String START_GAME = "START_GAME";


}
