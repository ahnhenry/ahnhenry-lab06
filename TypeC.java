import java.util.Random;

public class TypeC extends Thing{
    public TypeC(int row, int col, int dir, int timeSinceLast, char lab){
        this.row = row;
            this.col = col;
            this.dir = dir;
            this.timeSinceLast = timeSinceLast;
            this.lab = lab;
    }

    public  void rightTurn() {
        dir = (dir + 1) % 4;
      }
    
    public void leftTurn() {
    dir = (dir + 3) % 4;
    }

    private boolean east = true;
    private boolean north = true;
    public void maybeTurn(Random rand){
        int i = rand.nextInt(10);
        timeSinceLast++;
        if(timeSinceLast == 10 && (i % 2 == 1)){
            timeSinceLast = 0;
            east = !east;
        }
        if(timeSinceLast == 10 && (i % 2 == 0)){
            timeSinceLast = 0;
            north = !north;
        }
        
    }

    public void step(){
        if(east){
            col++;
        }
        else{
            col--;
        }

        if(north){
            row--;
        }
        else{
            row++;
        }
    }
}
