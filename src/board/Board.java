package board;

import Pieces.*;

public class Board {

    Square[][] board = new Square[8][8];

    public void printBoard() {
        for (int i = 7; i > -1; i--) {
            System.out.print(i + 1 + " ");
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == null)
                    System.out.print("  ");
                else
                    System.out.print(board[i][j]);
            }
            System.out.println(" ");
        }
        System.out.println("   A  B   C   D  E   F   G   H ");
    }

    public void setStartPosition() {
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

    public void move(int[] move) {
        Piece movedPiece = board[move[1] - 1][move[0] - 1].getPiece();
        board[move[1] - 1][move[0] - 1].setPiece(null);
        board[move[3] - 1][move[2] - 1].setPiece(movedPiece);
    }

    public boolean validMove(int[] move) {
        for (int i = 0; i < 4; i++) {
            if (move[i] > 8 || move[i] < 1)
                return false;


        }
        return (move[0] != move[2] || move[1] != move[3]) && board[move[1] - 1][move[0] - 1].getPiece() != null;

    }

}
