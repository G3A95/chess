package Logic;
import java.util.ArrayList;
import java.util.List;

import Board;

public class Game {

public List<Posicao> peçasQueDãoXeque() {
    List<Posicao> posicoes = new ArrayList<>();

    // Se detetares um xeque:
    posicoes.add(new Posicao(x, y));

    return posicoes;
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
