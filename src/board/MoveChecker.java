package board;

import Game.*;
import Pieces.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;


public class MoveChecker {
    ArrayList<Move> ownLegalMoves = new ArrayList<>();
    ArrayList<Move> legalMovement = new ArrayList<>();
    ArrayList<int[]> attackedSquares = new ArrayList<>();
    ArrayList<Move> notAllowedMoves = new ArrayList<>();

    private void setLegalMovement(PieceColor color) {
        legalMovement = new ArrayList<>();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (Board.shared.board[row][col].getPiece() != null) {
                    if (Board.shared.board[row][col].getPiece().getColor() == color) {
                        switch (Board.shared.board[row][col].getPiece().getShape()) {
                            case KING -> kingAbleToMove(row, col, color);
                            case QUEEN -> queenAbleToMove(row, col, color);
                            case BISHOP -> bishopAbleToMove(row, col, color);
                            case KNIGHT -> knightAbleToMove(row, col, color);
                            case ROOK -> rookAbleToMove(row, col, color);
                            case PAWN -> pawnAbleToMove(row, col, color);
                        }
                    }
                }
            }
        }
    }

    private void setAvailableMoves(PieceColor color) {
        notAllowedMoves = new ArrayList<>();
        setLegalMovement(color);
        ownLegalMoves = (ArrayList<Move>)legalMovement.clone();
        for (Move move : ownLegalMoves) {
            if (isInCheck(color, move)) notAllowedMoves.add(move);
        }

    }

    public boolean canLongCastle(PieceColor color) {

        legalMovement = new ArrayList<>();
        attackedSquares = new ArrayList<>();
        if (color == PieceColor.BLACK) setAvailableMoves(PieceColor.WHITE);
        else setAvailableMoves(PieceColor.BLACK);
        setAttackedSquares(ownLegalMoves);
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
        legalMovement = new ArrayList<>();
        attackedSquares = new ArrayList<>();
        if (color == PieceColor.BLACK) setAvailableMoves(PieceColor.WHITE);
        else setAvailableMoves(PieceColor.BLACK);
        setAttackedSquares(ownLegalMoves);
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

    private void allowedTargetsFromArray(int[][] theArray, int originRow, int originColumn, PieceColor color) {
        for (int[] m : theArray) {
            if (m[0] < 8 && m[0] > -1 && m[1] < 8 && m[1] > -1) {
                if (Board.shared.board[m[1]][m[0]].getPiece() == null)
                    legalMovement.add(new Move(originRow, originColumn, m[1], m[0]));
                else if (Board.shared.board[m[1]][m[0]].getPiece().getColor() != color)
                    legalMovement.add(new Move(originRow, originColumn, m[1], m[0]));
            }
        }

    }

    private void rowMove(int originRow, int originColumn, PieceColor color) {
        int column1 = originColumn + 1;
        int directionalIncrement = 1;
        while (column1 > -1) {
            if (column1 > 7) {
                if (originColumn > 0) column1 = originColumn - 1;
                else break;
                directionalIncrement = -1;
            }
            if (Board.shared.board[originRow][column1].getPiece() == null) {
                legalMovement.add(new Move(originRow, originColumn, originRow, column1));
            } else {
                if (Board.shared.board[originRow][column1].getPiece().getColor() != color) {
                    legalMovement.add(new Move(originRow, originColumn, originRow, column1));
                }

                column1 += 10 * directionalIncrement;


            }
            column1 += directionalIncrement;
        }

    }



    private void columnMove(int originRow, int originColumn, PieceColor color) {
        int row1 = originRow + 1;
        int directionalIncrement = 1;
        while (row1 > -1) {
            if (row1 > 7) {
                if (originRow > 0) row1 = originRow - 1;
                else break;
                directionalIncrement = -1;
            }
            if (Board.shared.board[row1][originColumn].getPiece() == null) {
                legalMovement.add(new Move(originRow, originColumn, row1, originColumn));

            } else {
                if (Board.shared.board[row1][originColumn].getPiece().getColor() != color) {
                    legalMovement.add(new Move(originRow, originColumn, row1, originColumn));
                }

                row1 += 10 * directionalIncrement;


            }
            row1 += directionalIncrement;
        }

    }

    private void rightDiagonal(int originRow, int originColumn, PieceColor color) {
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
            if (Board.shared.board[row1][column1].getPiece() == null)
                legalMovement.add(new Move(originRow, originColumn, row1, column1));
            else {
                if (Board.shared.board[row1][column1].getPiece().getColor() != color)
                    legalMovement.add(new Move(originRow, originColumn, row1, column1));


                column1 += 10 * directionalIncrement;


            }
            column1 += directionalIncrement;
            row1 += directionalIncrement;
        }

    }

    private void leftDiagonal(int originRow, int originColumn, PieceColor color) {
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
            if (Board.shared.board[row1][column1].getPiece() == null)
                legalMovement.add(new Move(originRow, originColumn, row1, column1));
            else {
                if (Board.shared.board[row1][column1].getPiece().getColor() != color) {
                    legalMovement.add(new Move(originRow, originColumn, row1, column1));
                }

                column1 -= 10 * directionalIncrement;


            }
            column1 -= directionalIncrement;
            row1 += directionalIncrement;
        }
    }

    private boolean contains(ArrayList<Move> moves, Move move) {
        for (Move m : moves) {
            if (Objects.equals(m.toString(), move.toString())) {
                if (m.isPassantMove()) move.setPassantMove(true);
                return true;
            }
        }
        return false;
    }

    private void tempMovePiece(Move move) {
        if (move.isPassantMove()) Board.shared.board[move.originRow][move.targetColumn].setPiece(null);
        Board.shared.board[move.targetRow][move.targetColumn].setPiece(Board.shared.board[move.originRow][move.originColumn].getPiece());
        Board.shared.board[move.originRow][move.originColumn].setPiece(null);
    }
    private void movePieceBack(Move move, Piece targetedPiece, PieceColor enemyColor){
        if (move.isPassantMove()) Board.shared.board[move.originRow][move.targetColumn].setPiece(new Pawn(enemyColor));
        Board.shared.board[move.originRow][move.originColumn].setPiece(Board.shared.board[move.targetRow][move.targetColumn].getPiece());
        Board.shared.board[move.targetRow][move.targetColumn].setPiece(targetedPiece);
    }

    private boolean isInCheck(PieceColor color, Move move) {
        boolean isCheck = false;
        PieceColor enemyColor = Board.shared.opponentColor(color);
        Piece targetedPiece = Board.shared.board[move.targetRow][move.targetColumn].getPiece();
        tempMovePiece(move);
        setLegalMovement(enemyColor);
        setAttackedSquares(legalMovement);
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (Board.shared.board[i][j].getPiece() != null) {
                    if (Board.shared.board[i][j].getPiece().getShape() == PieceShape.KING) {
                        if (Board.shared.board[i][j].getPiece().getColor() == color) {
                            if (arrayListContains(attackedSquares, new int[]{i, j})) isCheck = true;
                        }
                    }
                }
            }
        }
        movePieceBack(move, targetedPiece, enemyColor);
        return isCheck;
    }
    private void staleOrCheckMate(PieceColor color, PieceColor enemyColor, Move move){
        boolean check = isInCheck(enemyColor, move);
        tempMovePiece(move);
        setAvailableMoves(enemyColor);
        if (Arrays.toString(ownLegalMoves.toArray()).equals(Arrays.toString(notAllowedMoves.toArray()))){
            Game.shared.setGameIsOn(false);
            if (!check) Game.shared.setResult(Result.DRAW);
            else {
                if (color == PieceColor.WHITE) Game.shared.setResult(Result.WHITE);
                else Game.shared.setResult(Result.BLACK);
            }
        }
    }

    public boolean checkIfCanMove(Move theMove) {
        Piece targetedPiece = Board.shared.board[theMove.targetRow][theMove.targetColumn].getPiece();
        PieceColor color = Board.shared.board[theMove.originRow][theMove.originColumn].getPiece().getColor();
        PieceColor enemyColor = Board.shared.opponentColor(color);
        setAvailableMoves(color);
        if (contains(ownLegalMoves, theMove) && !contains(notAllowedMoves, theMove)){
            staleOrCheckMate(color, enemyColor, theMove);
            movePieceBack(theMove, targetedPiece, enemyColor);
            return true;
        }
        return false;
    }

    private boolean arrayListContains(ArrayList<int[]> arrayl, int[] m) {
        for (int[] ar : arrayl) {
            if (Objects.equals(Arrays.toString(m), Arrays.toString(ar))) return true;
        }
        return false;
    }


    private void kingAbleToMove(int originRow, int originColumn, PieceColor color) {
        int[][] kingMoves = new int[][]{{originColumn + 1, originRow}, {originColumn + 1, originRow + 1}, {originColumn + 1, originRow - 1}, {originColumn, originRow + 1}, {originColumn, originRow - 1}, {originColumn - 1, originRow}, {originColumn - 1, originRow + 1}, {originColumn - 1, originRow - 1},};
        allowedTargetsFromArray(kingMoves, originRow, originColumn, color);
    }

    private void queenAbleToMove(int originRow, int originColumn, PieceColor color) {
        rowMove(originRow, originColumn, color);
        columnMove(originRow, originColumn, color);
        rightDiagonal(originRow, originColumn, color);
        leftDiagonal(originRow, originColumn, color);
    }

    private void knightAbleToMove(int originRow, int originColumn, PieceColor color) {
        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                if (Math.abs(originRow - row) + Math.abs(originColumn - column) == 3)

            }
        }
    }

    private void rookAbleToMove(int originRow, int originColumn, PieceColor color) {
        rowMove(originRow, originColumn, color);
        columnMove(originRow, originColumn, color);
    }

    private void setAttackedSquares(ArrayList<Move> legalMoves) {
        attackedSquares = new ArrayList<>();
        for (Move move : legalMoves) attackedSquares.add(new int[]{move.targetRow, move.targetColumn});
    }


    private void pawnAbleToMove(int originRow, int originColumn, PieceColor color) {
        int directionalIncrement;
        int startingRow;
        if (color == PieceColor.BLACK) {
            directionalIncrement = -1;
            startingRow = 6;
        } else {
            directionalIncrement = 1;
            startingRow = 1;
        }
        if (Board.shared.board[originRow + directionalIncrement][originColumn].getPiece() == null) {
            legalMovement.add(new Move(originRow, originColumn, originRow + directionalIncrement, originColumn));
            if (startingRow == originRow && Board.shared.board[originRow + 2 * directionalIncrement][originColumn].getPiece() == null)
                legalMovement.add(new Move(originRow, originColumn, originRow + 2 * directionalIncrement, originColumn));
        }
        for (int i = -1; i < 2; i += 2) {
            if (originColumn + i > -1 && originColumn + i < 8) {
                if (Board.shared.board[originRow + directionalIncrement][originColumn + i].getPiece() != null) {
                    if (Board.shared.board[originRow + directionalIncrement][originColumn + i].getPiece().getColor() != color)
                        legalMovement.add(new Move(originRow, originColumn, originRow + directionalIncrement, originColumn + i));

                }
                if (Board.shared.board[originRow][originColumn + i].getPiece() != null) {
                    if (Board.shared.board[originRow][originColumn + i].getPiece().isPassantable() && Board.shared.board[originRow][originColumn + i].getPiece().getColor() != color) {
                        Move addedMove = new Move(originRow, originColumn, originRow + directionalIncrement, originColumn + i);
                        addedMove.setPassantMove(true);
                        legalMovement.add(addedMove);

                    }
                }
            }
        }
    }

    private void bishopAbleToMove(int originRow, int originColumn, PieceColor color) {
        rightDiagonal(originRow, originColumn, color);
        leftDiagonal(originRow, originColumn, color);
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