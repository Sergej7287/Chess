package model.piece;

import model.Moves;

public class Pawn extends Piece{
    public Pawn(Colour colour, Coordinate coordinate) {
        super(Pieces.PAWN, colour, coordinate);
    }

    @Override
    public Moves getPossibleMoves() {
        return null;
    }
}
