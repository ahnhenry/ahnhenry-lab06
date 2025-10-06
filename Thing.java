import java.util.Random;

public abstract class Thing {
    // dir: 0=North, 1=East, 2=South, 3=West.
    // timeSinceLast: this is only important for "TypeB" Things.
    Random rand = new Random(System.currentTimeMillis());
    protected int  row, col, dir, timeSinceLast;
    protected char lab = 'r';
    

    public  void rightTurn() {
      }

    public void leftTurn() {
      }

    public abstract void maybeTurn();
    
    public void step() {
    }
      

    public String toString(){
        return row + " " + col + " " + lab ;
    }
  }