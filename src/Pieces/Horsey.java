package Pieces;

public class Horsey extends Piece {

    public Horsey (Color color, int x, int y){
        super (color, x, y);
    }

    public void moveUpRight (){
        int novoX = this.x + 1;
        int novoY = this.y + 2;
        
        if (novoX >= 0 && novoX <= 7 && novoY >= 0 && novoY <= 7 && tabuleiro.getBoardColor(novoX, novoY) != getColor()){
            this.x = novoX;
            this.y = novoY;
        }
    }

    public void moveUpLeft (){
        int novoX = this.x - 1;
        int novoY = this.y + 2;
        
        if (novoX >= 0 && novoX <= 7 && novoY >= 0 && novoY <= 7 && tabuleiro.getBoardColor(novoX, novoY) != getColor()){
            this.x = novoX;
            this.y = novoY;
        }
    }

    public void moveDownRight (){
        int novoX = this.x + 1;
        int novoY = this.y - 2;
        
        if (novoX >= 0 && novoX <= 7 && novoY >= 0 && novoY <= 7 && tabuleiro.getBoardColor(novoX, novoY) != getColor()){
            this.x = novoX;
            this.y = novoY;
        }
    }

    public void moveDownLeft (){
        int novoX = this.x - 1;
        int novoY = this.y - 2;
        
        if (novoX >= 0 && novoX <= 7 && novoY >= 0 && novoY <= 7 && tabuleiro.getBoardColor(novoX, novoY) != getColor()){
            this.x = novoX;
            this.y = novoY;
        }
    }

    public void moveRightUp (){
        int novoX = this.x + 2;
        int novoY = this.y + 1;
        
        if (novoX >= 0 && novoX <= 7 && novoY >= 0 && novoY <= 7 && tabuleiro.getBoardColor(novoX, novoY) != getColor()){
            this.x = novoX;
            this.y = novoY;
        }
    }

    public void moveRightDown (){
        int novoX = this.x + 2;
        int novoY = this.y - 1;
        
        if (novoX >= 0 && novoX <= 7 && novoY >= 0 && novoY <= 7 && tabuleiro.getBoardColor(novoX, novoY) != getColor()){
            this.x = novoX;
            this.y = novoY;
        }
    }

    public void moveLeftUp (){
        int novoX = this.x - 2;
        int novoY = this.y + 1;
        
        if (novoX >= 0 && novoX <= 7 && novoY >= 0 && novoY <= 7 && tabuleiro.getBoardColor(novoX, novoY) != getColor()){
            this.x = novoX;
            this.y = novoY;
        }
    }

    public void moveLeftDown (){
        int novoX = this.x - 2;
        int novoY = this.y - 1;
        
        if (novoX >= 0 && novoX <= 7 && novoY >= 0 && novoY <= 7 && tabuleiro.getBoardColor(novoX, novoY) != getColor()){
            this.x = novoX;
            this.y = novoY;
        }
    }
}