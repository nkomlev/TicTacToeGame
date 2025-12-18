public class TicTacToeGame {
    // поля
    private char[][] board;
    private char currentPlayer;
    private boolean gameFinished;
    private int movesMaked;

    // константы
    private static final int SIZE = 3;
    private static final char EMPTY = ' ';
    private static final char PLAYER_X = 'X';
    private static final char PLAYER_O = 'O';

    public TicTacToeGame() {
        board = new char[SIZE][SIZE];
        currentPlayer = PLAYER_X;
        gameFinished = false;
        movesMaked = 0;
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    // ход успешен - true
    // ход нельзя сделать - false
    public boolean makeMove(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            return false;
        }

        if (board[row][col] != EMPTY) {
            return false;
        }

        board[row][col] = currentPlayer;
        movesMaked++;

        if (checkWin()) {
            System.out.println("Игра завершена! Выиграл " + currentPlayer);
            gameFinished = true;
            return true;
        }

        if (movesMaked == SIZE*SIZE) {
            System.out.println("Игра завершена! Ничья");
            gameFinished = true;
            return true;
        }

        changeCurrentPlayer();
        return true;
    }

    public boolean checkWin() {
        for (int row = 0; row < SIZE; row++) {
            boolean isRowWinning = true;
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] != currentPlayer) {
                    isRowWinning = false;
                    break;
                }
            }

            if (isRowWinning) {
                return true;
            }
        }

        for (int col = 0; col < SIZE; col++) {
            boolean isColWinning = true;
            for (int row = 0; row < SIZE; row++) {
                if (board[row][col] != currentPlayer) {
                    isColWinning = false;
                    break;
                }
            }

            if (isColWinning) {
                return true;
            }
        }

        boolean isMainDiagonalWin = true;
        for (int i = 0; i < SIZE; i++) {
            if (board[i][i] != currentPlayer) {
                isMainDiagonalWin = false;
                break;
            }
        }

        if (isMainDiagonalWin) {
            return true;
        }

        boolean isSubDiagonalWin = true;
        for (int i = 0; i < SIZE; i++) {
            if (board[SIZE-i-1][i] != currentPlayer) {
                isSubDiagonalWin = false;
                break;
            }
        }
        if (isSubDiagonalWin) {
            return true;
        }


        return false;
    }

    public void printBoard() {
        System.out.print("    ");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + " ".repeat(3));
        }
        System.out.println();

        System.out.print("  ┌" + "───┬".repeat(SIZE-1) + "───┐");

        System.out.println();

        for (int row = 0; row < SIZE; row++) {
            System.out.print(row + " │ ");
            for (int col = 0; col < SIZE; col++) {
                System.out.print(board[row][col] + " │ ");
            }
            System.out.println();
            if (row < SIZE - 1) {
                System.out.print("  ├" + "───┼".repeat(SIZE-1) + "───┤");
                System.out.println();
            }
        }

        System.out.print("  └" + "───┴".repeat(SIZE-1) + "───┘");
        System.out.println();
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean isGameFinished() {
        return gameFinished;
    }

    private void changeCurrentPlayer() {
        currentPlayer = currentPlayer == PLAYER_X ? PLAYER_O : PLAYER_X;
    }
}
