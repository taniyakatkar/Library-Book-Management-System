package arraysMedium;
import java.util.Arrays;
public class sort_zeros_ones_brute_force {
    public static int[] sort(int[] arr){
        Arrays.sort(arr); // Brute force: simply sort the array
        return arr;
    }
    public static void main(String[] args) {
        int[] arr={1,0,2,0,0,0,1,2,0,2,2,2,1};
        int n=arr.length;
        int[] x=sort(arr);
        for (int val:x) {
            System.out.print(val+" ");
        }
    }
}
