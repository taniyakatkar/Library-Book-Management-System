package Project;
import java.util.*;

class task {
    int id;
    String name;
    boolean completed;

    task(int id, String name) {
        this.id = id;
        this.name = name;
        this.completed = false; // initially not completed
    }
}
public class Library_book_Management {
    static ArrayList<task> task_list = new ArrayList<>();
    static HashMap<Integer, task> task_map = new HashMap<>();
    static Stack<task> Deleted_task = new Stack<>();
    static Queue<task> process_queue = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    static void add_books() {

        System.out.print("Enter Task ID: ");
        int id = sc.nextInt();

        // HashMap used to check duplicate ID
        if (task_map.containsKey(id)) {
            System.out.println("Task with this ID already exists.");
            return;
        }

        System.out.print("Enter Task Name: ");
        String name = sc.next();

        task t = new task(id, name);
        task_list.add(t);
        task_map.put(id, t);
        process_queue.add(t);

        System.out.println("Added Tasks Successfully");

    }

    static void Display() {
        if (task_list.isEmpty()) {
            System.out.println("Noo Task to display");
            return;
        }
        System.out.println("ID Name");
        for (task t : task_list) {
            System.out.println(t.id + " " + t.name);
        }
    }

    static void Delete_task() {
        System.out.println("Enter ID to delete");
        int id = sc.nextInt();

        if (!task_map.containsKey(id)) {
            System.out.println("Task Not Found");
            return;
        }
        task t = task_map.get(id);
        task_list.remove(t);
        task_map.remove(id, t);
        process_queue.remove(t);

        Deleted_task.push(t);
        System.out.println("Task deleted successfully");
    }

    static void undo(){
        if (Deleted_task.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        task t = Deleted_task.pop();

        task_list.add(t);
        task_map.put(t.id, t);

        System.out.println("Undo successful. Task restored.");
    }

    static void Searching() {

        if (task_list.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.print("Enter Task ID to search: ");
        int key = sc.nextInt();

        // sort before binary search
        Collections.sort(task_list, (a, b) -> a.id - b.id);

        int low = 0;
        int high = task_list.size() - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (task_list.get(mid).id == key) {

                task t = task_list.get(mid);

                System.out.println("Task found");
                System.out.println("ID: " + t.id);
                System.out.println("Name: " + t.name);
                System.out.println("Status: " +
                        (t.completed ? "Completed" : "Pending"));
                return;

            } else if (task_list.get(mid).id < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // only runs if task NOT found
        System.out.println("Task not found");
    }


    // ---------------- MARK TASK COMPLETED ----------------
    static void markCompleted() {

        System.out.print("Enter Task ID to mark completed: ");
        int id = sc.nextInt();

        if (!task_map.containsKey(id)) {
            System.out.println("Task not found.");
            return;
        }

        task t = task_map.get(id);
        t.completed = true;

        System.out.println("Task marked as completed.");
    }

    // ---------------- PROCESS TASK (QUEUE) ----------------
    static void processTask() {

        if (process_queue.isEmpty()) {
            System.out.println("No tasks to process.");
            return;
        }

        task t = process_queue.poll(); // FIFO
        System.out.println("Processing Task: " + t.name);
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n--- TASK MANAGER ---");
            System.out.println("1. Add Task");
            System.out.println("2. Display Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Undo Delete");
            System.out.println("5. Search Task");
            System.out.println("6. Mark Task Completed");
            System.out.println("7. Process Task");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: add_books(); break;
                case 2: Display(); break;
                case 3: Delete_task(); break;
                case 4: undo(); break;
                case 5: Searching(); break;
                case 6: markCompleted(); break;
                case 7: processTask(); break;
                case 8: System.out.println("Exiting program."); break;
                default: System.out.println("Invalid choice.");
            }

        } while (choice != 8);
    }
}



