// Online Java Compiler (Editor)
// Write and run Java online using this editor.
class Node{
    int data;
    Node next;
    
    public Node(int data2, Node next2){
        this.data = data2;
        this.next = next2;
    }

    public Node(int data2){
        this.data = data2;
        this.next = null;
    }
}

class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 5};
        // array to linked list conversion
        Node head = new Node(arr[0]);
        Node mover = head;
        for(int i = 1; i<arr.length; i++){
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover=temp;
        }
//*****DELETION*****

        // Deleting the head and GC automatically removed the
        // unusual nodes so no need to delete manually like C++

       // # Deleting Head

        // Basic edge case 
        if(head==null) return head;
        
        Node newHead = head;
        head = head.next; 
       // System.out.println(head.data); head will be 2 now instead 1
        Node temp2 = head;
      // printing all the data after deletion of the head
        while(temp2 != null){
            System.out.print(temp2.data+" ");
            temp2 = temp2.next;
        }

       // # Deleting Tail

        // this edge case is important to handle always keep to handle the edge cases
        if(head==null || head.next==null){
            System.out.println("Null");
        }
        Node tempTail = head;
        while(tempTail.next.next!=null){
            tempTail = tempTail.next;
        }
        tempTail.next=null;

        Node temp3 = head;
        // printing all the data after deletion of the tail
        while(temp3 != null){
            System.out.print(temp3.data+" ");
            temp3 = temp3.next;
        }

        

      
    }
}
