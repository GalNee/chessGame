package Pieces;

public class Pawn extends Piece {
    PieceShape shape = PieceShape.PAWN;
    public Pawn(PieceColor color) {
        super(color);

    }

    @Override
    public String toString() {
        return (color.toString() + shape.toString());
    }
}

