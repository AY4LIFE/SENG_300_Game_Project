package ca.ucalgary.seng300.Games;
public enum MoveResult{
    SUCCESS("Success"),
    OUT_OF_BOUNDS("Move is outside the board"),
    INVALID_PIECE("You selected the wrong piece"),
    DESTINATION_OCCUPIED("Square is occupied"),
    ILLEGAL_DIRECTION("Invalid move direction");
    
    private final String message;

    MoveResult(String message){
        this.message = message;
    }

    @Override
    public String toString(){
        return message;
    }
}