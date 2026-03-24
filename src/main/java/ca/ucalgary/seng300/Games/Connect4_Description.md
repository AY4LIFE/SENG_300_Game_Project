# **🕹️The Connect4 Game**

## **Overview**


This project is a console-based implementation of the classic Connect 4 game written in Java. Two players take turns dropping tokens
 into a 6X7 grid, aiming to connect four of their tokens in a row - horizontally, vertically, or diagonally.


 ### **Features**

- 🎮 Two-player gameplay (Red 🔴 vs Yellow 🟡)
- 📊 Score Tracking:
    - Wins
    - Losses
    - Ties
- 🧠 Win detection:
    - Horizontal
    - Vertical
    - Diagonal (all directions)
- 🚫 Input validation (only columns 1-7 allowed)
- ⬇️ Gravity-based token placement (tokens fall to the lowest available space)
- 🔁 Turn-based system with automatic player switching
- 🟰 Tie detection when board is full


### **Game Board**
- The board is a 6-row by 7-column grid
- Empty spaces are represented by ⚫
- Player tokens:
    - Player 1: 🔴
    - Player 2: 🟡


### ***How To Play***
1) Run the program
2) The game starts with Player 1 (🔴)
3) Players take turns entering a column number (1-7)
4) The token is dropped into the lowest available position in that column
5) The game continues until:
    - A player connects 4 tokens - **Win**
    - The board is full -> **Tie**


### **Project Structure**

#### *Core Class*
- `Connect4`
    Implements the game logic and the I-game interface


### **Key Methods**
- `startGame()`: Initializes the board and set the starting player 
- `main(String[] args)`: Runs the main game loop
- `isGameOver()`: Checks if the game has ended
- `getWinner()`(*Currently not implemented*): Returns the winner


### **GamePlay Mechanics**
- `dropToken()`: Handles player inputs and places tokens on the board
- `changePlayer()`: Switches between players after each turn
- `printBoard()`: Displays the current state of the board


### **Validation & Checks**
- `columnAvailableSpace(int col)`: Check if a column has space for a move
- `checkforTies()`: Determines if the board is full
- `checkWinner(int row, int col)`: Check if the last move resulted in a win
- `countMatchingTokens()`:  Helper method to count consecutive matching tokens in a direction

### Future Improvements
- Add a Graphical User Interface (GUI)
- Implement `getWinner()` properly
- Refactor `applyMove()` for better modularity
