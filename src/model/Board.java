package model;

public class Board {
    private int[][] board;

    public Board(int[][] board) {
        this.board = board;
    }

    public int[][] getBoard() {
        return this.board;
    }

    @Override
    public String toString() {
        return null;
    }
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