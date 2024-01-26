package board;

public class Move {
    int originRow;
    int originColumn;
    int targetRow;
    int targetColumn;
    boolean isPassantMove = false;

    public boolean isPassantMove() {
        return isPassantMove;
    }

    public void setPassantMove(boolean passantMove) {
        isPassantMove = passantMove;
    }

    public Move(int originRow, int originColumn, int targetRow, int targetColumn) {
        this.originRow = originRow;
        this.originColumn = originColumn;
        this.targetRow = targetRow;
        this.targetColumn = targetColumn;
    }

    @Override
    public String toString() {
        return "Move{" +
                "originRow=" + originRow +
                ", originColumn=" + originColumn +
                ", targetRow=" + targetRow +
                ", targetColumn=" + targetColumn +
                '}';
    }
}
