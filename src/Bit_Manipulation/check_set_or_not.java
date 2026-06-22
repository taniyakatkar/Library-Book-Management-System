package Bit_Manipulation;
    public class check_set_or_not {
        public static void main(String[] args) {
            int n=13;
            int i=2;

            if ((n & (1 << i)) != 0){
                System.out.println("It is a Set");
            }else{
                System.out.println("It is not a Set");
            }
        }
}
