package Pieces;

public class Horsey extends Piece {

    public Horsey (Color color, int x, int y){
        super (color, x, y);
    }

    public void moveUpRight (){
        if (tabuleiro.getBoardColor(x, y) != getColor() && x<=7 && x>=0 && y<=7 && y>=0){
            this.x = x+1;
            this.y = y+2;
        }
    }

    public void moveUpLeft (){
        if (tabuleiro.getBoardColor(x, y) != getColor() && x<=7 && x>=0 && y<=7 && y>=0){
            this.x = x-1;
            this.y = y+2;
        }
    }

    public void moveDownRight (){
        if (tabuleiro.getBoardColor(x, y) != getColor() && x<=7 && x>=0 && y<=7 && y>=0){
            this.x = x+1;
            this.y = y-2;
        }
    }

    public void moveDownLeft (){
        if (tabuleiro.getBoardColor(x, y) != getColor() && x<=7 && x>=0 && y<=7 && y>=0){
            this.x = x-1;
            this.y = y-2;
        }
    }
}
