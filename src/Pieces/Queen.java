package Pieces;

import java.util.ArrayList;

public class Queen extends Piece {
    public Queen(PieceColor color) {
        super(color);
        shape = PieceShape.QUEEN;

    }

    public ArrayList<int[]> allowedTargets(int originRow, int originColumn, boolean checkForKingSafety) {
        ArrayList<int[]> allowedTargets = new ArrayList<>();
        MoveDirection direction = new MoveDirection();
        allowedTargets.addAll(direction.leftDiagonal(originRow, originColumn, checkForKingSafety));
        allowedTargets.addAll(direction.rightDiagonal(originRow, originColumn, checkForKingSafety));
        allowedTargets.addAll(direction.rowMove(originRow, originColumn, checkForKingSafety));
        allowedTargets.addAll(direction.columnMove(originRow, originColumn, checkForKingSafety));
        return allowedTargets;
    }


}
