package model.piece.coordinates;

public class Coordinate {
    private String[] chessCoordinate;
    private int[] boardIndex;

    public Coordinate(String[] chessCoordinate) {
        this.chessCoordinate = chessCoordinate;
    }

    public Coordinate(int[] boardIndex) {
        this.boardIndex = boardIndex;
    }
}
