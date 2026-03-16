package ca.ucalgary.seng300;

public class GameState {
    private int lobbyID; // ID for the lobby that the game belongs to
    private GamePhase gamePhase; //current phase of the game
    private Object boardData; //game specific board data (generic Object for now)
    private String winner; //winner of the games username (usernames are unique and can't be the same)
    private boolean isGameOver; //checks whether the game has ended

    public GamePhase getPhase() { //returns the current game phase

        return null;
    }


    public void setPhase(GamePhase phase) {

    }


    public Object getBoardData() {

        return boardData;
    }


    public void setBoardData(Object data) {



    }


    public void setWinner(String username){

    }

    public boolean isGameOver() {


    }


    public String serialize(){


    }



}
