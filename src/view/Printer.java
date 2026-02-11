package view;

import model.Board;
import res.constants.Constants;
import res.constants.Strings;

public class Printer {

    public void printBoard(Board board) {
        int[][] chessboard = board.getBoard();

        int row = 0;
        for(int i = 8; i > 0; i--) {
            for(int col = 0; col < 8; col++) {
                printNoLinebreak( determineSpacing(chessboard, row, col) + chessboard[row][col]);
            }
            print(" | " + i);
            row++;
        }
        print("  -----------------------\n" +
                "  a  b  c  d  e  f  g  h");
    }

    private String determineSpacing(int[][] board, int row, int col) {
        if(board[row][col] < 0) {
            return " ";
        } else {
            return "  ";
        }
    }

    public void print(String stringToBePrinted) {
        System.out.println(stringToBePrinted);
    }

    public void printNoLinebreak(String stringToBePrinted) {
        System.out.print(stringToBePrinted);
    }

    public void printEmptyLine() {
        this.print(Constants.EMPTY_STRING);
    }

    public void printSeparation() {
        printEmptyLine();
        printEmptyLine();
        print(Strings.DASHES);
        printEmptyLine();
    }

    /*
X  X  X  X  X  X  X  X | 8
X  X  X  X  X  X  X  X | 7
X  X  X  X  X  X  X  X | 6
X  X  X  X  X  X  X  X | 5
X  X  X  X  X  X  X  X | 4
X  X  X  X  X  X  X  X | 3
X  X  X  X  X  X  X  X | 2
X  X  X  X  X  X  X  X | 1
-----------------------
a  b  c  d  e  f  g  h
 */
}
