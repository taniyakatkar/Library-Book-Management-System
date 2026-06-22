package arraysMedium;
import java.util.Arrays;
public class sort_zeros_ones_better_approach {
    public static void sortArray(int[] arr) {
        int count0 = 0, count1 = 0, count2 = 0;

        // Count number of 0s, 1s and 2s
        for (int num : arr) {
            if (num == 0) count0++;
            else if (num == 1) count1++;
            else if (num == 2) count2++;
        }

        // Overwrite array: put 0s
        int index = 0;
        for (int i = 0; i < count0; i++) arr[index++] = 0;
        for (int i = 0; i < count1; i++) arr[index++] = 1;
        for (int i = 0; i < count2; i++) arr[index++] = 2;
    }
    public static void main(String[] args) {
        int[] arr = {0, 2, 1, 2, 0, 1, 0};

        System.out.println("Before sorting: " + Arrays.toString(arr));
        sortArray(arr);
        System.out.println("After sorting: " + Arrays.toString(arr));
    }
}
