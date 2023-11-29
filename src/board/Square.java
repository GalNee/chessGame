package board;


import Pieces.*;

public class Square {
    SquareColor color;
    Piece piece;

    public Square(SquareColor color, Piece piece) {
        this.color = color;
        this.piece = piece;
    }


    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    @Override
    public String toString() {
        PieceColor invisible;
        if (piece == null) {
            if (color == SquareColor.BLACK)
                invisible = PieceColor.BLACKSQUARE;
            else
                invisible = PieceColor.WHITESQUARE;
            return color.value + " " + invisible + "♟" + " \u001B[0m";
        }
        return color.value + " " + piece + " \u001B[0m";
    }
}
