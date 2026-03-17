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

    // Init the board so it's ready to play
    public void startGame() {
        for (int i = 0; i < Connect_Four_Board.length; i++) {
            for (int j = 0; j < Connect_Four_Board[i].length; j++) {
                Connect_Four_Board[i][j] = "⚫";
            }
        }
        System.out.println("The current player is: " + Current_Player);
    }
    public Boolean applyMove() {
        return true;
    }
    public Boolean isGameOver() {
        return true;
    }
    public String getWinner() {
        return null;
    }

    // Methods that aren't declared in the IGame interface
    public static void Change_Player() {
        if (Current_Player.equals(Player_1_token)) {
            Current_Player = Player_2_token;
        } else {
            Current_Player = Player_1_token;
        }
        System.out.println("The Current Player is: " + Current_Player);
    }
    public static void Print_Board() {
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

    public void main(String[] Args) {
        startGame();
        Print_Board();
    }
}