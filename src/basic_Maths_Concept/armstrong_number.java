package basic_Maths_Concept;

public class armstrong_number {
    public static void main(String[] args) {
        int n=35;
        int dup=35;
        int sum=0;
        while (n>0){
            int ld=n%10;
            n/=10;
            sum=sum+(ld*ld*ld);
        }
        if (sum==dup){
            System.out.println("Armstrong Number");
        }
        else {
            System.out.println("Not an Armstrong Number");
        }
    }
}
