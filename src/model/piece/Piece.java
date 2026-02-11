package model.piece;

import model.Moves;
import model.piece.coordinates.Coordinate;

public abstract class Piece {
    private final Pieces piece;
    private final Colour colour;
    private boolean isCaptured;

    private Coordinate coordinate;

    public Piece(Pieces piece, Colour colour, Coordinate coordinate) {
        this.piece = piece;
        this.colour = colour;
        this.isCaptured = false;

        this.coordinate = coordinate;
    }

    public Pieces getPiece() {
        return this.piece;
    }

    public Colour getColour() {
        return this.colour;
    }

    public boolean isCaptured() {
        return isCaptured;
    }

    public void capture() {
        this.isCaptured = true;
    }

    public Coordinate getCoordinate() {
        return this.coordinate;
    }

    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    public abstract Moves getPossibleMoves();
}
