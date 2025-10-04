# Tic-Tac-Toe (Java Console Game)

This is a simple **Tic-Tac-Toe** game implemented in Java, playable via the console. Two players take turns to place their marks (`X` and `O`) on a 3x3 grid. The game continues until a player wins or the board is full (resulting in a draw).

---

## 🕹️ Features

- 2-player turn-based game
- Input validation for moves
- Win and draw detection
- Simple and clean console UI
- Easy to modify and extend

---

## 📁 Project Structure

```
TicTacToe.java
README.md
```

---

## 🚀 How to Run

1. **Ensure you have Java installed.**  
   You can check using:

   ```bash
   java -version
   ```

2. **Compile the program:**

   ```bash
   javac TicTacToe.java
   ```

3. **Run the game:**

   ```bash
   java TicTacToe
   ```

---

## 🎮 How to Play

- The game board is represented by numbers 1 through 9:
  ```
   1 | 2 | 3
  ---+---+---
   4 | 5 | 6
  ---+---+---
   7 | 8 | 9
  ```

- Player X always starts first.
- On your turn, enter a number corresponding to the board position where you want to place your mark.
- The game announces the winner or declares a draw when applicable.

---

## ✅ Sample Gameplay

```
Welcome to Tic-Tac-Toe!

 1 | 2 | 3
---+---+---
 4 | 5 | 6
---+---+---
 7 | 8 | 9

Player X, enter your move (1-9): 5
Game board updated.

 1 | 2 | 3
---+---+---
 4 | X | 6
---+---+---
 7 | 8 | 9
...
Player X wins!
```

---

## 🛠️ Possible Improvements

- Add AI for single-player mode
- GUI using JavaFX or Swing
- Score tracking
- Input timer for moves

---

## 📜 License

This project is open-source and available under the [MIT License](https://opensource.org/licenses/MIT).

---

## 🤝 Contributing

Feel free to fork the repository and submit pull requests if you'd like to improve or add new features!
