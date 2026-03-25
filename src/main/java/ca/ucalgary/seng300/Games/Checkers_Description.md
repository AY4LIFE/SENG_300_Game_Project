# **🕹️The Checkers Game**

A fully functional console-based Checkers game built in Java,featuring core 
gameplay mechanics, rule enforcement, and a clean object-oriented design

## **🚀Features**

### **🎯 Core Gameplay**

- 8x8 checkers board initialization
- Two-player gameplay (Black vs Red)
- Turn-based system
- Console input for moves (row/column format)
- Console-based board validation


### **♟️ Piece Movement**
- Diagonal movement only
- Black pieces move downward
- Red pieces move upward
- Move validation prevents:
    1) Moving out of bounds
    2) Moving opponent's pieces
    3) Moving into occupied spaces

### **⚔️ Capturing System**
- Diagonal capture (jump over opponent piece)
- Captured pieces are removed from the board
- Supports both:
    1) Forward capture (normal pieces)
    2) Backward Capture




### **👑 King System**
- Pieces are promoted to King when they reach the last row
- Kings can:

    1) Move diagonally forward and backward
    2) Capture in all diagonal directions


- Separate representation for:
    1) Black King
    2) Red King

## **🧠 Game Logic & Validation**
- Centralized move validation system (movePiece)
- Clean separation of:

    1) Game control logic (Checkers class)
    2) Board state and rules (Checkerboard class)

- Helper methods for clarity:
    1) isBlack()
    2) isRed()
    3) isKing()

### **🏁 Win Detection**

- A player wins if:
    1) The opponent has no pieces left,OR
    2) The opponent has no valid moves available

- Implemented using:
    1) checkWin()
    2) hasValidMove()

### **🔍 Move Availability Detection**

- Scans entire board to determine if a player can move
- Supports:
    1) Normal moves
    2) capture moves
    3) King movement logic
- Prevents illegal capture (eg jumping over own piece)

## **🖥️ Console Interface**
- Board is displayed with coordinates
- Pieces represented as:

    1. b -> black
    1. r -> red
    1. . -> empty



- Prompts user for:
    1) Start row/column
    2) End row/column


- Displays:
    1) Invalid move messages
    2) Turn indicator
    3) Winner announcement

## **🏗️ Project Structure**
- Checkers.java -> Game loop, input handling, turn switching
- Checkerboard.java -> Board state, movement logic, win detection


## **Key Methods Overview**

#### Checkerboard.java

- The key methods in Checkerboard.java include:    
    - `initializeBoard()`: Set up initial position
    - `printBoard()`: Display the boards
    - `movePiece(...)`: Validates and applies move
    - `captureMove()`: Handles captures 
    - `makeKing()`: Promotes pieces to kings
    - `checkWin()`: Determines winners
    - `hasValidMoves(int player)`: Checks if moves are available
    - `canJumpAgain()`: Determines whether a multi-jump is available for a player

#### Checkers.java

- The key methods in Checkers.java include:
    - `startGame()`: Main game loop
    - `applyMove()`: Returns if last move was valid
    - `isGameOver()`: Checks game state
    - `getWinner()`: Returns the winner (planned for future use)


### **🧠 Design Highlights**
- Uses 2D array (int[][]) to represent the board
- Encodes piece types using constraints

_EMPTY = 0_

_BLACK = 1_

_RED = 2_

_BLACK_KING = 3_

_RED_KING = 4_

- Uses direction abstraction to reduce duplicated logic
- Separates game logic from presentation



## **📌 Future Improvements**
1. [ ] GUI Version (JavaFX)
2. [ ] Multiplayer support
3. [ ] Enforce advanced Checkers rules (forced captures, multi-jumps)


