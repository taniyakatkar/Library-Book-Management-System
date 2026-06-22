package Stack_and_Queues;
import java.util.Stack;

public class implementation_of_queue_using_stack {
    static class QueueUsingStack{
        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();
        //Enqueue operation
        void enqueue(int x){
            s1.push(x);
            System.out.println("Enqueued");
        }
        //Dequeue
        int dequeue(){
            if (s1.isEmpty() && s2.isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            if (s2.isEmpty()){
                while (!s1.isEmpty()){
                    s2.push(s1.pop());
                }
            }
            return s2.pop();
        }
    }
    public static void main(String[] args) {
        QueueUsingStack q= new QueueUsingStack();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Dequeued:"+ q.dequeue());
        System.out.println("Dequeued:"+ q.dequeue());

        q.enqueue(40);
        System.out.println("Dequeued:"+ q.dequeue());
    }
}
