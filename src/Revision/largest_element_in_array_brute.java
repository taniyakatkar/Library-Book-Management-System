package Revision;

import java.util.Arrays;

public class largest_element_in_array_brute {
    public static void main(String[] args) {
        int[] arr={ 2,6,3,8,1,9};
        Arrays.sort(arr);

        for (int num:arr){
            System.out.println(num);
        }
        System.out.println(arr[arr.length-1]);
    }
}
