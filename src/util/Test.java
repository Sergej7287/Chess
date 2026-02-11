package util;

import model.Board;
import view.Printer;

public class Test {
    public Test() {

    }

    public void test() {
        int[][] board = {{1,1,1,1,1,1,1,1},
                         {2,1,2,1,2,1,2,1},
                         {3,3,3,3,3,3,3,3},
                         {1,2,3,4,5,6,7,8},
                         {0,0,9,8,7,6,5,4},
                         {0,0,0,0,0,0,0,0},
                         {0,0,0,0,0,0,0,0},
                         {0,0,0,0,0,0,0,0}};
        new Printer().printBoard(new Board(board));
    }

    public void testBoard() {
        int row = 0;
        for(int i = 8; i > 0; i--) {
            System.out.println("coordrow: " + i);
            for(int col = 0; col < 8; col++) {
                System.out.print("row: " + row + " | col: " + col + "\t" );
            }
            System.out.println("| " + i);
            row++;
        }
    }
    public void testBoardReader() {
        new Printer().printBoard(new Board(BoardReader.readBoard()));
    }
}
