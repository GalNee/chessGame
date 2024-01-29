package Pieces;

import board.Board;
import board.Move;
import board.MoveChecker;

import java.util.ArrayList;

public class MoveDirection {
    public ArrayList<int[]> leftDiagonal(int originRow, int originColumn, boolean checkForKingSafety) {
        ArrayList<int[]> allowedTargets = new ArrayList<>();
        PieceColor color = Board.shared.getBoard()[originRow][originColumn].getPiece().color;
        int column1 = originColumn - 1;
        int row1 = originRow + 1;
        int directionalIncrement = 1;
        while (column1 < 8 && row1 > -1) {
            if (column1 < 0 || row1 > 7) {
                if (originColumn < 7 && originRow > 0) {
                    column1 = originColumn + 1;
                    row1 = originRow - 1;
                } else break;
                directionalIncrement = -1;
            }
            if (Board.shared.getBoard()[row1][column1].getPiece() == null) {
                if (checkForKingSafety) {
                    if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, row1, column1), false))
                        allowedTargets.add(new int[]{row1, column1});
                } else allowedTargets.add(new int[]{row1, column1});
            } else {
                if (Board.shared.getBoard()[row1][column1].getPiece().getColor() != color) {
                    if (checkForKingSafety) {
                        if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, row1, column1), false))
                            allowedTargets.add(new int[]{row1, column1});
                    } else allowedTargets.add(new int[]{row1, column1});
                }
                column1 -= 10 * directionalIncrement;
            }
            column1 -= directionalIncrement;
            row1 += directionalIncrement;
        }
        return allowedTargets;
    }

    public ArrayList<int[]> rightDiagonal(int originRow, int originColumn, boolean checkForKingSafety) {
        ArrayList<int[]> allowedTargets = new ArrayList<>();
        PieceColor color = Board.shared.getBoard()[originRow][originColumn].getPiece().color;
        int column1 = originColumn + 1;
        int row1 = originRow + 1;
        int directionalIncrement = 1;
        while (column1 > -1 && row1 > -1) {
            if (column1 > 7 || row1 > 7) {
                if (originColumn > 0 && originRow > 0) {
                    column1 = originColumn - 1;
                    row1 = originRow - 1;
                } else break;
                directionalIncrement = -1;
            }
            if (Board.shared.getBoard()[row1][column1].getPiece() == null){
                if (checkForKingSafety) {
                    if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, row1, column1), false))
                        allowedTargets.add(new int[]{row1, column1});
                } else allowedTargets.add(new int[]{row1, column1});
            }
            else {
                if (Board.shared.getBoard()[row1][column1].getPiece().getColor() != color) {
                    if (checkForKingSafety) {
                        if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, row1, column1), false))
                            allowedTargets.add(new int[]{row1, column1});
                    } else allowedTargets.add(new int[]{row1, column1});
                }
                column1 += 10 * directionalIncrement;
            }
            column1 += directionalIncrement;
            row1 += directionalIncrement;
        }
        return allowedTargets;
    }

    public ArrayList<int[]> rowMove(int originRow, int originColumn, boolean checkForKingSafety) {
        ArrayList<int[]> allowedTargets = new ArrayList<>();
        PieceColor color = Board.shared.getBoard()[originRow][originColumn].getPiece().color;
        int column1 = originColumn + 1;
        int directionalIncrement = 1;
        while (column1 > -1) {
            if (column1 > 7) {
                if (originColumn > 0) column1 = originColumn - 1;
                else break;
                directionalIncrement = -1;
            }
            if (Board.shared.getBoard()[originRow][column1].getPiece() == null) {
                if (checkForKingSafety) {
                    if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, originRow, column1), false))
                        allowedTargets.add(new int[]{originRow, column1});
                } else allowedTargets.add(new int[]{originRow, column1});
            } else {
                if (Board.shared.getBoard()[originRow][column1].getPiece().getColor() != color) {
                    if (checkForKingSafety) {
                        if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, originRow, column1), false))
                            allowedTargets.add(new int[]{originRow, column1});
                    } else allowedTargets.add(new int[]{originRow, column1});
                }
                column1 += 10 * directionalIncrement;
            }
            column1 += directionalIncrement;
        }
        return allowedTargets;
    }


    public ArrayList<int[]> columnMove(int originRow, int originColumn, boolean checkForKingSafety) {
        ArrayList<int[]> allowedTargets = new ArrayList<>();
        PieceColor color = Board.shared.getBoard()[originRow][originColumn].getPiece().color;
        int row1 = originRow + 1;
        int directionalIncrement = 1;
        while (row1 > -1) {
            if (row1 > 7) {
                if (originRow > 0) row1 = originRow - 1;
                else break;
                directionalIncrement = -1;
            }
            if (Board.shared.getBoard()[row1][originColumn].getPiece() == null) {
                if (checkForKingSafety) {
                    if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, row1, originColumn), false))
                        allowedTargets.add(new int[]{row1, originColumn});
                } else allowedTargets.add(new int[]{row1, originColumn});
            } else {
                if (Board.shared.getBoard()[row1][originColumn].getPiece().getColor() != color) {
                    if (checkForKingSafety) {
                        if (MoveChecker.shared.notInCheck(new Move(originRow, originColumn, row1, originColumn), false))
                            allowedTargets.add(new int[]{row1, originColumn});
                    } else allowedTargets.add(new int[]{row1, originColumn});
                }
                row1 += 10 * directionalIncrement;
            }
            row1 += directionalIncrement;
        }
        return allowedTargets;
    }
}
