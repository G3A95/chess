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

 public Color getBoardColor(int x, int y) {
    if (this.board [x][y] == null){
        return null;
    }
        return this.board[x][y].getColor();
    }

    public static void main () {
        //Método que cria várias peças nos quadrados e define as pretas e brancas e faz a lógica do jogo
    }
}