package singly_Linked_List_medium_Problems;

public class middle_of_linked_list_Tortoise_hare_method {
    static Node FindMiddle(Node head){
        // empty list check
        if (head == null) {
            return null;
        }

        Node slow = head;
        Node fast = head;

        // move slow by 1, fast by 2
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow; // middle node
    }
    public static void main(String[] args) {
        Node head= new Node(10);
        head.next= new Node(20);
        head.next.next= new Node(30);
        head.next.next.next= new Node(40);
        head.next.next.next.next= new Node(50);

        Node middle= FindMiddle(head);
        System.out.println(middle.data);

    }
}
