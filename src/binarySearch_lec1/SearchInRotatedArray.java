package binarySearch_lec1;

public class SearchInRotatedArray {
    public static int search(int[] arr, int k) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == k)
                return mid;

            // Left half is sorted
            if (arr[low] <= arr[mid]) {
                if (k >= arr[low] && k < arr[mid])
                    high = mid - 1;
                else
                    low = mid + 1;
            }
            // Right half is sorted
            else {
                if (k > arr[mid] && k <= arr[high])
                    low = mid + 1;
                else
                    high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int k = 0;
        System.out.println("Index of " + k + " is: " + search(arr, k));
    }
}

