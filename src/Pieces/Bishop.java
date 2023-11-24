package Pieces;

public class Bishop extends Piece {
    PieceShape shape = PieceShape.BISHOP;
    public Bishop(PieceColor color) {
        super(color);

    }

    @Override
    public String toString() {
        return (color.toString() + shape.toString());

    }
}
