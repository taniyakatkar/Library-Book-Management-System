package learn_basics;
import java.util.Scanner;
public class if_else_if {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n:");
        int n=sc.nextInt();

        if(n>=90){
            System.out.println("Grade A");
        }
        else if (n<90 && n>70){
            System.out.println("Grade B");
        }
        else if (n<70 && n>50){
            System.out.println("Grade C");
        }
        else if (n>35 && n<50){
            System.out.println("Grade D");
        }
        else{
            System.out.println("Fail");
        }
    }
}
