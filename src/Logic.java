public class Logic{
    public static void move (int x, int y, Pieces piece){
        piece.x = x;
        piece.y = y;
    }

    public static void take (int x, int y, Pieces taker){
        Board.board [x][y] = taker;
        int [] posição = taker.position();
        Board.board [posição[0]][posição[1]]= null;
    }

    public static 
}