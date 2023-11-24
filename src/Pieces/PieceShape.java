package Pieces;

public enum PieceShape {
    PAWN("♟"),
    KNIGHT("♞"),
    BISHOP("♝"),
    ROOK("♜"),
    QUEEN("♛"),
    KING("♚");


    private String value;


    PieceShape(String value) {
        this.value = value;
    }
    @Override
    public String toString() {
        return this.value;
    }
}
