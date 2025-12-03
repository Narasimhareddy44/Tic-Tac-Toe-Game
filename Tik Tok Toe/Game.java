import java.util.Random;
import java.util.Scanner;

class TicTacToe {
    private char[][] board;

    public TicTacToe() {
        board = new char[3][3];
        initBoard();
    }

    void initBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }
        }
    }

    void displayBoard() {
        System.out.println("-------------");
        for (int i = 0; i < board.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // Getter for the board to allow players to check valid moves
    public char[][] getBoard() {
        return board;
    }

    boolean isValidMove(int row, int col) {
        return row >= 0 && row <= 2 && col >= 0 && col <= 2 && board[row][col] == ' ';
    }

    void placeMark(int row, int col, char mark) {
        if (isValidMove(row, col)) {
            board[row][col] = mark;
        }
    }

    boolean checkWin(char mark) {
        // Check Rows and Columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == mark && board[i][1] == mark && board[i][2] == mark) || // Row
                (board[0][i] == mark && board[1][i] == mark && board[2][i] == mark)) { // Col
                return true;
            }
        }
        // Check Diagonals
        return (board[0][0] == mark && board[1][1] == mark && board[2][2] == mark) ||
               (board[0][2] == mark && board[1][1] == mark && board[2][0] == mark);
    }

    boolean checkDraw() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}

abstract class Player {
    String name;
    char mark;

    Player(String name, char mark) {
        this.name = name;
        this.mark = mark;
    }

    abstract void makeMove(TicTacToe game);
}

class HumanPlayer extends Player {
    Scanner scan;

    HumanPlayer(String name, char mark, Scanner scan) {
        super(name, mark);
        this.scan = scan;
    }

    @Override
    void makeMove(TicTacToe game) {
        int row, col;
        while (true) {
            System.out.println(name + ", enter row and column (0-2):");
            // Basic input validation could be added here to catch non-integers
            if (scan.hasNextInt()) {
                row = scan.nextInt();
                col = scan.nextInt();
                if (game.isValidMove(row, col)) {
                    game.placeMark(row, col, mark);
                    break;
                } else {
                    System.out.println("Invalid move. Cell occupied or out of bounds.");
                }
            } else {
                System.out.println("Please enter numbers only.");
                scan.next(); // Clear invalid input
            }
        }
    }
}

class AIPlayer extends Player {
    AIPlayer(String name, char mark) {
        super(name, mark);
    }

    @Override
    void makeMove(TicTacToe game) {
        Random r = new Random();
        int row, col;
        do {
            row = r.nextInt(3);
            col = r.nextInt(3);
        } while (!game.isValidMove(row, col));
        
        System.out.println(name + " placed mark at: " + row + ", " + col);
        game.placeMark(row, col, mark);
    }
}

public class Game {
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        Scanner scan = new Scanner(System.in); // Create Scanner once

        HumanPlayer p1 = new HumanPlayer("Narasimha", 'X', scan);
        AIPlayer p2 = new AIPlayer("PC", 'O');
        
        Player currentPlayer = p1;

        while (true) {
            System.out.println(currentPlayer.name + "'s turn");
            currentPlayer.makeMove(game);
            game.displayBoard();

            if (game.checkWin(currentPlayer.mark)) {
                System.out.println(currentPlayer.name + " won!");
                break;
            } else if (game.checkDraw()) {
                System.out.println("Game is a draw!");
                break;
            } else {
                // Switch player
                currentPlayer = (currentPlayer == p1) ? p2 : p1;
            }
        }
        scan.close(); // Close scanner at the very end
    }
}