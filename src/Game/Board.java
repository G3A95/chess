package Game;

import Pieces.Piece;

import Pieces.Color;

public class Board {

public Piece[][] board;

public Board (Piece [][] board){
    this.board = board;
}

public Piece getPiece (int x, int y) {
    return board [x][y];
}

 public Color getColor(int x, int y) {
        return this.board[x][y].getcolor();
    }

    public static void Pieces () {
        //Método que cria várias peças nos quadrados e define as pretas e brancas
    }
}