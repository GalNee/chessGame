package Pieces;

public abstract class Piece {
    PieceColor color;
    boolean passantable;

    public PieceShape getShape() {
        return shape;
    }

    PieceShape shape;

    public boolean isPassantable() {
        return passantable;
    }

    public void setPassantable(boolean passantable) {
        this.passantable = passantable;
    }

    public PieceColor getColor() {
        return color;
    }


    public Piece(PieceColor color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return color.toString() + " " + shape.toString() + " \u001b[0m";
    }
}
