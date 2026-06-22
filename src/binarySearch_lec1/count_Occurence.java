package binarySearch_lec1;

public class count_Occurence {
    // Find first occurrence
    public static int firstOccurrence(int[] arr, int x) {
        int low = 0, high = arr.length - 1, first = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == x) {
                first = mid;
                high = mid - 1; // search left side
            } else if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return first;
    }

    // Find last occurrence
    public static int lastOccurrence(int[] arr, int x) {
        int low = 0, high = arr.length - 1, last = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == x) {
                last = mid;
                low = mid + 1; // search right side
            } else if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return last;
    }

    public static int countOccurrences(int[] arr, int x) {
        int first = firstOccurrence(arr, x);
        if (first == -1) return 0; // element not found
        int last = lastOccurrence(arr, x);
        return last - first + 1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3, 4, 5};
        int x = 2;
        System.out.println("Count of " + x + ": " + countOccurrences(arr, x));
    }
}
