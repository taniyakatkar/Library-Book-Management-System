package Bit_Manipulation;

public class Decimal_To_Binary {
    public static void main(String[] args) {
        int n=13;
        String binary=" ";

        if (n==0){
            binary="0";
        }else{
            while (n>0) {
                if (n % 2 == 0) {
                    binary = "0" + binary;
                } else {
                    binary = "1" + binary;
                }
                n=n/2;
            }
        }
        System.out.println(binary);
    }
}
