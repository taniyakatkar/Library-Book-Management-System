package arrayseasy;

import java.util.Arrays;

public class largest_element_Brute_force {
    public static void main(String[] args) {
        int[] arr={5,9,6,3,40,20,75,12};
        Arrays.sort(arr);

        System.out.print("THE SORTED ARRAY IS: ");
        for (int num:arr) {
            System.out.print(num+" ");
        }
        System.out.println();
        int largest=arr[arr.length-1];
        System.out.print("THE MAXIMUM NUMBER UN AN ARRAY IS:"+largest);
    }
}
