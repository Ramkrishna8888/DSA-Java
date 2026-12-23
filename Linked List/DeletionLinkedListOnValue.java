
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

    // removing node depending on the value
    Node temp2 = head;
    int valueToRemove = 3;
    Node previous = null;
    while(temp2 != null){
        if(temp2.data == valueToRemove){
           // this if conditon will run only when the value is present on head simply it's for head deletion
            if(previous == null){
            head = temp2.next;
        }
        else{
            previous.next = temp2.next;
        }
        break;
    }
        previous = temp2;
        temp2 = temp2.next;
  }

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
