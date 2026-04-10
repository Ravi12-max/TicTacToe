package Projects;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToeGui extends JFrame {

        private char[] board = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
        private char currentPlayer = 'X';
        private int moves = 0;
        private JButton[] buttons = new JButton[9];
        private JLabel statusLabel;

        public TicTacToeGui() {
            initializeUI();
            resetGame();
        }

        private void initializeUI() {
            setTitle("Tic Tac Toe");
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLayout(new BorderLayout());

            // Game board panel with 3x3 grid
            JPanel boardPanel = new JPanel(new GridLayout(3, 3, 10, 10));
            boardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // Create 9 buttons mapped to board positions 0-8
            for (int i = 0; i < 9; i++) {
                buttons[i] = new JButton(" ");
                buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
                buttons[i].setFocusPainted(false);
                buttons[i].addActionListener(new MoveListener(i));
                boardPanel.add(buttons[i]);
            }

            // Status label
            statusLabel = new JLabel("Player X's turn", JLabel.CENTER);
            statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
            statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // Reset button
            JButton resetButton = new JButton("New Game");
            resetButton.setFont(new Font("Arial", Font.BOLD, 16));
            resetButton.addActionListener(e -> resetGame());

            JPanel southPanel = new JPanel(new BorderLayout());
            southPanel.add(statusLabel, BorderLayout.CENTER);
            southPanel.add(resetButton, BorderLayout.SOUTH);

            add(boardPanel, BorderLayout.CENTER);
            add(southPanel, BorderLayout.SOUTH);

            pack();
            setLocationRelativeTo(null); // Center on screen
            setVisible(true);
        }

        private class MoveListener implements ActionListener {
            private int position;

            public MoveListener(int pos) {
                position = pos;
            }

            public void actionPerformed(ActionEvent e) {
                if (board[position] != ' ') return; // Already taken

                // Make move
                board[position] = currentPlayer;
                buttons[position].setText(String.valueOf(currentPlayer));
                moves++;

                // Check winner
                if (checkWinner(currentPlayer)) {
                    statusLabel.setText("Player " + currentPlayer + " WINS!");
                    disableButtons();
                } else if (moves == 9) {
                    statusLabel.setText("It's a DRAW!");
                    disableButtons();
                } else {
                    // Switch player
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                    statusLabel.setText("Player " + currentPlayer + "'s turn");
                }
            }
        }

        // Your exact win checking logic
        private boolean checkWinner(char player) {
            int[][] winCombos = {
                    {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
                    {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // cols
                    {0, 4, 8}, {2, 4, 6}             // diagonals
            };

            for (int[] combo : winCombos) {
                if (board[combo[0]] == player &&
                        board[combo[1]] == player &&
                        board[combo[2]] == player) {
                    return true;
                }
            }
            return false;
        }

        private void disableButtons() {
            for (JButton btn : buttons) {
                btn.setEnabled(false);
            }
        }

        private void resetGame() {
            for (int i = 0; i < 9; i++) {
                board[i] = ' ';
                buttons[i].setText(" ");
                buttons[i].setEnabled(true);
            }
            currentPlayer = 'X';
            moves = 0;
            statusLabel.setText("Player X's turn");
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> new TicTacToeGui());
        }
    }

