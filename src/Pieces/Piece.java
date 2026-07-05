package Pieces;

import Game.Board;;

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

    public Color getColor(){
        return this.color;
    }

    private int[] getposition(){
        int[] pos = new int [2];
        pos[0] = this.x;
        pos[1] = this.y;
        return pos;
    }

    //Guarda a posição antiga para a meter a null e mete a nova posição no sítio onde a peça original foi "comida"
      public void take (int x, int y){
        int antigox= this.x;
        int antigoy= this.y;

        this.x= x;
        this.y= y;

        this.tabuleiro.board [antigox][antigoy]= null;
    }
}
