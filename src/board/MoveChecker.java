package board;

import Game.*;
import Pieces.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;


public class MoveChecker {
    public static MoveChecker shared = new MoveChecker();

    private MoveChecker() {
    }

    public boolean canLongCastle(PieceColor color) {
        ArrayList<int[]> attackedSquares = attackedSquares(color, false);
        if (arrayListContains(attackedSquares, new int[]{7 * color.getValue(), 4}) || arrayListContains(attackedSquares, new int[]{7 * color.getValue(), 3}) || arrayListContains(attackedSquares, new int[]{7 * color.getValue(), 2}))
            return false;
        for (Move move : Board.shared.moves[color.getValue()]) {
            if ((move.originColumn == 4 || move.originColumn == 0) && move.originRow == (7 * color.getValue()))
                return false;
        }
        for (Move move : Board.shared.moves[1 - color.getValue()]) {
            if ((move.targetColumn == 4 || move.targetColumn == 0) && move.targetRow == (7 * color.getValue()))
                return false;
        }
        return Board.shared.board[7 * color.getValue()][3].getPiece() == null && Board.shared.board[7 * color.getValue()][2].getPiece() == null && Board.shared.board[7 * color.getValue()][1].getPiece() == null;
    }

    public boolean canShortCastle(PieceColor color) {
        ArrayList<int[]> attackedSquares = attackedSquares(color, false);
        if (arrayListContains(attackedSquares, new int[]{7 * color.getValue(), 4}) || arrayListContains(attackedSquares, new int[]{7 * color.getValue(), 5}) || arrayListContains(attackedSquares, new int[]{7 * color.getValue(), 6}))
            return false;
        for (Move move : Board.shared.moves[color.getValue()]) {
            if ((move.originColumn == 4 || move.originColumn == 7) && move.originRow == (7 * color.getValue()))
                return false;
        }
        for (Move move : Board.shared.moves[1 - color.getValue()]) {
            if ((move.targetColumn == 4 || move.targetColumn == 7) && move.targetRow == (7 * color.getValue()))
                return false;

        }
        return Board.shared.board[7 * color.getValue()][5].getPiece() == null && Board.shared.board[7 * color.getValue()][6].getPiece() == null;
    }

    private boolean contains(ArrayList<int[]> targets, int[] target) {
        for (int[] m : targets) {
            if (Objects.equals(Arrays.toString(m), Arrays.toString(target))) return true;
        }
        return false;
    }

    private void tempMovePiece(Move move) {
        Board.shared.board[move.targetRow][move.targetColumn].setPiece(Board.shared.board[move.originRow][move.originColumn].getPiece());
        Board.shared.board[move.originRow][move.originColumn].setPiece(null);
    }

    private void movePieceBack(Move move, Piece targetedPiece) {
        Board.shared.board[move.originRow][move.originColumn].setPiece(Board.shared.board[move.targetRow][move.targetColumn].getPiece());
        Board.shared.board[move.targetRow][move.targetColumn].setPiece(targetedPiece);
    }

    private boolean isInCheck(PieceColor color) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (Board.shared.board[i][j].getPiece() != null) {
                    if (Board.shared.board[i][j].getPiece().getShape() == PieceShape.KING) {
                        if (Board.shared.board[i][j].getPiece().getColor() == color) {
                            if (arrayListContains(attackedSquares(color, false), new int[]{i, j})) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean notInCheck(Move move, boolean isPassant) {
        PieceColor color = Board.shared.board[move.originRow][move.originColumn].getPiece().getColor();
        if (isPassant) tempMovePiece(new Move(move.originRow, move.targetColumn, move.targetRow, move.targetColumn));
        Piece targetedPiece = Board.shared.board[move.targetRow][move.targetColumn].getPiece();
        tempMovePiece(move);
        boolean inCheck = isInCheck(color);
        movePieceBack(move, targetedPiece);
        if (isPassant) tempMovePiece(new Move(move.targetRow, move.targetColumn, move.originRow, move.targetColumn));
        return !inCheck;
    }

    public void staleCheckMate() {
        if (attackedSquares(Board.shared.turn, true).isEmpty()) {
            Game.shared.setGameIsOn(false);
            if (isInCheck(Board.shared.opponentColor(Board.shared.turn))) {
                if (Board.shared.turn == PieceColor.WHITE) Game.shared.setResult(Result.WHITE);
                else Game.shared.setResult(Result.BLACK);
            } else Game.shared.setResult(Result.DRAW);
        }
    }

    public boolean checkIfCanMove(Move move) {
        return contains(Board.shared.getBoard()[move.originRow][move.originColumn].getPiece().allowedTargets(move.originRow, move.originColumn, true), new int[]{move.targetRow, move.targetColumn});
    }

    private boolean arrayListContains(ArrayList<int[]> arrayl, int[] m) {
        for (int[] ar : arrayl) {
            if (Objects.equals(Arrays.toString(m), Arrays.toString(ar))) return true;
        }
        return false;
    }

    private ArrayList<int[]> attackedSquares(PieceColor color, boolean checkForKingSafety) {
        ArrayList<int[]> attackedSquares = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (Board.shared.board[i][j].getPiece() != null) {
                    if (Board.shared.board[i][j].getPiece().getColor() != color)
                        attackedSquares.addAll(Board.shared.board[i][j].getPiece().allowedTargets(i, j, checkForKingSafety));
                }
            }
        }
        return attackedSquares;
    }

    public void pawnPromote(Move move) {
        Scanner reader = new Scanner(System.in);
        System.out.println("You want to promote your pawn into a: (r=♜, b=♝, n=♞, anything else=♛) ");
        char inputPromotedPiece = reader.next().charAt(0);
        Piece promotedPiece;
        switch (inputPromotedPiece) {
            case 'r' ->
                    promotedPiece = new Rook(Board.shared.board[move.originRow][move.originColumn].getPiece().getColor());
            case 'b' ->
                    promotedPiece = new Bishop(Board.shared.board[move.originRow][move.originColumn].getPiece().getColor());
            case 'n' ->
                    promotedPiece = new Knight(Board.shared.board[move.originRow][move.originColumn].getPiece().getColor());
            default ->
                    promotedPiece = new Queen(Board.shared.board[move.originRow][move.originColumn].getPiece().getColor());
        }
        Board.shared.board[move.originRow][move.originColumn].setPiece(promotedPiece);
    }
}