import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;

public class ticTac {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}};
        char symbol;
        System.out.println("Chao mung den voi tro choi XO: ");
        printBoard(board);
        while (true) {
            playerTurn(board, sc,'X');
            if (isGameFinished(board)) {
                break;
            }
            printBoard(board);

            computerTurn(board,'O');
            if (isGameFinished(board)) {
                break;
            }
            printBoard(board);
        }
        sc.close();
    }

    private static void playerTurn(char[][] board, Scanner sc, char symbol) {
        String play;
        while (true) {
            System.out.print("Vi tri ban muon chon (1-9): ");
            play = sc.nextLine();
            if (isValidMove(board, play)) break;
            else System.out.println("Vi tri nay da co duoc chon!");
        }
        placeMove(board, play, symbol);
    }

    private static void computerTurn(char[][] board, char symbol) {
        Random rand = new Random();
        int computerMove;
        while (true) {
            computerMove = rand.nextInt(9) + 1;
            if (isValidMove(board, Integer.toString(computerMove))) break;
        }
        System.out.println("Computer chose " + computerMove);
        placeMove(board, Integer.toString(computerMove), symbol);
    }

    private static void placeMove(char[][] board, String position, char symbol) {
        switch (position) {
            case "1" -> board[0][0] = symbol;
            case "2" -> board[0][1] = symbol;
            case "3" -> board[0][2] = symbol;
            case "4" -> board[1][0] = symbol;
            case "5" -> board[1][1] = symbol;
            case "6" -> board[1][2] = symbol;
            case "7" -> board[2][0] = symbol;
            case "8" -> board[2][1] = symbol;
            case "9" -> board[2][2] = symbol;
            default -> System.out.println(":(");
        }
    }

    private static boolean isValidMove(char[][] board, String position) {
        switch (position) {
            case "1":
                return board[0][0] == ' ';
            case "2":
                return board[0][1] == ' ';
            case "3":
                return board[0][2] == ' ';
            case "4":
                return board[1][0] == ' ';
            case "5":
                return board[1][1] == ' ';
            case "6":
                return board[1][2] == ' ';
            case "7":
                return board[2][0] == ' ';
            case "8":
                return board[2][1] == ' ';
            case "9":
                return board[2][2] == ' ';
            default:
                return false;
        }
    }

    private static boolean isGameFinished(char[][] board) {
        if (hasContestantWon(board, 'X')) {
            printBoard(board);
            System.out.println("Player wins!");
            return true;
        }
        if (hasContestantWon(board, 'O')) {
            printBoard(board);
            System.out.println("Computer wins!");
            return true;
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        printBoard(board);
        System.out.println("The game ended in a tie!");
        return true;
    }

    private static boolean hasContestantWon(char[][] board, char symbol) {
        if (
                (
                        board[0][0] == symbol && board[0][1] == symbol && board[0][2] == symbol) ||
                        (board[1][0] == symbol && board[1][1] == symbol && board[1][2] == symbol) ||
                        (board[2][0] == symbol && board[2][1] == symbol && board[2][2] == symbol) ||

                        (board[0][0] == symbol && board[1][0] == symbol && board[2][0] == symbol) ||
                        (board[0][1] == symbol && board[1][1] == symbol && board[2][1] == symbol) ||
                        (board[0][2] == symbol && board[1][2] == symbol && board[2][2] == symbol) ||

                        (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
                        (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol))
            return true;
        return false;
    }


    public static void printBoard(char[][] board) {
        System.out.println("|" + board[0][0] + "\t|" + board[0][1] + "\t|" + board[0][2] + "\t|");
        System.out.println("-------------");
        System.out.println("|" + board[1][0] + "\t|" + board[1][1] + "\t|" + board[1][2] + "\t|");
        System.out.println("-------------");
        System.out.println("|" + board[2][0] + "\t|" + board[2][1] + "\t|" + board[2][2] + "\t|");
    }
}
