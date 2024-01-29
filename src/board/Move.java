package board;

public class Move {
    int originRow;
    int originColumn;

    public int getOriginRow() {
        return originRow;
    }

    public int getOriginColumn() {
        return originColumn;
    }

    int targetRow;
    int targetColumn;

    public Move(int originRow, int originColumn, int targetRow, int targetColumn) {
        this.originRow = originRow;
        this.originColumn = originColumn;
        this.targetRow = targetRow;
        this.targetColumn = targetColumn;
    }
}
