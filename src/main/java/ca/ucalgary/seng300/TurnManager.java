package ca.ucalgary.seng300;

import java.util.ArrayList;
import java.util.List;

public class TurnManager {
    private int currentTurnIndex; //index of whos turn it currently is in the lobby
    private List<String> playerOrder; // ordered list of player usernames
    private GameState gameState; //current ga,e state that the turn manager is connected to
    private int lobbyID;
    private int turnNumber; //additional attribute to track total # of turns

    /**
     * Constructor
     * @param lobbyID The lobby this turn manager belongs to
     * @param players List of player usernames in turn order
     * @param gameState The game state to manage
     */
    public TurnManager(int lobbyID, List<String> players, GameState gameState) {
        this.lobbyID = lobbyID;
        this.playerOrder = new ArrayList<>(players);
        this.gameState = gameState;
        this.currentTurnIndex = 0; //start at 0 to track players turn
        this.turnNumber = 0;
    }

    /**
     *
     * @return the username of whoever's turn it is
     */
    public String getCurrentPlayer(){
        if (playerOrder.isEmpty()) {
            return null;
        }
        return playerOrder.get(currentTurnIndex);
    }

    /**
     * Moves to the next player in the order
     */
    public void advanceTurn(){
        if (playerOrder.isEmpty()) {
            return;
        }
        currentTurnIndex = (currentTurnIndex + 1) % playerOrder.size(); //to account for if it goes over i.e. 3 players and 3 +1 mod 3 = 1
        turnNumber++;
        System.out.println("[TurnManager] Turn advanced to " + getCurrentPlayer() + " (Turn #" + turnNumber + ")");
    }

    /**
     * checks if it is the username players turn
     * @param username of user to check
     * @return true if it is their turn or false otherwise
     */
    public boolean isPlayerTurn(String username){
        if (username == null || playerOrder.isEmpty()) { //empty username or player order
            return false;
        }
        return username.equals(getCurrentPlayer());
    }

    /**
     * Reset back to the first player, used at the start of a game
     */
    public void resetTurns(){
        currentTurnIndex = 0;
        turnNumber = 0;
        System.out.println("[TurnManager] Turns reset. Starting with " + getCurrentPlayer());
    }

    /**
     * Simple getter
     * @return the integer value of how many turns have passed
     */
    public int getTurnNumber(){
        return turnNumber;
    }


    // additonal getters to support the game state
    /**
     * Getter for the current turn index (position in player order)
     * @return Current index in player order
     */
    public int getCurrentTurnIndex() {
        return currentTurnIndex;
    }

    /**
     * Get the complete player order
     * @return List of player usernames in turn order
     */
    public List<String> getPlayerOrder() {
        return new ArrayList<>(playerOrder);
    }

    /**
     * Get the lobby ID this turn manager belongs to
     * @return Lobby ID
     */
    public int getLobbyID() {
        return lobbyID;
    }

    /**
     * Get the game state this turn manager is managing
     * @return GameState object
     */
    public GameState getGameState() {
        return gameState;
    }

    /**
     * Set a new player order that is passed as a parameter, for if there is a game restart or player changes
     * @param players New player order
     */
    public void setPlayerOrder(List<String> players) {
        this.playerOrder = new ArrayList<>(players);
        this.currentTurnIndex = 0;
        this.turnNumber = 0;
    }

    /**
     * Remove a player from the turn order if they disconnect or something
     * @param username Player to remove
     * @return true if player was removed, false if not found
     */
    public boolean removePlayer(String username) {
        int removedIndex = playerOrder.indexOf(username);
        if (removedIndex == -1) {
            return false;
        }

        playerOrder.remove(removedIndex);

        if (removedIndex < currentTurnIndex) {
            // A player before the current one was removed so we need to shift index
            currentTurnIndex--;
        } else if (currentTurnIndex >= playerOrder.size() && !playerOrder.isEmpty()) {
            // Current player was at the end and the list shrank so wrap around
            currentTurnIndex = 0;
        }

        System.out.println("[TurnManager] Removed player: " + username);
        return true;
    }

    /**
     * Get number of players in the turn order
     * @return Player count
     */
    public int getPlayerCount() {
        return playerOrder.size();
    }

    @Override
    /**
     * For debugging and testing purposes
     */
    public String toString() {
        return String.format("TurnManager[Lobby: %d, Current: %s, Turn: %d, Players: %d]",
                lobbyID, getCurrentPlayer(), turnNumber, playerOrder.size());
    }

}
