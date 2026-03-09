package Pieces;
import Game.Board;

public class Pawn extends Piece {

    boolean first;
    int moves;

    public Pawn (int x, int y, Color color, Board tabuleiroatual){
        this.tabuleiro = tabuleiroatual;
        this.color = color;
        this.x = x;
        this.y = y;
        this.first = true;
        this.moves=0;
    }

    public void firstmove (){
        int pos = this.y;
        if (this.tabuleiro.board[this.x][this.y+2] == null){
        this.y = pos+2;
        this.first = false;
        }
        this.moves++;
    }

    public void move (){
        if (this.tabuleiro.board[this.x][this.y+1] == null){
            this.y++;
        }
        this.moves++;
    }

    public void takeLeft(){
        if (this.tabuleiro.getColor(this.x-1, this.y-1)!= this.color){
            take (this.x-1, this.y-1);
        }
        this.moves++;
    }
    
    public void takeRight(){
        if (this.tabuleiro.getColor(this.x+1, this.y+1)!= this.color){
            take (this.x+1, this.y+1);
        }
        this.moves++;
    }

    public void transform(){
        if (this.moves == 6){
            this.tabuleiro.board [this.x][this.y] = new Queen();
        }
    }
            
}        
