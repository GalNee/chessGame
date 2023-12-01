package board;

public enum SquareColor {
    WHITE("\u001b[48;5;231m"),
    BLACK("\u001B[40m");

    final String value;

    SquareColor(String value) {
        this.value = value;
    }
}
