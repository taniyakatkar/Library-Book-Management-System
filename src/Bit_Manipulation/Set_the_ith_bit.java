package Bit_Manipulation;


public class Set_the_ith_bit {
    public static void main(String[] args) {
        int n=10;
        int i=1;

        n = n | (1 << i);
        System.out.println(n);

    }
}
