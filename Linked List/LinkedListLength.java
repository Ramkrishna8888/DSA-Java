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
        // length of a Linked list
        int count = 0;
        Node temp2 = head;
        while(temp2 != null){
            temp2 = temp2.next;
            count++;
        }
        System.out.println(count);
    }
}
