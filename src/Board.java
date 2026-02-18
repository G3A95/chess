

public class Board {

static boolean[][] board = new Pieces[7][7];

    public static void Pieces () {
        //Método que cria várias peças nos quadrados e define as pretas e brancas
    }

    public static boolean move(int x, int y, int j, int k){
        if (board[x][y] = null || board [x][y].getColor() != board [j][k].getColor())){
            return true;
        } else {
            return false;
        }
    } 

    public static int rightcolision (int row, int position) {
        int square=7;
        for (int i = position+1; i<8; i++){
            if (board [row][i] != null) {
                square= i;
                break;
            }
        }

        if(board[row][square] != null){
        if (board[row][square].getColor() == board[row][position].getColor()){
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
            if (board [row][i] != null) {
                square= i;
                break;
            }
        }
         //Comparar as cores do que se etsá a mexer com o que etsá a colidir para dar return do quadrado certo ou seja o pretendido (caso coma) ou o antes desse 
        if(board[row][square] != null){
        if (board[row][square].getColor() == board[row][position].getColor()){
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
            if(board[i][column] != null) {
                square = i;
                break;
            }
        }

        if(board[square][column].getColor() == board[position][column].getColor()){
            return square-1;
        } else{
            return square;
        }
        return square;
    }

    public static int downcolision (int column, int position){
        int square =7;
        for (int i=position; i>=0; i--){
            if(board[i][column] != null) {
                square = i;
                break;
            }
        }

        if(board[square][column].getColor() == board[position][column].getColor()){
            return square+1;
        } else{
            return square;
        }
        return square;
    }


     //COMO FAZER AS DIAGONAIS 
    public static int[] leftupcolision (int x, int y){
        if(board[x][y] == true){
            return [x,y];
        } else{
            return leftupcolision(x-1, y+1)
        }
    }

    public static String leftdowncolision (int position){

    }
}