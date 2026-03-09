package Pieces;

import Game.Board;;

public abstract class Piece {
    int x;
    int y;
    Color color;

    protected Board tabuleiro;

    public Color getcolor(){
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
