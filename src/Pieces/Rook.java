package Pieces;

import Game.Board;
import Game.Colisions;

public class Rook extends Piece {

    public Rook (int x, int y, Color color, Board tabuleiroatual){
        super (color, x, y);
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