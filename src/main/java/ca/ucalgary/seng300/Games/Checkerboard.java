package ca.ucalgary.seng300.Games;

// TODO: Recode as needed

/**
 * The Checkerboard class stores pieces, validates moves, and knows piece counts.
 */
public class Checkerboard {
    private int[][] checkerboard;
    private final int SIZE = 8;
    public static int EMPTY = 0;
    public static final int BLACK = 1;
    public static final int RED = 2;
    public static final int BLACK_KING = 3;
    public static final int RED_KING = 4;

    public Checkerboard() {
        checkerboard = new int[SIZE][SIZE];
        initializeBoard();
    }

    public int[][] getBoard() { return checkerboard; }

    // These are the helper functions to help check whether a peace is Red, Black, or even a King
    private boolean isBlack(int piece) {
        return piece == BLACK || piece == BLACK_KING;
    }

    private boolean isRed(int piece) {
        return piece == RED || piece == RED_KING;
    }

    private boolean isKing(int piece) {
        return piece == BLACK_KING || piece == RED_KING;
    }

    /**
     * This function is used to initialize the board when starting to play
     */
    public void initializeBoard() {
        for (int row = 0; row < SIZE; row++){
            for (int col = 0; col < SIZE; col++){
                if ((row + col) % 2 == 1){ // Making sure the pieces only appear at the black spots in the board
                    if (row < 3) checkerboard[row][col] = BLACK; // The upper row of the board belongs to Black pieces
                    else if (row > 4) checkerboard[row][col] = RED; // The lower row belongs to Red pieces
                    else checkerboard[row][col] = EMPTY;
                }
                else checkerboard[row][col] = EMPTY;
            }
        }
    }

    /**
     * This function prints the current state of the board
     */
    public void printBoard() {
        System.out.print("  ");
        for (int col = 0; col < SIZE; col++){
            System.out.print(col + " "); // First print the column numbers
        }
        System.out.print("\n");

        for (int row = 0; row < SIZE; row++){
            System.out.print(row + " "); // Then print the row numbers

            for (int col = 0; col < SIZE; col++){
                if (checkerboard[row][col] == EMPTY){System.out.print(". ");}
                if (checkerboard[row][col] == BLACK){System.out.print("b ");}
                if (checkerboard[row][col] == RED){System.out.print("r ");}
            }
            System.out.println();
        }
    }

    /**
     * For transferring the board over the network for multiplayer
     * @return
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                sb.append(checkerboard[row][col]).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }


    /**
     * Determines if the start or end position of a piece is out of bounds.
     *
     * @param startRow the row where the piece starts
     * @param startCol the column where the piece starts
     * @param endRow the row where the piece ends
     * @param endCol the column where the piece ends
     */
    public boolean outOfBounds(int startRow, int startCol, int endRow, int endCol) {
        return startRow < 0 || startRow >= SIZE ||
                startCol < 0 || startCol >= SIZE ||
                endRow < 0 || endRow >= SIZE ||
                endCol < 0 || endCol >= SIZE;
    }

    /**
     * Determines if the player is using an invalid piece (the piece doesn't exist or is the wrong colour).
     *
     * @param piece the piece to check
     * @param currentPlayer the player to check
     */
    public boolean usingInvalidPiece(int piece, int currentPlayer) {
        return piece == EMPTY ||
                currentPlayer == BLACK && !isBlack(piece) ||
                currentPlayer == RED && !isRed(piece);
    }

    /**
     * Removes captured pieces from the board.
     *
     * @param startRow the row where the piece starts
     * @param startCol the column where the piece starts
     * @param endRow the row where the piece ends
     * @param endCol the column where the piece ends
     * @param piece the piece that moves
     * @param capturedRow the row of the captured piece
     * @param capturedCol the column of the captured piece
     * @return true
     */
    public boolean capturePiece(int startRow, int startCol, int endRow, int endCol, int piece,
                                int capturedRow, int capturedCol) {
        checkerboard[endRow][endCol] = piece;
        checkerboard[startRow][startCol] = EMPTY;
        checkerboard[capturedRow][capturedCol] = EMPTY;
        return true;
    }

    /**
     * Makes a piece a king if it reaches the end of the board.
     *
     * @param endRow the row where the piece ends
     * @param endCol the column where the piece ends
     * @param piece the piece to check
     * @return true
     */
    public boolean makeKing(int endRow, int endCol, int piece) {
        if (piece == BLACK && endRow == SIZE - 1)
            checkerboard[endRow][endCol] = BLACK_KING;
        if (piece == RED && endRow == 0)
            checkerboard[endRow][endCol] = RED_KING;
        return true;
    }

    /**
     * Applies a normal move to a king piece.
     *
     * @param startRow the row where the piece starts
     * @param startCol the column where the piece starts
     * @param endRow the row where the piece ends
     * @param endCol the column where the piece ends
     * @param piece the piece that moves
     * @return true
     */
    public boolean kingNormalMove(int startRow, int startCol, int endRow, int endCol, int piece) {
        checkerboard[endRow][endCol] = piece;
        checkerboard[startRow][startCol] = EMPTY;
        return true;
    }

