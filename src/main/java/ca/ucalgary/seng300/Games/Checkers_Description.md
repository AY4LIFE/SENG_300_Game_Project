🕹️The Checkers Game
A fully functional console-based Checkers game built in Java,featuring core 
gameplay mechanics, rule enforcement, and a clean object-oriented design

🚀Features

🎯 Core Gameplay
8x8 checkers board
Two-player gameplay (Black vs Red)
Turn-based system
Console input for moves (row/column format)

♟️ Piece Movement
Diagonal movement only
Black pieces move downward
Red pieces move upward
Move validation prevents:
1) Moving out of bounds
2) Moving opponent's pieces
3) Moving into occupied spaces

⚔️ Capturing System
Diagonal capture (jump over opponent piece)
Captured pieces are removed from the board
Supports both:
1) Forward capture (normal pieces)
2) Backward Capture

👑 King System
Pieces are promoted to King when they reach the last row
Kings can:
1) Move diagonally forward and backward
2) Capture in all diagonal directions

Separate representation for:
1) Black King
2) Red King

🧠 Game Logic & Validation
Centralized move validation system (movePiece)
Clean separation of:
1) Game control logic (Checkers class)
2) Board state and rules (Checkerboard class)
Helper methods for clarity:
1) isBlack()
2) isRed()
3) isKing()

🏁 Win Detection
A player wins if:
1) The opponent has no pieces left,OR
2) The opponent has no valid moves available
Implemented using:
1) checkWin()
2) hasValidMove()

