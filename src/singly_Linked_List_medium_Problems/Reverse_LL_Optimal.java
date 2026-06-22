package singly_Linked_List_medium_Problems;

public class Reverse_LL_Optimal {
    static Node reverse( Node head){
        Node prev= null;
        Node temp=head;

        while (temp!=null){
            Node next= temp.next;
            temp.next= prev;
            prev=temp;
            temp=next;
        }
        return prev;
    }
    // Print linked list
    static void printList(Node head) {
        for (Node temp = head; temp != null; temp = temp.next) {
            System.out.print(temp.data + " → ");
        }
        System.out.println("null");
    }


    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);

        head = reverse(head);   // ⭐ IMPORTANT FIX ⭐

        System.out.println("Reversed Linked List (Optimal):");
        printList(head);
    }
}
