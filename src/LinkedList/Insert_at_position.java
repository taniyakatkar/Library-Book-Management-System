package LinkedList;

public class Insert_at_position {
    static Node Insertatposition(Node head, int value, int pos) {

        if (pos == 1) {
            Node newNode = new Node(value);
            newNode.next = head;
            return newNode;
        }

        Node temp = head;

        // move till (pos - 2)th node
        for (int i = 1; i < pos - 1; i++) {
            if (temp == null) return head;  // safety check
            temp = temp.next;
        }

        Node newNode = new Node(value);
        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }

    public static void main(String[] args) {
        Node head=new Node(10);
        head.next= new Node(20);
        head.next.next=new Node(30);

        head=Insertatposition(head, 5, 3);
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
