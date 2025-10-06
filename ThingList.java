public class ThingList{

    private Node head;

    public class Node{
        public Thing data;
        public Node next;

        public Node(Thing thing){
            this.data = thing;
            this.next = null;

        }
    }

  
    public void add(Node node){
        Node newNode = node;
        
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

    public void moveAll(){
        Node current = head;
        while(current != null){
            current.data.maybeTurn();
            current.data.step();
            current = current.next;
        }
    }
  }
