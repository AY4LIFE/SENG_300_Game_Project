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
     * Get the winner's username
     */
    public String getWinner() {
        return this.winner;
    }


    /**
     * @param username the username of the winner is returned
     */
    public void setWinner(String username){
        this.winner = username;
        this.isGameOver = true; //now that there is a winner then the game is over
        this.gamePhase = GamePhase.COMPLETED; //completed game now
    }




    public String serialize(){


    }



}
