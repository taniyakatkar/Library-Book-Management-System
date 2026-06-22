package Stack_and_Queues;

class Queue {
    int[] arr;
    int front, rear;
    int capacity;

    // Constructor
    Queue(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = -1;
        rear = -1;
    }

    // ENQUEUE (Insert)
    void enqueue(int x) {
        if (rear == capacity - 1) {
            System.out.println("Queue Overflow");
            return;
        }

        if (front == -1) {   // first element
            front = 0;
        }

        arr[++rear] = x;
        System.out.println(x + " enqueued");
    }

    // DEQUEUE (Remove)
    int dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow");
            return -1;
        }

        int removed = arr[front++];
        return removed;
    }

    // PEEK (Front element)
    int peek() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[front];
    }

    boolean isEmpty() {
        return front == -1 || front > rear;
    }

    boolean isFull() {
        return rear == capacity - 1;
    }
}

public class Implementation_of_Queue {
    public static void main(String[] args) {
        Queue q = new Queue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Front element: " + q.peek());
        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Is Empty? " + q.isEmpty());
    }
}
