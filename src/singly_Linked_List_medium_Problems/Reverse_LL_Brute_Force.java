package singly_Linked_List_medium_Problems;

public class Reverse_LL_Brute_Force {
    static void reverseUsingArray(Node head) {

        // 1️⃣ Count nodes (for loop)
        int count = 0;
        for (Node temp = head; temp != null; temp = temp.next) {
            count++;
        }

        // 2️⃣ Store data in array (for loop)
        int[] arr = new int[count];
        int i = 0;
        for (Node temp = head; temp != null; temp = temp.next) {
            arr[i] = temp.data;
            i++;
        }

        // 3️⃣ Put data back in reverse order (for loop)
        i = count - 1;
        for (Node temp = head; temp != null; temp = temp.next) {
            temp.data = arr[i];
            i--;
        }
    }

    // Print linked list
    static void printList(Node head) {
        for (Node temp = head; temp != null; temp = temp.next) {
            System.out.print(temp.data + " → ");
        }
        System.out.println("null");
    }


    public static void main(String[] args) {
        Node head= new Node(10);
        head.next= new Node(20);
        head.next.next= new Node(30);
        head.next.next.next= new Node(40);
        head.next.next.next.next= new Node(50);

        reverseUsingArray(head);


        System.out.println("Reversed Linked List (Brute Force using for loop):");
        printList(head);
    }
}