    /**
     * Applies a capture move to a king piece.
     *
     * @param startRow the row where the piece starts
     * @param startCol the column where the piece starts
     * @param endRow the row where the piece ends
     * @param endCol the column where the piece ends
     * @param piece the piece that moves
     * @return true
     */
    public boolean kingCaptureMove(int startRow, int startCol, int endRow, int endCol, int piece) {
        int capturedRow = (startRow + endRow) / 2;
        int capturedCol = (startCol + endCol) / 2;
        int capturedPiece = checkerboard[capturedRow][capturedCol];

        // If Captured move is valid, remove the captured pieces
        if ((isBlack(piece) && isRed(capturedPiece)) ||
                (isRed(piece) && isBlack(capturedPiece))){
            return capturePiece(startRow, startCol, endRow, endCol, piece, capturedRow, capturedCol);
        }
        return false;
    }

    /**
     * Applies a normal move to a piece.
     *
     * @param startRow the row where the piece starts
     * @param startCol the column where the piece starts
     * @param endRow the row where the piece ends
     * @param endCol the column where the piece ends
     * @param piece the piece that moves
     * @return true
     */
    public boolean normalMove(int startRow, int startCol, int endRow, int endCol, int piece) {
        checkerboard[endRow][endCol] = piece;
        checkerboard[startRow][startCol] = EMPTY;
        // Checking possible promotions
        return makeKing(endRow, endCol, piece);
    }

    /**
     * Applies a capture move to a piece.
     *
     * @param startRow the row where the piece starts
     * @param startCol the column where the piece starts
     * @param endRow the row where the piece ends
     * @param endCol the column where the piece ends
     * @param piece the piece that moves
     * @return true
     */
    public boolean captureMove(int startRow, int startCol, int endRow, int endCol, int piece) {
        int capturedRow = (startRow + endRow) / 2;
        int capturedCol = (startCol + endCol) / 2;
        int capturedPiece = checkerboard[capturedRow][capturedCol];

        // If captured move is valid, remove the captured pieces
        if ((isBlack(piece) && isRed(capturedPiece)) ||
                (isRed(piece) && isBlack(capturedPiece))){
            capturePiece(startRow, startCol, endRow, endCol, piece, capturedRow, capturedCol);
            // Checking possible promotions
            return makeKing(endRow, endCol, piece);
        }
        return false;
    }

    public boolean canJumpAgain(int endRow, int endCol) {
        int piece = checkerboard[endRow][endCol];
        int newEndRow;
        int newEndCol;
        int capturedPiece;

        if (isKing(piece) || isRed(piece)) {
            // Jump up and left
            newEndRow = endRow - 2;
            newEndCol = endCol - 2;
            capturedPiece = checkerboard[endRow + newEndRow / 2][endCol + newEndCol / 2];
            if (!outOfBounds(endRow, endCol, newEndRow, newEndCol) && capturedPiece != EMPTY) {
                return true;
            }

            // Jump up and right
            newEndRow = endRow - 2;
            newEndCol = endCol + 2;
            capturedPiece = checkerboard[endRow + newEndRow / 2][endCol + newEndCol / 2];
            return !outOfBounds(endRow, endCol, newEndRow, newEndCol)
                    && capturedPiece != EMPTY;
        }
        else if (isKing(piece) || isBlack(piece)) {
            // Jump down and left
            newEndRow = endRow + 2;
            newEndCol = endCol - 2;
            capturedPiece = checkerboard[endRow + newEndRow / 2][endCol + newEndCol / 2];
            if (!outOfBounds(endRow, endCol, newEndRow, newEndCol) && capturedPiece != EMPTY) {
                return true;
            }

            // Jump down and right
            newEndRow = endRow + 2;
            newEndCol = endCol + 2;
            capturedPiece = checkerboard[endRow + newEndRow / 2][endCol + newEndCol / 2];
            return !outOfBounds(endRow, endCol, newEndRow, newEndCol) && capturedPiece != EMPTY;
        }
        return false;
    }

    /**
     * Checks if the requested move is valid
     * Used in the Checkers file to connect with the IGame interface
     * Also connects to the move piece function
     * @param startRow is the starting Row of the pieces
     * @param startCol is the starting Column of the pieces
     * @param endRow is the ending row of the pieces
     * @param endCol is the ending column of the pieces
     * @param currentPlayer is the current piece colour
     * @return whether a move is valid or not
     */
    public MoveResult validateMove(int startRow, int startCol, int endRow, int endCol, int currentPlayer) {
        if (outOfBounds(startRow, startCol, endRow, endCol)) {
            return MoveResult.OUT_OF_BOUNDS;
        }
        int piece = checkerboard[startRow][startCol];
        if (usingInvalidPiece(piece, currentPlayer)) {
            return MoveResult.INVALID_PIECE;
        }
        if (checkerboard[endRow][endCol] != EMPTY) {
            return MoveResult.DESTINATION_OCCUPIED;
        }

        int rowDiff = endRow - startRow;
        int colDiff = endCol - startCol;

        if (isKing(piece)) {
            if (Math.abs(rowDiff) == 1 && Math.abs(colDiff) == 1) {
                return MoveResult.SUCCESS;
            }
            if (Math.abs(rowDiff) == 2 && Math.abs(colDiff) == 2) {
                return MoveResult.SUCCESS;
            }
            return MoveResult.ILLEGAL_DIRECTION;
        }
        int direction;
        if (isBlack(piece)) {
            direction = 1;
        }
        else {
            direction = -1;
        }

        if (rowDiff == direction && Math.abs(colDiff) == 1){
            return MoveResult.SUCCESS;
        }
        if (rowDiff == 2 * direction && Math.abs(colDiff) == 2){
            return MoveResult.SUCCESS;
        }
        return MoveResult.ILLEGAL_DIRECTION;
    }


