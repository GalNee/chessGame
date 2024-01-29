package Pieces;

import board.Board;
import board.Move;
import board.MoveChecker;

import java.util.ArrayList;

public class Pawn extends Piece {


    public Pawn(PieceColor color) {
        super(color);
        shape = PieceShape.PAWN;
        passantable = false;
    }


    public ArrayList<int[]> allowedTargets(int originRow, int originColumn, boolean checkForKingSafety) {
        ArrayList<int[]> allowedTargets = new ArrayList<>();
        int directionalIncrement;
        int startingRow;
        if (color == PieceColor.BLACK) {
            directionalIncrement = -1;
            startingRow = 6;
        } else {
            directionalIncrement = 1;
            startingRow = 1;
        }
        if (Board.shared.getBoard()[originRow + directionalIncrement][originColumn].getPiece() == null) {
            if (checkForKingSafety) {
                if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, originRow + directionalIncrement, originColumn), false))
                    allowedTargets.add(new int[]{originRow + directionalIncrement, originColumn});
            } else allowedTargets.add(new int[]{originRow+directionalIncrement, originColumn});
            if (startingRow == originRow && Board.shared.getBoard()[originRow + 2 * directionalIncrement][originColumn].getPiece() == null)
                if (checkForKingSafety) {
                    if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, originRow + 2 * directionalIncrement, originColumn), false))
                        allowedTargets.add(new int[]{originRow + 2*directionalIncrement, originColumn});
                } else allowedTargets.add(new int[]{originRow+2*directionalIncrement, originColumn});
        }
        for (int i = -1; i < 2; i += 2) {
            if (originColumn + i > -1 && originColumn + i < 8) {
                if (Board.shared.getBoard()[originRow + directionalIncrement][originColumn + i].getPiece() != null) {
                    if (Board.shared.getBoard()[originRow + directionalIncrement][originColumn + i].getPiece().getColor() != color)
                        if (checkForKingSafety) {
                            if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, originRow + directionalIncrement, originColumn + i), false))
                                allowedTargets.add(new int[]{originRow + directionalIncrement, originColumn + i});
                        } else allowedTargets.add(new int[]{originRow + directionalIncrement, originColumn + i});

                }
                if (Board.shared.getBoard()[originRow][originColumn + i].getPiece() != null) {
                    if (Board.shared.getBoard()[originRow][originColumn + i].getPiece().isPassantable()) {
                        if (checkForKingSafety) {
                            if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, originRow + directionalIncrement, originColumn + i), true))
                                allowedTargets.add(new int[]{originRow + directionalIncrement, originColumn + i});
                        }
                        else allowedTargets.add(new int[]{originRow + directionalIncrement, originColumn + i});

                    }
                }
            }
        }
        return allowedTargets;
    }




}

