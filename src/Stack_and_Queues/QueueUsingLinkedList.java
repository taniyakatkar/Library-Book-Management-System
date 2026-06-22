package Stack_and_Queues;

public class QueueUsingLinkedList {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Front and Rear pointers
    static Node front = null;
    static Node rear = null;

    // Enqueue operation
    static void enqueue(int data) {
        Node newNode = new Node(data);

        // If queue is empty
        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    // Dequeue operation (no printing)
    static void dequeue() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Dequeued:" +front.data);
        front = front.next;

        if (front == null) {
            rear = null;
        }
    }

    // Display queue
    static void display() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        Node temp = front;
        System.out.print("Queue: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        enqueue(10);
        enqueue(20);
        enqueue(30);

        display();      // 10 20 30

        dequeue();      // removes 10
        display();      // 20 30

        dequeue();      // removes 20
        display();      // 30

        dequeue();      // removes 30
        display();      // empty

        dequeue();      // queue empty case
    }
}
