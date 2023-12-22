package board;

import Pieces.PieceColor;
import Pieces.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class MoveChecker {
    Square[][] board;
    Move move;


    ArrayList<int[]> allowedTargets = new ArrayList<>();

    public MoveChecker(Move move, Square[][] board) {
        this.move = move;
        this.board = board;

    }

    private void allowedTargetsFromArray(int[][] theArray) {
        for (int[] m : theArray) {
            if (m[0] < 8 && m[0] > -1 && m[1] < 8 && m[1] > -1) {
                if (board[m[1]][m[0]].getPiece() == null)
                    allowedTargets.add(m);
                else if (board[m[1]][m[0]].getPiece().getColor() != board[move.originRow][move.originColumn].getPiece().getColor())
                    allowedTargets.add(m);
            }
        }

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
            case KING -> {
                return kingAbleToMove();
            }
            case QUEEN -> {
                return isQueenAbleToMove();
            }
            case BISHOP -> {
                return isBishopAbleToMove();
            }
            case KNIGHT -> {
                return knightAbleToMove();
            }
            case ROOK -> {
                return isRookAbleToMove();
            }
            case PAWN -> {
                return isPawnAbleToMove();
            }
        }
        return false;
    }


    boolean kingAbleToMove() {
        int[][] kingMoves = new int[][]{{move.originColumn + 1, move.originRow},
                {move.originColumn + 1, move.originRow + 1},
                {move.originColumn + 1, move.originRow - 1},
                {move.originColumn, move.originRow + 1},
                {move.originColumn, move.originRow - 1},
                {move.originColumn - 1, move.originRow},
                {move.originColumn - 1, move.originRow + 1},
                {move.originColumn - 1, move.originRow - 1},
        };
        allowedTargetsFromArray(kingMoves);
        return contains(allowedTargets, move);
    }

    private boolean isQueenAbleToMove() {
        rowMove();
        columnMove();
        rightDiagonal();
        leftDiagonal();
        return contains(allowedTargets, move);
    }

    boolean knightAbleToMove() {
        int[][] knightMoves = new int[][]{{move.originColumn + 2, move.originRow + 1},
                {move.originColumn + 1, move.originRow + 2},
                {move.originColumn - 1, move.originRow + 2},
                {move.originColumn - 2, move.originRow + 1},
                {move.originColumn - 2, move.originRow - 1},
                {move.originColumn - 1, move.originRow - 2},
                {move.originColumn + 1, move.originRow - 2},
                {move.originColumn + 2, move.originRow - 1},
        };
        allowedTargetsFromArray(knightMoves);
        return contains(allowedTargets, move);
    }

    private boolean isRookAbleToMove() {
        rowMove();
        columnMove();
        return contains(allowedTargets, move);
    }

    private boolean isPawnAbleToMove() {
        int directionalIncrement;
        int startingRow;
        PieceColor color = board[move.originRow][move.originColumn].getPiece().getColor();
        if (color == PieceColor.BLACK) {
            directionalIncrement = -1;
            startingRow = 6;
        } else {
            directionalIncrement = 1;
            startingRow = 1;
        }
        if (board[move.originRow + directionalIncrement][move.originColumn].getPiece() == null) {
            allowedTargets.add(new int[]{move.originColumn, move.originRow + directionalIncrement});
            if (startingRow == move.originRow && board[move.originRow + 2 * directionalIncrement][move.originColumn].getPiece() == null)
                allowedTargets.add(new int[]{move.originColumn, move.originRow + 2 * directionalIncrement});
        }
        for (int i = -1; i < 2; i += 2) {
            if (board[move.originRow + directionalIncrement][move.originColumn + i].getPiece() != null) {
                if (board[move.originRow + directionalIncrement][move.originColumn + i].getPiece().getColor() != board[move.originRow][move.originColumn].getPiece().getColor())
                    allowedTargets.add(new int[]{move.originColumn + i, move.originRow + directionalIncrement});
            }
        }
        if (contains(allowedTargets, move) && move.targetRow == (3.5 * directionalIncrement + 3.5))
            pawnPromote();
        return contains(allowedTargets, move);
    }

    private boolean isBishopAbleToMove() {
        rightDiagonal();
        leftDiagonal();
        return contains(allowedTargets, move);
    }

    private void pawnPromote() {
        Scanner reader = new Scanner(System.in);
        System.out.println("You want to promote your pawn into a: (r=♜, b=♝, n=♞, anything else=♛) ");
        char inputPromotedPiece = reader.next().charAt(0);
        Piece promotedPiece;
        switch (inputPromotedPiece) {
            case 'r' -> {
                promotedPiece = new Rook(board[move.originRow][move.originColumn].getPiece().getColor());
            }
            case 'b' -> {
                promotedPiece = new Bishop(board[move.originRow][move.originColumn].getPiece().getColor());
            }
            case 'n' -> {
                promotedPiece = new Knight(board[move.originRow][move.originColumn].getPiece().getColor());
            }
            default -> {
                promotedPiece = new Queen(board[move.originRow][move.originColumn].getPiece().getColor());
            }
        }

        board[move.originRow][move.originColumn].setPiece(promotedPiece);
    }

}