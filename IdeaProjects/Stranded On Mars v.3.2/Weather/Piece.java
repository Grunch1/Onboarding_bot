package core;

public class Piece {
    protected String color;
    public Piece(){
        this.color = "WHITE";
    }

    public Piece(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }
    public Position[] allDestinations(Chess chess, Position p){ return null}

}
