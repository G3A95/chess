package Pieces;

public class King extends Piece {

    public King(Color color, int x, int y) {
        super(color, x, y);
    }
    
    
    public void moveUp (){
        if (this.y <= 6 && this.y>=0 && tabuleiro.getBoardColor(this.x, this.y+1) != getColor()){
            this.y ++;
        }
    }

    public void moveDown (){
        if (this.y <= 7 && this.y>=1 && tabuleiro.getBoardColor(this.x, this.y+1) != getColor()){
            this.y --;
        }
    }

    public void moveLeft (){
        if (this.x <= 7 && this.x>=1 && tabuleiro.getBoardColor(this.x, this.y+1) != getColor()){
            this.x --;
        }
    }

    public void moveRight (){
        if (this.x <= 6 && this.x>=0 && tabuleiro.getBoardColor(this.x, this.y+1) != getColor()){
            this.x ++;
        }
    }

    public void moveUpRight (){
        if (this.x <= 6 && this.y<=6 && tabuleiro.getBoardColor(this.x, this.y+1) != getColor()){
            this.y ++;
            this.x ++;
        }
    }

    public void moveUpLeft (){
        if (this.x >= 1 && this.y<=6 && tabuleiro.getBoardColor(this.x, this.y+1) != getColor()){
            this.y ++;
            this.x --;
        }
    }

     public void moveDownRight (){
        if (this.x <= 6 && this.y>=1 && tabuleiro.getBoardColor(this.x, this.y+1) != getColor()){
            this.y --;
            this.x ++;
        }
    }

    public void moveDownLeft (){
        if (this.x >= 1  && this.y>=1 && tabuleiro.getBoardColor(this.x, this.y+1) != getColor()){
            this.y --;
            this.x --;
        }
    }

    
}
