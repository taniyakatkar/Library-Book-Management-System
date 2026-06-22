package binarySearch_lec1;

public class findMinBS2 {
    public static int findMin(int[] arr, int n) {
        int low = 0, high = n - 1;
        int ans = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = (low + high) / 2;

            // If current search space is sorted
            if (arr[low] <= arr[high]) {
                ans = Math.min(ans, arr[low]);
                break;
            }

            // Left half is sorted
            if (arr[low] <= arr[mid]) {
                ans = Math.min(ans, arr[low]);
                low = mid + 1;  // move right
            } else { // Right half is sorted
                ans = Math.min(ans, arr[mid]);
                high = mid - 1; // move left
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int n = arr.length;
        int ans = findMin(arr, n);
        System.out.println("Minimum element: " + ans);
    }
}
