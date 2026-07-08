package Pieces;

import Logic.Colisions;

public class Queen extends Piece {
    public Queen (Color color, int x, int y){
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

    public void moveLeft (int mvx){
        int left = Colisions.leftcolision (tabuleiro, this.x, this.y);

        if (mvx >=left){
            this.x= mvx;
        }

    }

    public void moveRight (int mvx){
    int right = Colisions.rightcolision(tabuleiro, this.x, this.y);

        if(mvx <= right){
            this.x = mvx;
        }
    }

    public void moveUp (int mvy){
    int up = Colisions.upcolision(tabuleiro, this.x, this.y);

        if(mvy <= up){
            this.y = mvy;
        }
    }

 public void moveDown (int mvy){
    int down = Colisions.downcolision(tabuleiro, this.x, this.y); 

        if(mvy <= down){
            this.y = mvy;
        }
    }
}
