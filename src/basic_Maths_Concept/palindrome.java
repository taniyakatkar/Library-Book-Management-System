package basic_Maths_Concept;
public class palindrome {
    public static void main(String[] args) {
        int n=121;
        int dup_of_n=121;
        int rev=0;
        while(n>0){
            int lastdigit=n%10;
            n/=10;
            rev=rev*10+lastdigit;
        }
        System.out.println(rev);
        if (dup_of_n==rev){
            System.out.println("Valid");
        }
        else {
            System.out.println("invalid");
        }
    }
}
