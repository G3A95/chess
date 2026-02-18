public class Pieces {

    public Color getColor() {
        return Color.color;
    }

    public static void Pawn() {
        boolean first = true;
        if(first){
            Board.move(x, (y+1 || y+2), getColor())
            first = false;
        } else {
            Board.move(x, y+1, getColor())
        }

    }