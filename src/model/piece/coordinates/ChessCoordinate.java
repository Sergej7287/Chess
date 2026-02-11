package model.piece.coordinates;

public class ChessCoordinate {
    private String[] chessCoordinate;

    public ChessCoordinate(String[] chessCoordinate) {
        this.chessCoordinate = chessCoordinate;
    }

    public String[] getChessCoordinate() {
        return this.chessCoordinate;
    }

    public void setChessCoordinate(String[] chessCoordinate) {
        this.chessCoordinate = chessCoordinate;
    }

    public String getRow() {
        return this.chessCoordinate[0];
    }

    public String getCol() {
        return this.chessCoordinate[1];
    }
}
