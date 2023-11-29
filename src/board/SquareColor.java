package board;

public enum SquareColor {
    WHITE("\u001B[107m"),
    BLACK("\u001B[100m");

    final String value;

    SquareColor(String value) {
        this.value = value;
    }
}
