import java.util.Random;
import java.util.*;

public class DotChaser {

      

      public static void main(String[] args) {
        int N = 200;

        if( args.length != 0 )
          N = Integer.parseInt(args[0]);
    

        ThingList list = new ThingList();
        int count = 0;

        while(true){
            if(count % N == 0){

                TypeA tA = new TypeA(45, 50, 0, 'r');
                ThingList.Node nA = list.new Node(tA);
                list.add(nA);

                TypeB tB = new TypeB(55, 50, 0, 0, 'b');
                ThingList.Node nB = list.new Node(tB);
                list.add(nB);

                TypeC tC = new TypeC(30, 30, 0, 0, 'm');
                ThingList.Node nC = list.new Node(tC);
                list.add(nC);


            }
            list.printAll();
            list.moveAll();
            count++;
        }
        
    }
    }


