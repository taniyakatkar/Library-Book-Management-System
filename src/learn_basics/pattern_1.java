package learn_basics;
public class pattern_1 {
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            //Spaces
            for(int j=0;j<5-i-1;j++){
                System.out.print(" "+" ");
            }
            //stars
            for (int j=0;j<2*i+1;j++){
                System.out.print("*"+" ");
            }
            // Spaces
            for(int j=0;j<5-i-1;j++){
                System.out.print(" "+" ");
            }
            System.out.println();
        }
    }
}
