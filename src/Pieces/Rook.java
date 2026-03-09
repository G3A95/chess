package Pieces;

import Game.Board;
import Game.Colisions;

public class Rook extends Piece {
        /*
    Para a direita: x+1
    Para a esquerda: x-1
    Para cima: y-1
    Para baixo: y+1
     */

    public Rook (int x, int y, Color color, Board tabuleiroatual){
        this.tabuleiro = tabuleiroatual;
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public void move (int x, int y){
        int maxleft = Colisions.leftcolision (tabuleiro, this.x, this.y);
        int maxright = Colisions.rightcolision(tabuleiro, this.x, this.y);
        int maxup = Colisions.upcolision()

    }

    
}