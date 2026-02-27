public class Colisions {
//Retorna o quadrado para que a peça se pode mover, caso seja da mesma cor retorna o quadrado antes, caso seja de cor contrária
/*retorna o quadrado em que a peça pode comer a outra */

    public static int rightcolision (int row, int position) {
        int square=7;
        for (int i = position+1; i<8; i++){
            if (Board.board [row][i] != null) {
                square= i;
                break;
            }
        }

        if(Board.board[row][square] != null){
        if (Board.board[row][square].getColor() == Board.board[row][position].getColor()){
            return square-1;
        } else{
            return square;
        }
        }
        return square;
    }

    public static int leftcolision (int row, int position){
        int square=0;
        for (int i = position-1; i>=0; i--){
            if (Board.board [row][i] != null) {
                square= i;
                break;
            }
        }
         //Comparar as cores do que se etsá a mexer com o que está a colidir para dar return do quadrado certo ou seja o pretendido (caso coma) ou o antes desse 
        if(Board.board[row][square] != null){
        if (Board.board[row][square].getColor() == Board.board[row][position].getColor()){
            return square+1;
        } else{
            return square;
        }
    }
        return square;
    }

    public static int upcolision (int column, int position) {
        int square =0;
        for (int i=position; i<8; i++){
            if(Board.board[i][column] != null) {
                square = i;
                break;
            }
        }

        if (Board.board[square][column]!=null){
        if(Board.board[square][column].getColor() == Board.board[position][column].getColor()){
            return square-1;
        } else{
            return square;
        }
        }
    return square;
    }


    public static int downcolision (int column, int position){
        int square =7;
        for (int i=position; i>=0; i--){
            if(Board.board[i][column] != null) {
                square = i;
                break;
            }
        }

        if (Board.board[square][column]!=null){
        if(Board.board[square][column].getColor() == Board.board[position][column].getColor()){
            return square+1;
        } else{
            return square;
        }
    }
    return square;
    }


     //fazer recursiva indo aumentando e depois identificar e guardar o quadrado certo
    public static int[] leftupcolision (int x, int y){
        int [] square = new int [2];
        square[0]= 0;
        square[1]= 0;
        while (x>=0 && y>=0){
        if(Board.board[x][y]!= null){
            square [0]= x;
            square [1]= y;
            break;  //dúvida: este break faz saltar o else também?
        } else{
            leftupcolision(x-1, y-1);
        }
    }
    return square;
}

    public static int[] leftdowncolision (int x, int y){
        int [] square = new int [2];
        square[0]= 7;
        square[1]= 0;
        while (x<=7 && y>=0){
        if(Board.board[x][y]!= null){
            square [0]= x;
            square [1]= y;
            break;
        } else{
            leftdowncolision(x+1, y-1);
        }
    }
    return square;
    }

    public static int[] rightupcolision (int x, int y){
        int [] square = new int [2];
        square[0]= 0;
        square[1]= 7;
        while (x>=0 && y<=7){
        if(Board.board[x][y]!= null){
            square [0]= x;
            square [1]= y;
            break;
        } else{
            rightupcolision(x-1, y+1);
        }
    }
    return square;
    }

    public static int [] rightdowncolision (int x, int y){
        int [] square = new int[2];
        square[0]= 7;
        square[1]= 7;
        while (x<=7 && y<=7){
            if(Board.board[x][y]!= null){
            square [0]= x;
            square [1]= y;
            break;
        } else{
            rightupcolision(x+1, y+1);
        }
        }
        return square;
    }
}
