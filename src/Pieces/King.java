package Pieces;

public class King extends Piece {
    PieceShape shape = PieceShape.KING;
    public King(PieceColor color) {
        super(color);
    }

    @Override
    public String toString() {
        return (color.toString() + shape.toString());

    }
}
