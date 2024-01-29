package Pieces;

import board.Board;
import board.Move;
import board.MoveChecker;

import java.util.ArrayList;

public class Knight extends Piece {
    public Knight(PieceColor color) {
        super(color);
        shape = PieceShape.KNIGHT;

    }


    public ArrayList<int[]> allowedTargets(int originRow, int originColumn, boolean checkForKingSafety) {
        ArrayList<int[]> allowedTargets = new ArrayList<>();
        for (int row = originRow - 2; row < originRow + 3; row++) {
            for (int column = originColumn - 2; column < originColumn + 3; column++) {
                if (column < 8 && column > -1 && row < 8 && row > -1) {
                    if (Math.abs(originRow - row) + Math.abs(originColumn - column) == 3) {
                        if (Board.shared.getBoard()[row][column].getPiece() == null) {
                            if (checkForKingSafety) {
                                if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, row, column), false))
                                    allowedTargets.add(new int[]{row, column});
                            } else allowedTargets.add(new int[]{row, column});
                        }
                        else if (Board.shared.getBoard()[row][column].getPiece().getColor() != color)
                            if (checkForKingSafety) {
                                if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, row, column), false))
                                    allowedTargets.add(new int[]{row, column});
                            } else allowedTargets.add(new int[]{row, column});

                    }
                }
            }
        }
        return allowedTargets;
    }


}
