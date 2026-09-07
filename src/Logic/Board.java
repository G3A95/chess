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

    if (enemyDetector(rightUp, corDoRei, "DIAGONAL")){
        pecasAtacantes.add (rightUp);
    }

    if (enemyDetector(rightDown, corDoRei, "DIAGONAL")){
        pecasAtacantes.add (rightDown);
    }

    if (enemyDetector(leftUp, corDoRei, "DIAGONAL")){
        pecasAtacantes.add (leftUp);
    }

    if (enemyDetector(leftDown, corDoRei, "DIAGONAL")){
        pecasAtacantes.add (leftDown);
    }

    // ==========================================
    // RADARES RETOS (Torres e Rainhas)
    // ==========================================
    // UP (Cima): O X é o mesmo, o Y muda
    int upY = Colisions.upcolision(this, xDoRei, yDoRei);
    int[] coordUp = new int[]{xDoRei, upY};
    if (enemyDetector(coordUp, corDoRei, "RETO")) pecasAtacantes.add(coordUp);

    // DOWN (Baixo): O X é o mesmo, o Y muda
    int downY = Colisions.downcolision(this, xDoRei, yDoRei);
    int[] coordDown = new int[]{xDoRei, downY};
    if (enemyDetector(coordDown, corDoRei, "RETO")) pecasAtacantes.add(coordDown);

    // LEFT (Esquerda): O Y é o mesmo, o X muda
    int leftX = Colisions.leftcolision(this, xDoRei, yDoRei);
    int[] coordLeft = new int[]{leftX, yDoRei};
    if (enemyDetector(coordLeft, corDoRei, "RETO")) pecasAtacantes.add(coordLeft);

    // RIGHT (Direita): O Y é o mesmo, o X muda
    int rightX = Colisions.rightcolision(this, xDoRei, yDoRei);
    int[] coordRight = new int[]{rightX, yDoRei};
    if (enemyDetector(coordRight, corDoRei, "RETO")) pecasAtacantes.add(coordRight);

    // ==========================================
    // RADARES EM L (Cavalos)
    // ==========================================
    int[] horse1 = new int[]{xDoRei + 1, yDoRei - 2}; 
    if (enemyDetector(horse1, corDoRei, "CAVALO")) pecasAtacantes.add(horse1);

    int[] horse2 = new int[]{xDoRei + 2, yDoRei - 1}; 
    if (enemyDetector(horse2, corDoRei, "CAVALO")) pecasAtacantes.add(horse2);
    
    int[] horse3 = new int[]{xDoRei + 2, yDoRei + 1}; 
    if (enemyDetector(horse3, corDoRei, "CAVALO")) pecasAtacantes.add(horse3);
    
    int[] horse4 = new int[]{xDoRei + 1, yDoRei + 2}; 
    if (enemyDetector(horse4, corDoRei, "CAVALO")) pecasAtacantes.add(horse4);
    
    int[] horse5 = new int[]{xDoRei - 1, yDoRei + 2}; 
    if (enemyDetector(horse5, corDoRei, "CAVALO")) pecasAtacantes.add(horse5);
    
    int[] horse6 = new int[]{xDoRei - 2, yDoRei + 1}; 
    if (enemyDetector(horse6, corDoRei, "CAVALO")) pecasAtacantes.add(horse6);
    
    int[] horse7 = new int[]{xDoRei - 2, yDoRei - 1}; 
    if (enemyDetector(horse7, corDoRei, "CAVALO")) pecasAtacantes.add(horse7);
    
    int[] horse8 = new int[]{xDoRei - 1, yDoRei - 2}; 
    if (enemyDetector(horse8, corDoRei, "CAVALO")) pecasAtacantes.add(horse8);


    //Radares peão

    if (corDoRei == Color.WHITE){
    int[] peao1 = new int[] {xDoRei - 1, yDoRei + 1};
    if (enemyDetector(peao1, corDoRei, "PEAO")) pecasAtacantes.add (peao1);
    
    int[] peao2 = new int[] {xDoRei + 1, yDoRei + 1};
    if (enemyDetector(peao2, corDoRei, "PEAO")) pecasAtacantes.add (peao2);
    }

    if (corDoRei == Color.BLACK){
    int[] peao3 = new int[] {xDoRei - 1, yDoRei - 1};
    if (enemyDetector(peao3, corDoRei, "PEAO")) pecasAtacantes.add (peao3);
    
    int[] peao4 = new int[] {xDoRei + 1, yDoRei - 1};
    if (enemyDetector(peao4, corDoRei, "PEAO")) pecasAtacantes.add (peao4);
    }

       // ==========================================
    // RADARES DO REI (Ameaça Adjacente)
    // ==========================================
    int[][] casasRei = {
        {xDoRei - 1, yDoRei - 1}, {xDoRei, yDoRei - 1}, {xDoRei + 1, yDoRei - 1},
        {xDoRei - 1, yDoRei},                           {xDoRei + 1, yDoRei},
        {xDoRei - 1, yDoRei + 1}, {xDoRei, yDoRei + 1}, {xDoRei + 1, yDoRei + 1}
    };

    for (int[] casa : casasRei) {
        if (enemyDetector(casa, corDoRei, "REI")) {
            pecasAtacantes.add(casa);
        }
    }

    return pecasAtacantes;
}

    //Deteta a cor da peça e verifica se é inimgia do rei ou não de acordo com o resultado das colisions
    public boolean enemyDetector (int [] coords, Color kingColor, String tipoDeRadar){
        if (coords[0] <0 || coords[0] >7 || coords[1] >7 || coords[1]<0){
            return false;
        }
        Piece pecaEncontrada = getPiece(coords[0], coords[1]);
    
    if (pecaEncontrada != null && pecaEncontrada.getColor() != kingColor) {
        
    if (tipoDeRadar.equals("DIAGONAL")) {
        // Na diagonal, só temos medo de Bispos e Rainhas
        return (pecaEncontrada instanceof Bishop) || (pecaEncontrada instanceof Queen);
    }
    
    if (tipoDeRadar.equals("RETO")) {
       return (pecaEncontrada instanceof Rook) || (pecaEncontrada instanceof Queen);
    }
    
    if (tipoDeRadar.equals("CAVALO")) {
        return (pecaEncontrada instanceof Horsey);
    }

    if (tipoDeRadar.equals("PEAO")) {
        return (pecaEncontrada instanceof Pawn);
    }

    if (tipoDeRadar.equals("REI")) {
        return (pecaEncontrada instanceof King);
    }

    }

    return false; // Se não for nenhuma destas ameaças
}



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