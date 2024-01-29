package Pieces;

import java.util.ArrayList;

public class Rook extends Piece {


    public Rook(PieceColor color) {
        super(color);
        shape = PieceShape.ROOK;

    }

    public ArrayList<int[]> allowedTargets(int originRow, int originColumn, boolean checkForKingSafety) {
        ArrayList<int[]> allowedTargets = new ArrayList<>();
        MoveDirection direction = new MoveDirection();
        allowedTargets.addAll(direction.rowMove(originRow, originColumn, checkForKingSafety));
        allowedTargets.addAll(direction.columnMove(originRow, originColumn, checkForKingSafety));
        return allowedTargets;
    }
}
