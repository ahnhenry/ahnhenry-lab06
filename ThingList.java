import java.util.Random;

public class ThingList{

    private Node head;
    private Random rand = new Random(System.currentTimeMillis());

    private class Node{
        public Thing data;
        public Node next;

        public Node(Thing thing){
            this.data = thing;
            this.next = null;

        }
    }

    
  
    public void addThing(Thing thing){
        Node newNode = new Node(thing);
        
        if(head == null){
            head = newNode;
        }
        else{
            Node temp = head;
            while (temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }
    public void printAll(){
        Node current = head;
        while(current != null){
            System.out.println(current.data.toString());
            current = current.next;
        }
        System.out.println("done");
        System.out.flush();   
    }

    public void moveAll(Random rand){
        Node current = head;
        while(current != null){
            current.data.maybeTurn(rand);
            current.data.step();
            current = current.next;
        }
    }
  }
