import java.util.Random;

public abstract class Thing {
    // dir: 0=North, 1=East, 2=South, 3=West.
    // timeSinceLast: this is only important for "TypeB" Things.
    Random rand = new Random(System.currentTimeMillis());
    protected int row;
    protected int col;
    protected int dir;
    protected int timeSinceLast;
    protected char lab = 'r';
    

    public  void rightTurn() {
      }

    public void leftTurn() {
      }

    public abstract void maybeTurn(Random rand);
    
    public void step() {
    }
      

    public String toString(){
        return row + " " + col + " " + lab ;
    }
  }