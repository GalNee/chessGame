package Pieces;

public class Knight extends Piece {
    PieceShape shape = PieceShape.KNIGHT;
    public Knight(PieceColor color) {
        super(color);
    }

    @Override
    public String toString() {
        return (color.toString() + shape.toString() );
    }
}
