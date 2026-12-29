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

        // insertion at the position of a linked list
        int position = 2;
        Node newElement = new Node(3);
        Node Mover = head;
        int count = 1;

             //edge case
            if(position == 1){
             newElement.next = head;
             head = newElement;
                   }
        else{
        while(Mover != null){
            count++;
            if(count==position){
                if(Mover.next == null){
                    Mover.next = newElement;
                    break;
                }
                else{
                   newElement.next=Mover.next;
                   Mover.next = newElement;
                   break;
                }
            }
            Mover = Mover.next;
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
