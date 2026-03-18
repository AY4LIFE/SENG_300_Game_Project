package ca.ucalgary.seng300.Games;

import java.util.Scanner;

public class Connect4 implements IGame {
    static String[][] Connect_Four_Board = new String[6][7]; // reminder it goes: [ROW][COL]
    static Boolean Game_Over_Status = false;
    static String Player_1_token = "🔴";
    static String Player_2_token = "🟡";
    static String Current_Player = "🔴"; // Red starts
    static String Empty_Space = "⚫";
    static int[] Most_Recent_Move = {0,0};
    static Scanner Player_Input = new Scanner(System.in);
    //  ⚫   🔴   🟡 for copy and pasting convenience
    // Scoreboard Fields
    static int Player_1_Wins = 0;
    static int Player_2_Wins = 0;
    static int Player_1_Losses = 0;
    static int Player_2_Losses = 0;
    static int Ties = 0;

    // IGame interface required methods
    // Fills the board with empty space emoji, outputs who the current player is,
    public void startGame() {
        for (int i = 0; i < Connect_Four_Board.length; i++) {
            for (int j = 0; j < Connect_Four_Board[i].length; j++) {
                Connect_Four_Board[i][j] = "⚫";
            }
        }
        printBoard();
        System.out.println("The current player is: " + Current_Player);
    }

    // Returns if the move was applied, i.e. wasn't illegal
    public Boolean applyMove() {
        return true;
    }

    // Checks Game_Over_Status
    public Boolean isGameOver() {
        if (Game_Over_Status == true) {
            return true;
        }
        return false;
    }

    // Return a String that has the winners name in it
    public String getWinner() {
        return null;
    }

    // Methods that aren't declared in the IGame interface
    public static void changePlayer() {
        if (Current_Player.equals(Player_1_token)) {
            Current_Player = Player_2_token;
        } else {
            Current_Player = Player_1_token;
        }
        System.out.println("The Current Player is: " + Current_Player);
    }

    public static void printBoard() {
        System.out.println("The Board currently looks like: ");
        System.out.println("_1____2____3____4_____5____6____7____");
        for (int i = 0; i < Connect_Four_Board.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < Connect_Four_Board[i].length; j++) {
                System.out.print(Connect_Four_Board[i][j]);
                System.out.print(" | ");
            }
            System.out.println();
        }
        System.out.println("=====================================");
    }

    public static boolean checkforTies() {
        for (int i = 0; i < Connect_Four_Board.length; i++) {
            for (int j = 0; j < Connect_Four_Board[i].length; j++) {
                if (Connect_Four_Board[i][j].equals(Empty_Space)) {
                    return false; // false, not a tie, there's empty spaces
                }
            }
        }
        return true; // If it makes if here it's gone through the entire array and found no empty spaces, it is a tie
    }

    public static boolean Column_Available_Space(int Col) {
        // Does this column have an available space?
        for (int i = 0; i < Connect_Four_Board.length; i++) {
            if (Connect_Four_Board[i][Col].equals(Empty_Space)) {
                return true; // True it does
            }
        }
        return false; // False it doesn't
    }

    public void main(String[] Args) {
        startGame();
        while (!isGameOver()) {
            // logic to play the game goes here
        }
    }
}