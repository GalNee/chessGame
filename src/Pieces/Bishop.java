package Pieces;

import java.util.ArrayList;

public class Bishop extends Piece {

    public Bishop(PieceColor color) {
        super(color);
        shape = PieceShape.BISHOP;
    }

    public ArrayList<int[]> allowedTargets(int originRow, int originColumn, boolean checkForKingSafety) {
        ArrayList<int[]> allowedTargets = new ArrayList<>();
        MoveDirection direction = new MoveDirection();
        allowedTargets.addAll(direction.leftDiagonal(originRow, originColumn, checkForKingSafety));
        allowedTargets.addAll(direction.rightDiagonal(originRow, originColumn, checkForKingSafety));
        return allowedTargets;
    }
}
