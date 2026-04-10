# Tic Tac Toe - Java GUI Application

A classic **Tic Tac Toe** game built in Java using **Swing (GUI)** — two players can play on the same computer!

---

## Screenshot

> Two-player Tic Tac Toe with a 3x3 interactive board, status display, and New Game button.

---

## Features

- 🎮 Two-player gameplay (Player X vs Player O)
- ✅ Automatic win detection (rows, columns, diagonals)
- 🤝 Draw detection
- 🔄 New Game / Reset button
- 🖥️ Clean GUI built with Java Swing

---

## How to Run

### Prerequisites
- Java JDK 8 or above installed
- Any IDE (IntelliJ IDEA, Eclipse, VS Code) or terminal

### Step 1 — Clone the Repository
```bash
git clone https://github.com/your-username/TicTacToe.git
cd TicTacToe
```

### Step 2 — Compile
```bash
javac Projects/TicTacToeGui.java
```

### Step 3 — Run
```bash
java Projects.TicTacToeGui
```

---

## How to Play

1. The game starts with **Player X**
2. Click any empty cell to make your move
3. Players alternate turns between **X** and **O**
4. First player to get **3 in a row** (horizontal, vertical, or diagonal) **wins!**
5. If all 9 cells are filled with no winner, it's a **Draw**
6. Click **New Game** to restart anytime

---

## Project Structure

```
TicTacToe/
└── Projects/
    └── TicTacToeGui.java    # Main game file (UI + Logic)
└── README.md
```

---

## Win Conditions

The game checks all 8 possible winning combinations:

| Type | Combinations |
|------|-------------|
| Rows | (0,1,2) (3,4,5) (6,7,8) |
| Columns | (0,3,6) (1,4,7) (2,5,8) |
| Diagonals | (0,4,8) (2,4,6) |

---

## Technologies Used

- **Java** — Core language
- **Java Swing** — GUI framework
- **AWT** — Event handling (ActionListener)
- **OOP** — Classes, inner classes, encapsulation

---

## Author

**Ravi Ranjan Kumar**
Parul University, Vadodara
LinkedIn: [linkedin.com/in/ravi-kumar-9643123b9](https://linkedin.com/in/ravi-kumar-9643123b9)

---

## License

This project is open source and free to use for learning purposes.
