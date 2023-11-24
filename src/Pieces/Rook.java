package Pieces;

public class Rook extends Piece {
    PieceShape shape = PieceShape.ROOK;
    public Rook(PieceColor color) {
        super(color);
    }

    @Override
    public String toString() {
        return (color.toString() + shape.toString());
    }
}
