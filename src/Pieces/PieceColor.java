package Pieces;

public enum PieceColor {
    WHITE("\u001B[94m", 0),
    BLACK("\u001b[38;5;160m", 1),
    WHITESQUARE("\u001B[38;5;231m" , 3),
    BLACKSQUARE("\u001B[30m", 4);

    final String string;
    final int value;

    public int getValue() {
        return value;
    }

    PieceColor(String string, int value) {
        this.string = string;
        this.value = value;
    }
    @Override
    public String toString() {
        return this.string;
    }
}