    /**
     *
     * @param startRow is the starting Row of the pieces
     * @param startCol is the starting Column of the pieces
     * @param endRow is the ending row of the pieces
     * @param endCol is the ending column of the pieces
     * @param currentPlayer is the current piece colour
     * @return whether a move is valid or not
     */
    public boolean movePiece(int startRow, int startCol, int endRow, int endCol, int currentPlayer) {
        MoveResult result = validateMove(startRow, startCol, endRow, endCol, currentPlayer);

        if (result != MoveResult.SUCCESS){
            return false;
        }

        int piece = checkerboard[startRow][startCol];
        int rowDiff = endRow - startRow;
        int colDiff = endCol - startCol;

        // Check normal move and capture move for kings
        if (isKing(piece)) {
            // Normal move
            if ((Math.abs(rowDiff) == 1) && Math.abs(colDiff) == 1) {
                return kingNormalMove(startRow, startCol, endRow, endCol, piece);
            }
            // Capture move
            if ((Math.abs(rowDiff) == 2) && Math.abs(colDiff) == 2) {
                return kingCaptureMove(startRow, startCol, endRow, endCol, piece);
            }
            return false;
        }
        int direction;
        if (isBlack(piece)) {
            direction = 1;
        }
        else {
            direction = -1;
        }
        // Check normal move and Captured move for normal pieces
        // Normal move
        if (rowDiff == direction && Math.abs(colDiff) == 1){
            return normalMove(startRow, startCol, endRow, endCol, currentPlayer);
        }
        // Capture move
        if ((rowDiff == 2 * direction) && (Math.abs(colDiff) == 2)){
            return captureMove(startRow, startCol, endRow, endCol, currentPlayer);
        }
        return false;
    }

    /**
     * This checks win by checking the number of red pieces and black pieces
     * @return the winner
     */
    public int checkWin() {
        int blackCount = 0;
        int redCount = 0;

        for (int row = 0; row < SIZE; row++){
            for (int col = 0; col < SIZE; col++){
                if (isBlack(checkerboard[row][col])) blackCount++;
                else if (isRed(checkerboard[row][col])) redCount++;
            }
        }
        if ((blackCount == 0) || !hasValidMove(BLACK)) return RED;
        else if ((redCount == 0) || !hasValidMove(RED)) return BLACK;
        else return EMPTY;
    }

    /**
     *
     * @param player is the player whom you're checking has valid moves
     * @return whether the player has any valid moves left or not
     */
    public boolean hasValidMove(int player) {
        for (int row = 0; row < SIZE; row++){
            for (int col = 0; col < SIZE; col++){
                int piece = checkerboard[row][col];
                if ((player == BLACK && isBlack(piece)) ||
                        (player == RED && isRed(piece))){
                    int[] directions = new int[0];
                    // Store all possible directions for every pieces
                    if ((piece == BLACK_KING) || (piece == RED_KING))
                        directions = new int[]{1, -1};
                    else if (piece == BLACK)
                        directions = new int[]{1};
                    else if (piece == RED)
                        directions = new int[]{-1};

                    for (int direction : directions){
                        int[] colSteps = {1,-1}; // These are the possible column steps
                        for (int colStep : colSteps){
                            int newRow = row + direction;
                            int newCol = col + colStep;
                            // Check if the normal pieces have any moves left
                            if ((newRow >= 0 && newRow < SIZE) &&
                                    (newCol >= 0 && newCol < SIZE)){
                                if (checkerboard[newRow][newCol] == EMPTY)
                                    return true;
                            }

                            int jumpRow = row + (2 * direction);
                            int jumpCol = col + (2 * colStep);
                            int middleRow = row + direction;
                            int middleCol = col + colStep;
                            // Check if when you are in a captured situations, you have moves left
                            if ((jumpRow >= 0 && jumpRow < SIZE) &&
                                    (jumpCol >= 0 && jumpCol < SIZE)) {
                                if (checkerboard[jumpRow][jumpCol] == EMPTY) {
                                    int middlePiece = checkerboard[middleRow][middleCol];

                                    if (checkerboard[jumpRow][jumpCol] == EMPTY &&
                                            ((isBlack(piece) && isRed(middlePiece)) ||
                                                    (isRed(piece) && isBlack(middlePiece)))) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
