package Bit_Manipulation;

public class swap_Two_NUmbers {
    public static void main(String[] args) {
        int a=5;
        int b=3;

        a=a^b;
        b=a^b;
        a=a^b;

        System.out.println(a);
        System.out.println(b);
    }
}
