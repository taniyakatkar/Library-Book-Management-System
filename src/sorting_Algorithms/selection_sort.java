package sorting_Algorithms;

import org.w3c.dom.ls.LSOutput;

public class selection_sort {
    public static void  selectionsort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i <= n - 2; i++) {
            int min = i;
            for (int j = i+1; j <= n - 1; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            // Swap
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }
        public static void main(String[] args){
            int[] arr = {13, 46, 24, 52, 20, 9};
            selectionsort(arr);
            for (int num:arr) {
                System.out.print(num + " ");
            }
    }
}