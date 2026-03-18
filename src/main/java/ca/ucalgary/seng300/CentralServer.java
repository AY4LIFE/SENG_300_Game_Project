package ca.ucalgary.seng300;
import java.net.ServerSocket;
import java.util.List;
import java.util.ArrayList;

public class CentralServer {

    private String serverIP;
    private int PORT;
    private ServerSocket serverSocket;

    // Classes haven't been made yet

//    private Database database;
//    private LobbyManager lobbyManager;
//    private List<ClientHandler> connectedClients;
//    private MatchmakingQueue matchmakingQueue;
//    private TurnManager turnManager;



    /**
     * Starts the server and begins listening for connections
     */
    public void startServer(){}

    /**
     * Closes the server and stops listening for connections
     */
    public void closeServer() {}

    /**
     * Accepts incoming client connections and assigns them a ClientHandler
     */
    public void acceptConnections() {}

    /**
     * Gets the ip for the server
     * @return serverIP as a string
     */
    public String getServerIP() { return "";}

    /**
     * Updates the lobby list
     */
    public void lobbyUpdate() {}

    /**
     * Shows all connected players,lobbies etc
     */
    public void displayServerStatus() {}

    /**
     * Matches players in queue based on their stats
     */
    public void processMatchmakingQueue() {}





}
