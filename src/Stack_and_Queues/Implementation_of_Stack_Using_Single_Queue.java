package Stack_and_Queues;

import java.util.LinkedList;
import java.util.Queue;

class StackUsingSingleQueue {
    Queue<Integer> q;

    // Constructor
    StackUsingSingleQueue() {
        q = new LinkedList<>();
    }

    // PUSH
    void push(int x) {
        q.add(x);

        int size = q.size();
        // Rotate the queue
        for (int i = 1; i < size; i++) {
            q.add(q.remove());
        }

        System.out.println(x + " pushed");
    }

    // POP
    int pop() {
        if (q.isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return q.remove();
    }

    // PEEK
    int peek() {
        if (q.isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return q.peek();
    }

    boolean isEmpty() {
        return q.isEmpty();
    }
}

public class Implementation_of_Stack_Using_Single_Queue {
    public static void main(String[] args) {
        StackUsingSingleQueue s = new StackUsingSingleQueue();

        s.push(10);
        s.push(20);
        s.push(30);

        System.out.println("Top element: " + s.peek());
        System.out.println("Popped: " + s.pop());
        System.out.println("Is Empty? " + s.isEmpty());
    }
}

