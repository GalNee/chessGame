package Game;

import board.Board;
import board.Move;

import java.util.Objects;
import java.util.Scanner;

public class Game {
    public static Game shared = new Game();

    private Game() {
    }
    Scanner reader = new Scanner(System.in);
    boolean gameIsOn = true;
    Result result;

    public void setGameIsOn(boolean gameIsOn) {
        this.gameIsOn = gameIsOn;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    public boolean isGameIsOn() {
        return gameIsOn;
    }

    public void playGame() {
        Convertor convertor = new Convertor();
        Board.shared.setStartPosition();
        Board.shared.printBoard();
        while (gameIsOn) {
            System.out.print("\nEnter your move: ");
            String move = reader.next();
            System.out.println("\n\n\n");
            try {
                Move convertedMove = convertor.convert(move);
                Board.shared.move(convertedMove);
            } catch (Exception e) {
                if (Objects.equals(move, "0-0")) Board.shared.shortCastle();
                else if (Objects.equals(move, "0-0-0")) Board.shared.longCastle();
                else System.out.println("That's not a valid move, try again");
            }
        }
        System.out.println("\n\n" + result.message);
    }
}
