package Revision;
public class Check_if_array_is_sorted {

    static boolean Sortedarray(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            if (arr[i - 1] > arr[i]) {   // violation
                return false;
            }
        }
        return true; // no violation found
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(Sortedarray(arr));
    }
}

