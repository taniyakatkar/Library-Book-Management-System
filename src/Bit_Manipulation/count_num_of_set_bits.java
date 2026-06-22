package Bit_Manipulation;

public class count_num_of_set_bits {
    public static void main(String[] args) {
        int count=0;
        int n=13;

        while (n!=0){
            n= n&(n-1);
            count++;
        }
        System.out.println(count);
    }
}
