package Game;
import Pieces.Pieces;

public class Logic{
    

    public static void take (int x, int y, Pieces taker){
        Board.board [x][y] = taker;
        int [] posição = taker.position();
        Board.board [posição[0]][posição[1]]= null;
    }

    public static 
}