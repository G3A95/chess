package Logic;
import java.util.ArrayList;
import java.util.List;

import Pieces.Color;


public class Game {
public int turn;


public int getTurn() {
    return this.turn;
}

public Boolean xequeMate (){

}

     public static void main () {
       Board tabuleiro = new Board ();
       tabuleiro.initialState ();
       Boolean whiteTurn = true;

       while (!xequeMate()){
        if (whiteTurn){

            whiteTurn = false;
        }
       }
       
    }
    
}
