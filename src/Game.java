import board.Board;
import board.Move;

import java.util.Scanner;

public class Game {
    Scanner reader = new Scanner(System.in);
    boolean gameIsOn = true;
    private final Board board = new Board();



    public void playGame() {
        board.setStartPosition();
        board.printBoard();
        while (gameIsOn) {
            System.out.print("\nenter your move: ");
            String move = reader.next();
            System.out.println("\n\n\n");
            Move convertedMove = convert(move);
            board.move(convertedMove);

            }

        }


    private Move convert(String move) {
        char[] splitMove = move.toCharArray();
        return new Move((int) (splitMove[1]) - 49, (int) (splitMove[0]) - 97, (int) (splitMove[3]) - 49, (int) (splitMove[2]) - 97);
    }
}
