
class Main{
    public static void main(String[] args){
    int[] arr = {1,2,3,4,5};
    Node head = new Node (arr[0]);
    Node CurrentNode = head;
    for(int i = 1; i<arr.length; i++){
        Node temp = new Node (arr[i]);
        CurrentNode.next = temp;
        CurrentNode = temp;
    }

    // Inserting on head
    Node newHead = new Node(0);
    newHead.next = head;
    head = newHead;
        
    Node temp3 = head;
    while(temp3 != null){
        System.out.print(temp3.data+" ");
        temp3 = temp3.next;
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
