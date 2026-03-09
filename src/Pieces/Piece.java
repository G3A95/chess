package Pieces;

public abstract class Piece {
    int x;
    int y;
    Color color;

    public Color getcolor(){
        return this.color;
    }

    private int[] getposition(){
        int[] pos = new int [2];
        pos[0] = this.x;
        pos[1] = this.y;
        return pos;
    }
}
