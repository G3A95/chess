package Pieces;
import Game.Board;

public class Pawn extends Piece {

    private boolean first;
    private int direcao;

    public Pawn (int x, int y, Color color){
        
        super (color, x, y);
        this.first = true;
        if (getColor().equals(Color.WHITE)){
            this.direcao = 1;
        } else {
            this.direcao = -1;
        }
    }

    public void firstmove (){
        int pos = this.y;
        if (this.tabuleiro.board[this.x][this.y+(2*direcao)] == null && this.tabuleiro.board[this.x][this.y+(direcao)] == null && first){
        this.y = pos+(2*direcao);
        this.first = false;
        }
    }

    public void move (){
        if (this.tabuleiro.board[this.x][this.y+direcao] == null){
            this.y += direcao;
        }
    }

    public void takeLeft(){
        if (this.tabuleiro.getBoardColor(this.x-direcao, this.y+direcao)!= getColor() && this.tabuleiro.getBoardColor(this.x+=direcao, this.y+=direcao)!= null){
            take (this.x-=direcao, this.y+=direcao);
        }
    }
    
    public void takeRight(){
        if (this.tabuleiro.getBoardColor(this.x+direcao, this.y+direcao)!= getColor() && this.tabuleiro.getBoardColor(this.x+=direcao, this.y+=direcao)!= null){
            take (this.x+=direcao, this.y+=direcao);
        }
    }

    public void transform(){
        if ((getColor().equals(Color.WHITE) && this.y == 7) || (getColor().equals(Color.BLACK) && this.y == 0)){
            this.tabuleiro.board [this.x][this.y] = new Queen();
        }
    }
            
}        
