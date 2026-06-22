package singly_Linked_List_medium_Problems;

public class middle_of_linked_list_count {
    static Node FindMiddle(Node head){
        int count = 0;
        Node temp = head;

        // 1st traversal: count nodes
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        int mid = count / 2;

        temp = head;

        // 2nd traversal: reach middle
        for (int i = 0; i < mid; i++) {
            temp = temp.next;
        }

        return temp;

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
