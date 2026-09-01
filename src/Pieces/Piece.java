package Pieces;

import Logic.Board;;

public abstract class Piece {
    protected int x;
    protected int y;
    private final Color color;

    protected Board tabuleiro;

    public Piece (Color color, int x, int y){
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public int getX(){
        return this.x;
    }

    public int getY(){
        return this.y;
    }

    public Color getColor(){
        return this.color;
    }
 
}
