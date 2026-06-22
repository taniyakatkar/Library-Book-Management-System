package singly_Linked_List_medium_Problems;

public class Reverse_LL_Recursive_approach {
    static Node reverse(Node head) {

        // Base case
        if (head == null || head.next == null) {
            return head;
        }

        // Reverse rest of the list
        Node newHead = reverse(head.next);

        // Fix current node
        head.next.next = head;
        head.next = null;

        return newHead;
    }
    static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);

        head = reverse(head);
        printList(head);
    }
}
