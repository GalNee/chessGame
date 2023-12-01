package board;

import java.util.ArrayList;
import java.util.Arrays;

public class MoveChecker {
    Square[][] board;
    Move move;
    ArrayList<int[]> allowedTargets = new ArrayList<>();

    public MoveChecker(Move move, Square[][] board) {
        this.move = move;
        this.board = board;

    }

    private void rowMove() {
        int column1 = move.originColumn + 1;
        int directionalIncrement = 1;
        while (column1 > -1) {
            if (column1 > 7) {
                if (move.originColumn > 0)
                    column1 = move.originColumn - 1;
                else
                    break;
                directionalIncrement = -1;
            }
            if (board[move.originRow][column1].getPiece() == null) {
                allowedTargets.add(new int[]{column1, move.originRow});
            } else {
                if (board[move.originRow][column1].getPiece().getColor() != board[move.originRow][move.originColumn].getPiece().getColor()) {
                    allowedTargets.add(new int[]{column1, move.originRow});
                }

                column1 += 10 * directionalIncrement;


            }
            column1 += directionalIncrement;
        }

    }

    private void columnMove() {
        int row1 = move.originRow + 1;
        int directionalIncrement = 1;
        while (row1 > -1) {
            if (row1 > 7) {
                if (move.originRow > 0)
                    row1 = move.originRow - 1;
                else
                    break;
                directionalIncrement = -1;
            }
            if (board[row1][move.originColumn].getPiece() == null) {
                allowedTargets.add(new int[]{move.originColumn, row1});

            } else {
                if (board[row1][move.originColumn].getPiece().getColor() != board[move.originRow][move.originColumn].getPiece().getColor()) {
                    allowedTargets.add(new int[]{move.originColumn, row1});
                }

                row1 += 10 * directionalIncrement;


            }
            row1 += directionalIncrement;
        }

    }

    private void rightDiagonal() {
        int column1 = move.originColumn + 1;
        int row1 = move.originRow + 1;
        int directionalIncrement = 1;
        while (column1 > -1 && row1 > -1) {
            if (column1 > 7 || row1 > 7) {
                if (move.originColumn > 0 && move.originRow > 0) {
                    column1 = move.originColumn - 1;
                    row1 = move.originRow - 1;
                } else
                    break;
                directionalIncrement = -1;
            }
            if (board[row1][column1].getPiece() == null)
                allowedTargets.add(new int[]{column1, row1});
            else {
                if (board[row1][column1].getPiece().getColor() != board[move.originRow][move.originColumn].getPiece().getColor()) {
                    allowedTargets.add(new int[]{column1, row1});
                }

                column1 += 10 * directionalIncrement;


            }
            column1 += directionalIncrement;
            row1 += directionalIncrement;
        }

    }

    private void leftDiagonal() {
        int column1 = move.originColumn - 1;
        int row1 = move.originRow + 1;
        int directionalIncrement = 1;
        while (column1 < 8 && row1 > -1) {
            if (column1 < 0 || row1 > 7) {
                if (move.originColumn < 7 && move.originRow > 0) {
                    column1 = move.originColumn + 1;
                    row1 = move.originRow - 1;
                } else
                    break;
                directionalIncrement = -1;
            }
            if (board[row1][column1].getPiece() == null)
                allowedTargets.add(new int[]{column1, row1});
            else {
                if (board[row1][column1].getPiece().getColor() != board[move.originRow][move.originColumn].getPiece().getColor()) {
                    allowedTargets.add(new int[]{column1, row1});
                }

                column1 -= 10 * directionalIncrement;


            }
            column1 -= directionalIncrement;
            row1 += directionalIncrement;
        }
    }

    boolean contains(ArrayList<int[]> moves, Move move) {
        for (int[] m : moves) {
            if (Arrays.equals(m, new int[]{move.targetColumn, move.targetRow})) {
                return true;
            }
        }
        return false;
    }

    boolean checkIfCanMove() {

        switch (board[move.originRow][move.originColumn].getPiece().shape) {
//            case KING -> {
//                return kingAbleToMove();
//            }
            case QUEEN -> {
                return isQueenAbleToMove();
            }
            case BISHOP -> {
                return isBishopAbleToMove();
            }
//            case KNIGHT -> {
//                return knightAbleToMove();
//            }
            case ROOK -> {
                return isRookAbleToMove();
            }
            case PAWN -> {
                return isPawnAbleToMove();
            }
        }
        return false;
    }


    //    boolean kingAbleToMove() {
//
//    }
//
    private boolean isQueenAbleToMove() {
        rowMove();
        columnMove();
        rightDiagonal();
        leftDiagonal();
        return contains(allowedTargets, move);
    }
//
//    boolean knightAbleToMove() {
//    }

    private boolean isRookAbleToMove() {
        rowMove();
        columnMove();
        return contains(allowedTargets, move);
    }

    private boolean isPawnAbleToMove() {

        return true;
    }

    private boolean isBishopAbleToMove() {
        rightDiagonal();
        leftDiagonal();
        return contains(allowedTargets, move);
    }

}