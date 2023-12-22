package Pieces;

public enum PieceColor {
    WHITE("\u001B[94m"),
    BLACK("\u001b[38;5;160m"),
    WHITESQUARE("\u001B[38;5;231m"),
    BLACKSQUARE("\u001B[30m");

    final String value;
    PieceColor(String value) {
        this.value = value;
    }
    @Override
    public String toString() {
        return this.value;
    }
}
