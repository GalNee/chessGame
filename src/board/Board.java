package board;

import Game.*;
import Pieces.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Board {
    public static Board shared = new Board();

    private Board() {
    }

    Square[][] board = new Square[8][8];
    ArrayList<String> boardHistory = new ArrayList<>();
    MoveChecker checker = new MoveChecker();
    double fiftyMove = 0;
    PieceColor turn;
    ArrayList<Move>[] moves = new ArrayList[]{new ArrayList<>(), new ArrayList<>()};
    ArrayList<String>[] takenPieces = new ArrayList[]{new ArrayList<>(), new ArrayList<>()};

    public PieceColor opponentColor(PieceColor color){
        if (color == PieceColor.WHITE) return PieceColor.BLACK;
        return PieceColor.WHITE;
    }
    public void printBoard() {
        for (int i = 7; i > -1; i--) {
            System.out.print(Math.abs(i + 1) + " ");
            for (Square square : board[i]) System.out.print(square);
            if (i == 4){
                System.out.print("\tblack took:");
                for (String piece : takenPieces[1]) System.out.print(piece + ", ");
            } else if (i==3) {
                System.out.print("\twhite took:");
                for (String piece : takenPieces[0]) System.out.print(piece + ", ");
            }
            System.out.println(" ");
        }
        System.out.print("\u001B[38;2;30;31;34m" + "1 " + " \u001B[0m");
        if (turn == PieceColor.WHITE) {
            for (char chr = 'A'; chr < 'I'; chr++) System.out.print(chr + "\u001B[38;2;30;31;34m" + "♟" + " \u001B[0m");
        } else {
            for (char chr = 'A'; chr <= 'H'; chr++)
                System.out.print(chr + "\u001B[38;2;30;31;34m" + "♟" + " \u001B[0m");
        }
    }

    public void setStartPosition() {
        turn = PieceColor.WHITE;
        PieceColor color;
        SquareColor squareColor;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 == 0) squareColor = SquareColor.BLACK;
                else squareColor = SquareColor.WHITE;
                board[i][j] = new Square(squareColor, null);
            }

        }
        for (int i = 0; i < 8; i += 7) {
            if (i == 0) color = PieceColor.WHITE;
            else color = PieceColor.BLACK;
            board[i][0].setPiece(new Rook(color));
            board[i][1].setPiece(new Knight(color));
            board[i][2].setPiece(new Bishop(color));
            board[i][3].setPiece(new Queen(color));
            board[i][4].setPiece(new King(color));
            board[i][5].setPiece(new Bishop(color));
            board[i][6].setPiece(new Knight(color));
            board[i][7].setPiece(new Rook(color));
            for (int j = 0; j < 8; j++) board[5 * i / 7 + 1][j].setPiece(new Pawn(color));
        }
        boardHistory.add(Arrays.deepToString(board.clone()));
    }

    public void longCastle() {
        PieceColor tempTurn;
        int row;
        if (turn == PieceColor.BLACK) tempTurn = PieceColor.WHITE;
        else tempTurn = PieceColor.BLACK;
        row = 7 * turn.getValue();
        if (checker.canLongCastle(turn)) {
            moves[turn.getValue()].add(new Move(row, 4, row, 2));
            board[row][4].setPiece(null);
            board[row][0].setPiece(null);
            board[row][3].setPiece(new Rook(turn));
            board[row][2].setPiece(new King(turn));
            turn = tempTurn;
            fiftyMove += 0.5;
            boardHistory.add(Arrays.deepToString(board.clone()));
            repetitionCheck();
            printBoard();
        } else System.out.println("That's not a valid move, try again");


    }

    public void shortCastle() {
        PieceColor tempTurn;
        int row;
        if (turn == PieceColor.BLACK) tempTurn = PieceColor.WHITE;
        else tempTurn = PieceColor.BLACK;
        row = 7 * turn.getValue();
        if (checker.canShortCastle(turn)) {
            moves[turn.getValue()].add(new Move(row, 4, row, 6));
            board[row][4].setPiece(null);
            board[row][7].setPiece(null);
            board[row][5].setPiece(new Rook(turn));
            board[row][6].setPiece(new King(turn));
            turn = tempTurn;
            fiftyMove += 0.5;
            boardHistory.add(Arrays.deepToString(board.clone()));
            repetitionCheck();
            printBoard();
        } else System.out.println("That's not a valid move, try again");
    }

    private void resetAllPassant() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j].getPiece() != null) {
                    if (board[i][j].getPiece().getShape() == PieceShape.PAWN) {
                        board[i][j].getPiece().setPassantable(false);
                    }
                }
            }
        }
    }
    private void repetitionCheck() {
        if (Collections.frequency(boardHistory, Arrays.deepToString(board)) == 3){
            Game.shared.setGameIsOn(false);
            Game.shared.setResult(Result.DRAW);
        }
    }

    public void move(Move move) {
        if (isValidMove(move)) {
            resetAllPassant();
            moves[turn.getValue()].add(move);
            if (board[move.targetRow][move.targetColumn].getPiece() != null)
                takenPieces[turn.getValue()].add(board[move.targetRow][move.targetColumn].getPiece().toString());
            else if (move.isPassantMove())
                takenPieces[turn.getValue()].add(board[move.originRow][move.targetColumn].getPiece().toString());
            Piece movedPiece = board[move.originRow][move.originColumn].getPiece();
            Piece targetedPiece = board[move.targetRow][move.targetColumn].getPiece();
            if (movedPiece.getShape() == PieceShape.PAWN && -7 * turn.getValue() + 7 == move.targetRow) {
                checker.pawnPromote(move);
                movedPiece = board[move.originRow][move.originColumn].getPiece();
            }
            if (movedPiece.getShape() == PieceShape.PAWN && Math.abs(move.targetRow - move.originRow) == 2)
                movedPiece.setPassantable(true);
            board[move.originRow][move.originColumn].setPiece(null);
            board[move.targetRow][move.targetColumn].setPiece(movedPiece);
            if (move.isPassantMove()) {
                targetedPiece = board[move.originRow][move.targetColumn].getPiece();
                board[move.originRow][move.targetColumn].setPiece(null);
            }
            if (targetedPiece != null || movedPiece.getShape() == PieceShape.PAWN) fiftyMove = 0;
            else fiftyMove += 0.5;
            if (fiftyMove == 50 && Game.shared.isGameIsOn()){
                Game.shared.setGameIsOn(false);
                Game.shared.setResult(Result.DRAW);
            }
            turn = opponentColor(turn);
            boardHistory.add(Arrays.deepToString(board.clone()));
            repetitionCheck();
            printBoard();
        } else System.out.println("That's not a valid move, try again");
    }

    private boolean isValidMove(Move move) {
        if (move.originRow > 7 || move.originRow < 0 || move.originColumn > 7 || move.originColumn < 0 || move.targetRow > 7 || move.targetRow < 0 || move.targetColumn > 7 || move.targetColumn < 0 || board[move.originRow][move.originColumn].getPiece() == null)
            return false;
        if (board[move.originRow][move.originColumn].getPiece().getColor() != turn) return false;
        return (move.originColumn != move.targetColumn || move.originRow != move.targetRow) && checker.checkIfCanMove(move);

    }
}
