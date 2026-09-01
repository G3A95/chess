package Logic;

import java.util.ArrayList;
import java.util.List;

import Pieces.*;

public class Board {

public Piece[][] board;
public King reiBranco;
public King reiPreto;
List<Posicao> posicoes = new ArrayList<>();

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

public List<int[]> getCheckers(Color corDoRei) {
    List<int[]> pecasAtacantes = new ArrayList<>();
    
    // 1. Descobrir qual dos teus "ponteiros VIP" vais usar
    King reiAlvo;
    if (corDoRei == Color.WHITE) {
        reiAlvo = this.reiBranco;
    } else {
        reiAlvo = this.reiPreto;
    }

    // A partir daqui, usas o "reiAlvo" para disparar os radares!
    int xDoRei = reiAlvo.getX();
    int yDoRei = reiAlvo.getY();

    // ==========================================
    // 1. RADARES DIAGONAIS (Devolvem X e Y)
    // Ameaças: Bispos (Bishop) e Rainhas (Queen)
    // ==========================================
    int[] rightUp = Colisions.rightupcolision(this, xDoRei, yDoRei);
    int[] rightDown = Colisions.rightdowncolision(this, xDoRei, yDoRei);
    int[] leftUp = Colisions.leftupcolision(this, xDoRei, yDoRei);
    int[] leftDown = Colisions.leftdowncolision(this, xDoRei, yDoRei);

    // ==========================================
    // 2. RADARES RETOS (Devolvem apenas 1 eixo)
    // Ameaças: Torres (Rook) e Rainhas (Queen)
    // ==========================================
    // Como o X fica igual (xDoRei), o método devolve apenas o Y da colisão
    int upY = Colisions.upcolision(this, xDoRei, yDoRei);
    int downY = Colisions.downcolision(this, xDoRei, yDoRei);

    // Como o Y fica igual (yDoRei), o método devolve apenas o X da colisão
    int leftX = Colisions.leftcolision(this, xDoRei, yDoRei);
    int rightX = Colisions.rightcolision(this, xDoRei, yDoRei);

    // ==========================================
    // 3. RADARES EM "L" (Saltos Diretos)
    // Ameaças: Cavalos (Horsey)
    // ==========================================
    // O Cavalo não usa a classe Colisions porque salta.
    int[] horse1 = {xDoRei + 1, yDoRei - 2}; 
    int[] horse2 = {xDoRei + 2, yDoRei - 1}; 
    int[] horse3 = {xDoRei + 2, yDoRei + 1}; 
    int[] horse4 = {xDoRei + 1, yDoRei + 2}; 
    int[] horse5 = {xDoRei - 1, yDoRei + 2}; 
    int[] horse6 = {xDoRei - 2, yDoRei + 1}; 
    int[] horse7 = {xDoRei - 2, yDoRei - 1}; 
    int[] horse8 = {xDoRei - 1, yDoRei - 2}; 

    //NOTA: Os radares funcionam neste caso pois se tiver uma peça vazia nas colisões significa que detetou uma peça de um aliado e devolve a casa nates da peça do aliado

    return pecasAtacantes;
}
    // 4. Disparar radares em 'L' (procurar Cavalos)
    // 5. Se o radar bater num inimigo certo, fazer: pecasAtacantes.add(new int[]{xEnimigo, yEnimigo});



public void initialState (){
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
}