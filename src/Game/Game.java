package Game;

import board.Board;
import board.Move;

import java.util.Objects;
import java.util.Scanner;
public class Game {
    public static Game shared = new Game();
    private Game(){}

    public void setGameIsOn(boolean gameIsOn) {
        this.gameIsOn = gameIsOn;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    Scanner reader = new Scanner(System.in);
    boolean gameIsOn = true;
    Result result;

    public boolean isGameIsOn() {
        return gameIsOn;
    }

    public void playGame() {
        Board.shared.setStartPosition();
        Board.shared.printBoard();
        while (gameIsOn) {
            System.out.print("\nenter your move: ");
            String move = reader.next();
            System.out.println("\n\n\n");
            if (Objects.equals(move, "0-0")) Board.shared.shortCastle();
            else if (Objects.equals(move, "0-0-0")) Board.shared.longCastle();
            else {
                Move convertedMove = convert(move);
                Board.shared.move(convertedMove);
            }
        }
        System.out.println("\n\n" + result.message);

    }


    private Move convert(String move) {
        char[] splitMove = move.toCharArray();
        return new Move((int) (splitMove[1]) - 49, (int) (splitMove[0]) - 97, (int) (splitMove[3]) - 49, (int) (splitMove[2]) - 97);
    }
}
