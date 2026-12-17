/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int d) {
        this.data = d;
        this.next = null;
    }
}*/

class Solution {
    Node deleteNode(Node head, int x) {
        // code here
        if(head == null) return null;
              if(x==1){
                  head = head.next;
                  return head;
              }

              int count = 0;
              Node temp = head;
              Node previous = null;

              while(temp != null){
                  count++;
                  if(count==x){
                      previous.next = previous.next.next;
                      break;
                  }
                  previous = temp;
                  temp = temp.next;
              }

              return head;
    }
}
