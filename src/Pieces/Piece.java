package Pieces;

import java.util.ArrayList;

public abstract class Piece {
    PieceColor color;
    boolean passantable;

    PieceShape shape;

    public PieceShape getShape() {
        return shape;
    }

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

    public abstract ArrayList<int[]> allowedTargets(int originRow, int originColumn, boolean CheckForKingSafety);

    @Override
    public String toString() {
        return color.toString() + " " + shape.toString() + " \u001b[0m";
    }
}
