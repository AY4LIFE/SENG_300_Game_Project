package ca.ucalgary.seng300;

public class Protocol
{
    /** TCP port the game server listens on (must match CentralServer). */
    public static final int SERVER_PORT = 12345;
    /** Lobby size bounds; change these later to reopen larger lobbies. */
    public static final int MIN_LOBBY_PLAYERS = 2;
    public static final int MAX_LOBBY_PLAYERS = 2;

    public static final String LOGIN = "LOGIN";
    public static final String REGISTER = "REGISTER";
    public static final String CREATE_LOBBY = "CREATE_LOBBY";
    public static final String JOIN_PRIVATE_LOBBY = "JOIN_PRIVATE_LOBBY";
    public static final String KICK_PLAYER = "KICK_PLAYER";
    public static final String JOIN_QUEUE = "JOIN_QUEUE";
    public static final String LEAVE_QUEUE = "LEAVE_QUEUE";
    public static final String MATCH_FOUND = "MATCH_FOUND";

    /** GAME_MOVE:lobbyId:payload — relayed to the other lobby member (Checkers: r1,c1,r2,c2,done Connect4: column). */
    public static final String GAME_MOVE = "GAME_MOVE";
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
    public static final String GAME_MOVE = "GAME_MOVE";
    public static final String GET_QUEUE_LIST = "GET_QUEUE_LIST";
    public static final String QUEUE_LIST_DATA = "QUEUE_LIST_DATA";

    /** Client requests full state for one lobby (must be a member). */
    public static final String GET_LOBBY_DETAILS = "GET_LOBBY_DETAILS";
    /** Server: LOBBY_DETAILS_DATA:id:name:host:max:gameType:started:player1|player2|... */
    public static final String LOBBY_DETAILS_DATA = "LOBBY_DETAILS_DATA";

    /** Host-only: marks lobby as started (min 2 players). */
    public static final String START_GAME = "START_GAME";

    /** SEND_LOBBY_CHAT:lobbyId:message */
    public static final String SEND_LOBBY_CHAT = "SEND_LOBBY_CHAT";
    /** GET_LOBBY_CHAT:lobbyId — response LOBBY_CHAT_DATA:line1~line2~... (each line username|text) */
    public static final String GET_LOBBY_CHAT = "GET_LOBBY_CHAT";
    public static final String LOBBY_CHAT_DATA = "LOBBY_CHAT_DATA";

    /** FORFEIT_GAME:lobbyId — ends match, opponent wins, updates DB stats, lobby returns to waiting. */
    public static final String FORFEIT_GAME = "FORFEIT_GAME";

    /** Logged-in user stats refresh. */
    public static final String GET_PLAYER_STATS = "GET_PLAYER_STATS";
    public static final String PLAYER_STATS_DATA = "PLAYER_STATS_DATA";


}
