package Pieces;
import Logic.Colisions;

public class Bishop extends Piece {
    public Bishop (Color color, int x, int y){
        super (color, x, y);
    }

    public void moveUpRight (int x, int y){
        int [] colisao = Colisions.rightupcolision(tabuleiro, x, y);

        if (x<colisao[0] && y > colisao[1]){
            this.x = x;
            this.y = y;
        }
    }

    public void moveUpLeft (int x, int y){
        int [] colisao = Colisions.rightupcolision(tabuleiro, x, y);

        if (x>colisao[0] && y > colisao[1]){
            this.x = x;
            this.y = y;
        }
    }

    public void moveDownLeft (int x, int y){
        int [] colisao = Colisions.rightupcolision(tabuleiro, x, y);

        if (x>colisao[0] && y < colisao[1]){
            this.x = x;
            this.y = y;
        }
    }

        public void moveDownRight (int x, int y){
        int [] colisao = Colisions.rightupcolision(tabuleiro, x, y);

        if (x < colisao[0] && y < colisao[1]){
            this.x = x;
            this.y = y;
        }
    }
}
