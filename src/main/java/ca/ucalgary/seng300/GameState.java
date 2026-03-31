package ca.ucalgary.seng300;

/**
 * Tracks the state of the game, including the phase, board data, and outcome
 */

public class GameState {
    private int lobbyID; // ID for the lobby that the game belongs to
    private GamePhase gamePhase; //current phase of the game
    private Object boardData; //game specific board data (generic Object for now)
    private String winner; //winner of the games username (usernames are unique and can't be the same)
    private boolean isGameOver; //checks whether the game has ended


    /**
     * Constructor for the GameState
     * @param lobbyID is the lobby that the game state correspinds to
     */
    public GameState(int lobbyID) {
        this.lobbyID = lobbyID;
        this.gamePhase = GamePhase.WAITING; //initial state
        this.boardData = null;
        this.winner = null;
        this.isGameOver = false;
    }


    /**
     * @return the current game phase
     */
    public GamePhase getPhase() { //returns the current game phase
        return this.gamePhase;
    }

    /**
     * @param phase the new value for the game phase
     */
    public void setPhase(GamePhase phase) {
        this.gamePhase = phase;
    }

    /**
     * @return the current board data
     */
    public Object getBoardData() {
        return boardData;
    }

    /**
     * @param data sets the board data to the data param
     */
    public void setBoardData(Object data) {
        this.boardData = data;
    }


    /**
     * @return the value of whether the game is over or not
     */
    public boolean isGameOver() {
        return this.isGameOver;
    }

    /**
     * Sets the game boolean and game phase once the game is completed.
     * @param gameOver the bool for the game state
     */
    public void setGameOver(boolean gameOver) {
        this.isGameOver = gameOver;
        if (isGameOver) {
            this.gamePhase = GamePhase.COMPLETED;
        }
    }

    /**
     * Get the winner's username
     */
    public String getWinner() {
        return this.winner;
    }


    /**
     * @param username the username of the winner is returned
     */
    public void setWinner(String username){
        if (username == null) {
            return; //no winner doesn't end the game
        }
        this.winner = username;
        setGameOver(true);
    }


    /**
     * Converts this game data into a string to be passed over the network
     * the format is lobbyID|phase|winner|isGameOver|boardData
     * @return
     */
    public String serialize() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.lobbyID).append("|");
        sb.append(this.gamePhase.name()).append("|");

        if (this.winner != null) {
            sb.append(this.winner);
        } else {
            sb.append("null");
        }
        sb.append("|");

        sb.append(this.isGameOver).append("|");

        if (this.boardData != null) {
            sb.append(this.boardData);
        } else {
            sb.append("null");
        }
        sb.append("|");

        return sb.toString(); //not the overwritable toString but stringbuilder
    }

    /**
     * Deserialize the game state after it has been received
     * @param data the game strinf serialized
     * @return GameState object
     */
    public static GameState deserialize(String data) {
        String[] parts = data.split("\\|");
        int lobbyID = Integer.parseInt(parts[0]);
        GameState state = new GameState(lobbyID);
        state.setPhase(GamePhase.valueOf(parts[1]));

        if (parts[2].equals("null")) {
            state.winner = null;
        } else {
            state.winner = parts[2];
        }
        state.isGameOver = Boolean.parseBoolean(parts[3]);

        // Restore board data
        if (parts.length > 4 && !parts[4].equals("null")) {
            state.setBoardData(parts[4]);
        }

        return state;
    }

    /**
     * Ends the game as a draw with no winner.
     */
    public void setDraw() {
        this.winner = "DRAW";
        setGameOver(true);
    }


}
