package LinkedList;

public class insertAtBeginning {
     static Node InsertAtBeginning(Node head, int value){
         Node newNode= new Node(value);
         newNode.next=head;
         head=newNode;
         return head;
     }
    public static void main(String[] args) {
        Node head=new Node(10);
        head.next= new Node(20);
        head.next.next=new Node(30);

        head=InsertAtBeginning(head, 5);
         printList(head);
    }
    static void printList(Node head){
        Node temp=head;

        while (temp!=null){
            System.out.println(temp.data+" ");
            temp= temp.next;
        }
    }
}
