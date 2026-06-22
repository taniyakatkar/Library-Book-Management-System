package LinkedList;
public class insertAtEnd {
    static Node Insertend(Node head,int value) {
        Node newNode= new Node(value);

        if (head==null){
            return newNode;
        }

        Node temp=head;
        while (temp.next!=null){
            temp=temp.next;
        }
        temp.next= newNode;
        return head;
    }
    public static void main(String[] args) {
        Node head=new Node(10);
        head.next= new Node(20);
        head.next.next=new Node(30);

        head=Insertend(head, 5);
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