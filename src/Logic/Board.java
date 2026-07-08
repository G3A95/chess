package Logic;

import Pieces.*;

public class Board {

public Piece[][] board;
public King reiBranco;
public King reiPreto;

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

public void initialState (Board tabuleiro){
    int i =0;
    while (i<8){
        this.board[i][1] = new Pawn (i,1, Color.WHITE);
        this.board[i][6] = new Pawn(i, 6, Color.BLACK);
        i++;
    }

    //Rooks
    this.board [0][0] = new Rook(0,0, Color.WHITE);
    this.board [7][0] = new Rook(7,0, Color.WHITE);

    this.board [0][7] = new Rook(0,7, Color.BLACK);
    this.board [7][7] = new Rook(7,7, Color.BLACK);

    //Horseys
    this.board [1][0] = new Horsey(Color.WHITE,1,0);
    this.board [6][0] = new Horsey(Color.WHITE, 6,0);

    this.board [1][7] = new Horsey(Color.BLACK, 1,7);
    this.board [6][7] = new Horsey(Color.BLACK, 6,7);

    //Bishops
    this.board [2][0] = new Bishop(Color.WHITE, 2, 0);
    this.board [5][0] = new Bishop(Color.WHITE, 5, 0);

    this.board [2][7] = new Bishop(Color.BLACK, 2, 7);
    this.board [5][7] = new Bishop(Color.BLACK, 5, 7);

    //Queens
    this.board [4][0] = new Queen(Color.WHITE, 4, 0);
    this.board [4][7] = new Queen(Color.BLACK, 4, 7);

    //Kings
    // 1. Crias o objeto na memória e guardas na tua referência dedicada
    this.reiBranco = new King(Color.WHITE, 3, 0);

    // 2. Colocas ESSE MESMO objeto na tua matriz
    this.board[3][0] = this.reiBranco;

    this.reiPreto = new King (Color.BLACK, 3, 7);
    this.board [3][7] = this.reiPreto;

}

public Boolean xeque (){
    
}

public Boolean xequeMate (){

}

    public static void main () {
       Board tabuleiro = new Board ();
       initialState (tabuleiro);
       Boolean whiteTurn = true;

       while (!xequeMate()){
        if (whiteTurn){

            whiteTurn = false;
        }
       }
       
    }
}