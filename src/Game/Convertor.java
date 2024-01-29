package Game;

import board.Move;

public class Convertor {
    public Move convert(String move) {
        char[] splitMove = move.toCharArray();
        return new Move((int) (splitMove[1]) - 49, (int) (splitMove[0]) - 97, (int) (splitMove[3]) - 49, (int) (splitMove[2]) - 97);
    }
}
