package core;

public class Rook extends Piece{
    boolean moved = false;

    public Rook(boolean moved) {
        this.moved = moved;
    }
    public Rook() {
        this.moved = true;
    }

    public boolean isMoved() {
        return moved;
    }

    public void setMoved(boolean moved) {
        this.moved = moved;
    }
}
