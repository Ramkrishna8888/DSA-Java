class Main{
    public static void main(String[] args){
        int[] arr = {1,2,4,6};
        Node head = new Node(arr[0]);
        Node prev = head;
        for(int i=1; i<arr.length; i++){
            Node temp = new Node(arr[i], null, prev);
            prev.next = temp;
            prev = temp;
        }

        // Kth element Deletion
        int k = 3;

        if(head == null){
            // printing just to see, using online ide
            // else return null simply
            System.out.print("Null");
        }
        else if(head.next == null){
            System.out.print("Null");
        }
        
        if(k == 1){
        if(head != null){
        head = head.next;
           if(head != null){
              head.back = null;
                }
            }
          }
        else{
        int count = 0;
        Node mover = head;
        while(mover != null){
            count++;
            if(k==count){ // checking for the tail condition
                if(mover.next==null){ // that's why checking of next contains null
                    mover.back.next = null;
                    mover.back = null;
                    break;
                }
                else{ // this one is normal node that is in between 
                    mover.back.next = mover.next;
                    mover.next.back = mover.back;
                    mover.back = null;
                    mover.next = null;
                    break;
                }
            }
            mover = mover.next;
             }
          }

        while (head != null) {
            System.out.print(head.data+" ");
            head = head.next;
        }  
   }
}

    // DLL implementation
class Node{
    int data;
    Node next;
    Node back;

    public Node(int data1, Node next1, Node back1){
        this.data = data1;
        this.next = next1;
        this.back = back1;
    }

    public Node(int data1){
        this.data = data1;
        this.next = null;
        this.back = null;
    }
}
