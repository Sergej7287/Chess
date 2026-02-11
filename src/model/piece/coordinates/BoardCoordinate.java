package model.piece.coordinates;

public class BoardCoordinate {
    private int[] boardCoordinate;

    public BoardCoordinate(int[] boardCoordinate) {
        this.boardCoordinate = boardCoordinate;
    }

    public int[] getBoardCoordinate() {
        return this.boardCoordinate;
    }

    public void setBoardCoordinate(int[] boardCoordinate) {
        this.boardCoordinate = boardCoordinate;
    }

    public int getRow() {
        return this.boardCoordinate[0];
    }

    public int getCol() {
        return this.boardCoordinate[1];
    }
}
