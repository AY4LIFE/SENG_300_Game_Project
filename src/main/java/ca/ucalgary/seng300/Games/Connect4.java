package ca.ucalgary.seng300.Games;

import java.util.Scanner;

// Isolated game engine
public class Connect4 implements IGame {
    // Fields
    static String[][] Connect_Four_Board = new String[6][7]; // [Row][Col]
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

    // Methods
    public void startGame() {
        // Take The_Board and fill it with Empty_Space, represents a fresh game of Connect 4
        for (int i = 0; i < Connect_Four_Board.length; i++) {
            for (int j = 0; j < Connect_Four_Board[i].length; j++) {
                Connect_Four_Board[i][j] = Empty_Space;
            }
        }
    }
    public Boolean applyMove() {
        return true;
    }

    public Boolean isGameOver() {
        return Game_Over_Status;
    }
    public String getWinner() {
        return "";
    }


}