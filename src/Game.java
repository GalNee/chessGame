import board.Board;

import java.util.Scanner;

public class Game {
    Scanner reader = new Scanner(System.in);
    boolean gameIsOn = true;
    Board board = new Board();

    public void playGame() {
        board.setStartPosition();
        board.printBoard();
        while (gameIsOn) {
            System.out.print("enter your move: ");
            String move = reader.next();
            System.out.println("\n\n\n");
            int[] convertedMove = convert(move);
            if (board.validMove(convertedMove)) {
                board.move(convertedMove);
                board.printBoard();
            }
            else {
                System.out.println("thats not a valid move, try again");
            }

        }
    }

    int[] convert(String move) {
        char[] splitmove = move.toCharArray();
        int conv;
        int[] convertedMove = new int[4];
        for (int i = 0; i < 4; i++) {
            if (i % 2 == 0)
                conv = (int) (splitmove[i]) - 96;
            else
                conv = (int) (splitmove[i]) - 48;

            convertedMove[i] = conv;
        }
        return convertedMove;

    }
}
