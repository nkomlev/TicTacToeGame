import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TicTacToeGame game = new TicTacToeGame();
        Scanner in = new Scanner(System.in);

        while (!game.isGameFinished()) {
            game.printBoard();
            getMove(game, in);
        }

        game.printBoard();
    }

    public static void getMove(TicTacToeGame game, Scanner in) {
        System.out.println("Ход " + game.getCurrentPlayer());
        boolean isValid = false;
        while (!isValid) {
            System.out.println("Введите строчку и стобец через пробел для вашего хода");
            if (in.hasNextLine()) {
               try {
                   String cellStr = in.nextLine(); // "12dsada 0";
                   String[] cellArr = cellStr.split(" ");
                   int row = Integer.parseInt(cellArr[0]);
                   int col = Integer.parseInt(cellArr[1]);
                   isValid = game.makeMove(row, col);
                   if (!isValid) {
                       System.out.println("Некорректное значение!");
                   }
               } catch (Exception e) {
                   System.out.println("Некорректное значение!");
                   isValid = false; // Продолжаем работу while
               }
            }
        }
    }
}