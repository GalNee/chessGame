package Game;

public enum Result {
    WHITE("white won"),
    BLACK("black won"),
    DRAW("the game ended in a draw");
    final String message;

    Result(String message) {
        this.message = message;
    }
}
