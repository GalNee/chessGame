package Pieces;

public abstract class Piece {
    PieceColor color;

    public PieceColor getColor() {
        return color;
    }

    public PieceShape shape;

    public Piece(PieceColor color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return color.toString() + shape.toString();
    }
}
