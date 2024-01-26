package Pieces;

public class Pawn extends Piece {


    public Pawn(PieceColor color) {
        super(color);
        shape = PieceShape.PAWN;
        passantable = false;
    }


}

