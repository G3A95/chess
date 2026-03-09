package Pieces;
import Game.Board;

public class Pawn extends Piece {

    /*
    Para a direita: x+1
    Para a esquerda: x-1
    Para cima: y-1
    Para baixo: y+1
     */


    boolean first;

    public Pawn (int x, int y, Color color, Board tabuleiroatual){
        this.tabuleiro = tabuleiroatual;
        this.color = color;
        this.x = x;
        this.y = y;
        this.first = true;
    }

    public void firstmove (){
        int pos = this.y;
        if (this.tabuleiro.board[this.x][this.y+2] == null){
        this.y = pos+2;
        this.first = false;
        }
    }

    public void move (){
        if (this.tabuleiro.board[this.x][this.y+1] == null){
            this.y++;
        }
    }

    public void takeLeft(){
        if (this.tabuleiro.getColor(this.x-1, this.y-1)!= this.color){
            take (this.x-1, this.y-1);
        }
    }
    
    public void takeRight(){
            if (this.tabuleiro.getColor(this.x+1, this.y+1)!= this.color){
                take (this.x+1, this.y+1);
        }
    }
            
}        
