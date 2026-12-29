class Main{
    public static void main(String[] args){
        int[] arr = {1,2,4,6};
        Node head = new Node(arr[0]);
        Node itr = head;
        for(int i=1; i<arr.length; i++){
            Node temp = new Node(arr[i]);
            itr.next = temp;
            itr=temp;
        }

        // insertion before a given value of a linked list
        int target = 4;
        int value = 3;
        Node newEle = new Node(value);
        Node mover = head;
        Node previous = null;

        // basic edge case if LL is null
        if(head == null){
    System.out.println("Linked list is empty");
          return;
        }
        
        // if target is head
        if(target==mover.data){
            newEle.next = mover;
            head = newEle;
        }
        else {
            // inserting before the given target
            while (mover != null) {
                 if(target==mover.data){
                     newEle.next = mover;
                     previous.next = newEle;
                     break;
                 }
                previous = mover;
                mover = mover.next;
            }
        }
        

            

        
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }      
    }
}

class Node{
     int data;
     Node next;

    public Node(int data, Node next){
        this.data = data;
        this.next = next;
    }

    public Node(int data){
        this.data = data;
        this.next = null;
    }   
}
