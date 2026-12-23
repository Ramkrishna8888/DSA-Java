class Main{
    public static void main(String[] args){
        int[] arr = {1,2,3,4,6};
        Node head = new Node(arr[0]);
        Node itr = head;
        for(int i=1; i<arr.length; i++){
            Node temp = new Node(arr[i]);
            itr.next = temp;
            itr=temp;
        }

        // insertion at the tail of a linked list
       Node newTail = new Node(7);
       Node mover = head;
        while(mover!=null){
            if(mover.next==null){
                mover.next = newTail;
                newTail.next = null;
            }
            mover = mover.next;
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
