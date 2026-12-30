class Main{
    public static void main(String[] args){
        int[] arr = {1,2,4,6};
        Node head = new Node(arr[0]);
        Node prev = head;
      // Array to DLL conversion
        for(int i=1; i<arr.length; i++){
            Node temp = new Node(arr[i], null, prev);
            prev.next = temp;
            prev = temp;
        }
      // Printing the DLL
        while (head != null) {
            System.out.print(head.data+" ");
            head = head.next;
        }  
   }
}

    // DLL Definition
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
