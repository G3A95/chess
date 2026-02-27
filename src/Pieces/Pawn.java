import 
import src.Color;
public class Pawn {

int x;
int y;
Color color;

    public static void pawn (int x, int y, Color color){
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public Color getColor() {
        return Color;
    }


    public static int [] position (){
        int [] pos = new int [1];
        pos[0]= this.x;
        pos[1]= this.y;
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