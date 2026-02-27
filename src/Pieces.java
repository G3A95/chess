public class Pieces {

    public Color getColor() {
        return Color;
    }


    public static int [] position (){

    }

    public static void Pawn(int x, int y, Color color) {
        boolean first = true;
        if(Colisions.upcolision(0, 0))
        if(first){
            Board.move(x, (y+1 || y+2), getColor())
            first = false;
        } else {
            Board.move(x, y+1, getColor())
        }

    }