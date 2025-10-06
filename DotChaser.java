import java.util.Random;
import java.util.*;

public class DotChaser {

      

      public static void main(String[] args) {
        Random rand = new Random(System.currentTimeMillis());
        int N = 200;

        if( args.length != 0 )
          N = Integer.parseInt(args[0]);
    

        ThingList list = new ThingList();
        int count = 0;

        while(true){
            if(count % N == 0){

                TypeA tA = new TypeA(45, 50, 0, 'r');
                list.addThing(tA);

                TypeB tB = new TypeB(55, 50, 0, 0, 'b');

                list.addThing(tB);

                TypeC tC = new TypeC(30, 30, 0, 0, 'm');
                list.addThing(tC);


            }
            list.printAll();
            list.moveAll(rand);
            count++;
        }
        
    }
    }


