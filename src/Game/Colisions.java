package Game;
public class Colisions {
//Retorna o quadrado para que a peça se pode mover, caso seja da mesma cor retorna o quadrado antes, caso seja de cor contrária
/*retorna o quadrado em que a peça pode comer a outra */

    public static int rightcolision (Board Tabuleiro, int row, int position) {
        int square=7;
        for (int i = position+1; i<8; i++){
            if (Tabuleiro.board [row][i] != null) {
                square= i;
                break;
            }
        }

        if(Tabuleiro.board[row][square] != null){
        if (Tabuleiro.getColor(row,square) == Tabuleiro.getColor(row, square)){
            return square-1;
        } else{
            return square;
        }
        }
        return square;
    }

    public static int leftcolision (Board Tabuleiro, int row, int position){
        int square=0;
        for (int i = position-1; i>=0; i--){
            if (Tabuleiro.board [row][i] != null) {
                square= i;
                break;
            }
        }
         //Comparar as cores do que se etsá a mexer com o que está a colidir para dar return do quadrado certo ou seja o pretendido (caso coma) ou o antes desse 
        if(Tabuleiro.board[row][square] != null){
        if (Tabuleiro.getColor(row, square) == Tabuleiro.getColor(row, position)){
            return square+1;
        } else{
            return square;
        }
    }
        return square;
    }

    public static int upcolision (Board Tabuleiro, int column, int position) {
        int square =0;
        for (int i=position; i<8; i++){
            if(Tabuleiro.board[i][column] != null) {
                square = i;
                break;
            }
        }

        if (Tabuleiro.board[square][column]!=null){
        if(Tabuleiro.getColor(square, column) == Tabuleiro.getColor(position, column)){
            return square-1;
        } else{
            return square;
        }
        }
    return square;
    }


    public static int downcolision (Board Tabuleiro, int column, int position){
        int square =7;
        for (int i=position; i>=0; i--){
            if(Tabuleiro.board[i][column] != null) {
                square = i;
                break;
            }
        }

        if (Tabuleiro.board[square][column]!=null){
        if(Tabuleiro.getColor(square, column) == Tabuleiro.getColor(position, column)){
            return square+1;
        } else{
            return square;
        }
    }
    return square;
    }


     //fazer recursiva indo aumentando e depois identificar e guardar o quadrado certo
    public static int[] leftupcolision (Board Tabuleiro, int x, int y){
        int [] square = new int [2];
        square[0]= 0;
        square[1]= 0;
        while (x>=0 && y>=0){
        if(Tabuleiro.board[x][y]!= null){
            square [0]= x;
            square [1]= y;
            break;  //dúvida: este break faz saltar o else também?
        } else{
            leftupcolision(Tabuleiro, x-1, y-1);
        }
    }
    return square;
}

    public static int[] leftdowncolision (Board Tabuleiro, int x, int y){
        int [] square = new int [2];
        square[0]= 7;
        square[1]= 0;
        while (x<=7 && y>=0){
        if(Tabuleiro.board[x][y]!= null){
            square [0]= x;
            square [1]= y;
            break;
        } else{
            leftdowncolision(Tabuleiro, x+1, y-1);
        }
    }
    return square;
    }

    public static int[] rightupcolision (Board Tabuleiro, int x, int y){
        int [] square = new int [2];
        square[0]= 0;
        square[1]= 7;
        while (x>=0 && y<=7){
        if(Tabuleiro.board[x][y]!= null){
            square [0]= x;
            square [1]= y;
            break;
        } else{
            rightupcolision(Tabuleiro, x-1, y+1);
        }
    }
    return square;
    }

    public static int [] rightdowncolision (Board Tabuleiro, int x, int y){
        int [] square = new int[2];
        square[0]= 7;
        square[1]= 7;
        while (x<=7 && y<=7){
            if(Tabuleiro.board[x][y]!= null){
            square [0]= x;
            square [1]= y;
            break;
        } else{
            rightupcolision(Tabuleiro, x+1, y+1);
        }
        }
        return square;
    }
}
