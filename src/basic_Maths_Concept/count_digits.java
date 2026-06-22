package basic_Maths_Concept;
public class count_digits {
    public static void main(String[] args) {
        int count=0;
        int n=7789;
        while(n>0){
            int last_digit=n%10;
            System.out.println(n);
            count+=1;
            n=n/10;
        }
        System.out.println( "Total count of digits is " + count);
    }
}