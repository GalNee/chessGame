package Pieces;

public class Queen extends Piece{
    PieceShape shape = PieceShape.QUEEN;
    public Queen(PieceColor color) {
        super(color);
    }

    @Override
    public String toString() {
        return (color.toString() + shape.toString());
    }
}
