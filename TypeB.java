import java.util.Random;

public class TypeB extends Thing{
    
        public TypeB(int row, int col, int dir, int timeSinceLast, char lab){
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
        public void maybeTurn(Random rand){
            int i = rand.nextInt(3);
            
            timeSinceLast++;
            if(timeSinceLast == 10){
                timeSinceLast = 0;
                if(i == 1){
                    rightTurn();
                }

                if(i == 2){
                    leftTurn();
                }
            }
        }
        public void step() {
            final int[] dc = {
                0, 1, 0, -1
            }, dr = {
                1, 0, -1, 0
            };
            row += dr[dir];
            col += dc[dir];
        }
}

