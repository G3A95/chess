package Pieces;
import Game.Board;

public class Pawn extends Piece {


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
            
        }
    
        public void takeRight(){
            if (Board.board[this.x+1][this.y+1].getColor()!= this.color){
                
            }
        }
            //Posso definir classe dentro de classe para ter tudo a contar como peças ou como faço a definir o board?
    }        
}