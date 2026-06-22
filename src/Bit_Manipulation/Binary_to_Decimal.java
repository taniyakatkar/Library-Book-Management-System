package Bit_Manipulation;

public class Binary_to_Decimal {
    public static void main(String[] args) {
        int binary=1101;
        int decimal=0;
        int power=0;
         while(binary>0){
             int lastDigit= binary%10;
             if (lastDigit==1){
                 decimal=decimal+(int)Math.pow(2,power);
             }else{

             }
             power++;
             binary=binary/10;
         }
        System.out.println(decimal);
    }

}
