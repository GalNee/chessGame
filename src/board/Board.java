package board;

import Pieces.*;

import java.util.Arrays;
import java.util.Collections;


public class Board {
    Square[][] board = new Square[8][8];
    PieceColor turn;

    private void flipBoard() {
        for (Square[] m : board)
            Collections.reverse(Arrays.asList(m));
        Collections.reverse(Arrays.asList(board));
    }

    public void printBoard() {
        int boardFlip = 0;
        if (turn == PieceColor.BLACK) {
            flipBoard();
            boardFlip = 9;
        }
        for (int i = 7; i > -1; i--) {
            System.out.print(Math.abs((i+1) - boardFlip) + " ");
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == null)
                    System.out.print("  ");
                else
                    System.out.print(board[i][j]);
            }
            System.out.println(" ");
        }
        System.out.print("\u001B[38;2;30;31;34m" + "1 " + " \u001B[0m");
        if (turn == PieceColor.WHITE) {
            for (char chr = 'A'; chr < 'I'; chr++)
                System.out.print(chr + "\u001B[38;2;30;31;34m" + "♟" + " \u001B[0m");
        }
        else {
            for (char chr = 'H'; chr >= 'A'; chr--)
                System.out.print(chr + "\u001B[38;2;30;31;34m" + "♟" + " \u001B[0m");
            flipBoard();
        }
    }

    public void setStartPosition() {
        turn = PieceColor.WHITE;
        PieceColor color;
        SquareColor squareColor;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 == 0)
                    squareColor = SquareColor.BLACK;
                else
                    squareColor = SquareColor.WHITE;
                board[i][j] = new Square(squareColor, null);

            }

        }
        for (int i = 0; i < 8; i += 7) {
            if (i == 0)
                color = PieceColor.WHITE;
            else
                color = PieceColor.BLACK;
            board[i][0].setPiece(new Rook(color));
            board[i][1].setPiece(new Knight(color));
            board[i][2].setPiece(new Bishop(color));
            board[i][3].setPiece(new Queen(color));
            board[i][4].setPiece(new King(color));
            board[i][5].setPiece(new Bishop(color));
            board[i][6].setPiece(new Knight(color));
            board[i][7].setPiece(new Rook(color));

            for (int j = 0; j < 8; j++) {
                board[5 * i / 7 + 1][j].setPiece(new Pawn(color));


            }
        }

    }

    public void move(Move move) {
        if (isValidMove(move)) {
            if (turn == PieceColor.WHITE)
                turn = PieceColor.BLACK;
            else
                turn = PieceColor.WHITE;
            Piece movedPiece = board[move.originRow][move.originColumn].getPiece();
            board[move.originRow][move.originColumn].setPiece(null);
            board[move.targetRow][move.targetColumn].setPiece(movedPiece);
            printBoard();
        } else {
            System.out.println("That's not a valid move, try again");
        }
    }

    private boolean isValidMove(Move move) {
        MoveChecker checker = new MoveChecker(move, board);
        if (move.originRow > 7 || move.originRow < 0 || move.originColumn > 7 || move.originColumn < 0 || move.targetRow > 7 || move.targetRow < 0 || move.targetColumn > 7 || move.targetColumn < 0 || board[move.originRow][move.originColumn].getPiece() == null)
            return false;
        if (board[move.originRow][move.originColumn].getPiece().getColor() != turn)
            return false;
        return (move.originColumn != move.targetColumn || move.originRow != move.targetRow) && checker.checkIfCanMove();

    }
}
