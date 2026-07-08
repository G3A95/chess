package Game;

import Pieces.*;

public class Board {

public Piece[][] board;

public Board (){
    this.board = new Piece [8] [8];
}

public Piece getPiece (int x, int y) {
    return board [x][y];
}

public Color getBoardColor(int x, int y) {
    if (this.board [x][y] == null){
        return null;
    }
        return this.board[x][y].getColor();
    }

public static void initialState (Board tabuleiro){
    int i =0;
    while (i<8){
        tabuleiro.board[i][1] = new Pawn (i,0, Color.WHITE);
        tabuleiro.board[i][6] = new Pawn(i, 6, Color.BLACK);
        i++;
    }

    //Rooks
    tabuleiro.board [0][0] = new Rook(0,0, Color.WHITE);
    tabuleiro.board [7][0] = new Rook(7,0, Color.WHITE);

    tabuleiro.board [0][7] = new Rook(0,7, Color.BLACK);
    tabuleiro.board [7][7] = new Rook(7,7, Color.BLACK);

    //Horseys
    tabuleiro.board [1][0] = new Horsey(Color.WHITE,1,0);
    tabuleiro.board [6][0] = new Horsey(Color.WHITE, 6,0);

    tabuleiro.board [1][7] = new Horsey(Color.BLACK, 1,7);
    tabuleiro.board [6][7] = new Horsey(Color.BLACK, 6,7);

    //Bishops
    tabuleiro.board [2][0] = new Bishop(Color.WHITE, 2, 0);
    tabuleiro.board [5][0] = new Bishop(Color.WHITE, 5, 0);

    tabuleiro.board [2][7] = new Bishop(Color.BLACK, 2, 7);
    tabuleiro.board [5][7] = new Bishop(Color.BLACK, 5, 7);

    //Queens
    tabuleiro.board [4][0] = new Queen(Color.WHITE, 4, 0);
    tabuleiro.board [4][7] = new Queen(Color.BLACK, 4, 7);

    //Kings
    tabuleiro.board [3][0] = new King(Color.WHITE, 3, 0);
    tabuleiro.board [3][7] = new King(Color.BLACK, 3, 7);

}

public Boolean xequeMate (){
    
}

    public static void main () {
       Board tabuleiro = new Board ();
       initialState (tabuleiro);

       while (!xequeMate()){

       }
       
    }
}