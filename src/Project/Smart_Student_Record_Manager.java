package Project;
import java.util.*;

class student{
    int id;
    String name;
    int marks;

    student(int id, String name, int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
}

    public class Smart_Student_Record_Manager {
        static ArrayList<student> studentList= new ArrayList<>();
        static HashMap<Integer,student> studentMap= new HashMap();
        static Stack<student> deletedStack =new Stack<>();
        static Queue<student> processQueue= new LinkedList<>();

        static Scanner sc=new Scanner(System.in);

        static void AddStudent(){
            System.out.println("Enter ID: ");
            int id= sc.nextInt();

            if (studentMap.containsKey(id)){
                System.out.println("Student already Exists");
                return;
            }
            System.out.println("Enter Name: ");
            String name= sc.next();

            System.out.println("Enter marks: ");
            int marks= sc.nextInt();

            student s= new student(id, name , marks);
            studentList.add(s);
            studentMap.put(id,s);
            processQueue.add(s);
            System.out.println("Student added sucessfully");
        }

        static void DisplayStudent(){
            if (studentList.isEmpty()){
                System.out.println("No students to Display");
                return;
            }
            System.out.println(" ID NAME MARKS ");
            for (student s: studentList){
                System.out.println(s.id+" "+s.name+" "+s.marks);
            }
        }

        static void DeleteStudent(){
            System.out.println("Enter ID: ");
            int id= sc.nextInt();
            if (!studentMap.containsKey(id)){
                System.out.println("Student found:");
            }
            student s= studentMap.get(id);
            studentList.remove(s);
            studentMap.remove(s);
            deletedStack.push(s);

            System.out.println("Student deleted Successfully");
        }
        // ---------------- UNDO DELETE ----------------
        static void undoDelete() {

            // STACK empty means no undo possible
            if (deletedStack.isEmpty()) {
                System.out.println("No deletion to undo.");
                return;
            }

            // STACK pop → Last deleted student comes back first
            student s = deletedStack.pop();

            // Restore student into ARRAYLIST
            studentList.add(s);

            // Restore student into HASHMAP
            studentMap.put(s.id, s);

            System.out.println("Undo successful. Student restored.");
        }

        // ---------------- SEARCH STUDENT ----------------
        static void searchStudent() {

            if (studentList.isEmpty()) {
                System.out.println("No students available.");
                return;
            }

            System.out.print("Enter ID to search: ");
            int key = sc.nextInt();

            // ARRAYLIST sorting before Binary Search
            // WHY? Binary Search works only on sorted data
            Collections.sort(studentList, (a, b) -> a.id - b.id);

            int low = 0;
            int high = studentList.size() - 1;

            // BINARY SEARCH on ARRAYLIST
            while (low <= high) {
                int mid = (low + high) / 2;

                if (studentList.get(mid).id == key) {
                    student s = studentList.get(mid);
                    System.out.println("Student Found:");
                    System.out.println("ID: " + s.id);
                    System.out.println("Name: " + s.name);
                    System.out.println("Marks: " + s.marks);
                    return;
                }
                else if (studentList.get(mid).id < key) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }

            System.out.println("Student not found.");
        }

        // ---------------- PROCESS STUDENT (QUEUE) ----------------
        static void processStudent() {

            // QUEUE empty check
            if (processQueue.isEmpty()) {
                System.out.println("No students in queue.");
                return;
            }

            // QUEUE poll → removes first inserted student
            // FIFO behavior
            student s = processQueue.poll();

            System.out.println("Processing student: " + s.name);
        }

        // ---------------- MAIN METHOD ----------------
        public static void main(String[] args) {

            int choice;

            do {
                System.out.println("\n--- Student Record Manager ---");
                System.out.println("1. Add Student");
                System.out.println("2. Display Students");
                System.out.println("3. Delete Student");
                System.out.println("4. Undo Delete");
                System.out.println("5. Search Student");
                System.out.println("6. Process Student");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                // MENU CONTROL using switch-case
                switch (choice) {
                    case 1: AddStudent(); break;
                    case 2: DisplayStudent(); break;
                    case 3: DeleteStudent(); break;
                    case 4: undoDelete(); break;
                    case 5: searchStudent(); break;
                    case 6: processStudent(); break;
                    case 7: System.out.println("Exiting program."); break;
                    default: System.out.println("Invalid choice.");
                }

            } while (choice != 7);
        }

    }

