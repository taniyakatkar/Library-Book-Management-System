package binarySearch_lec1;

public class lastOccurence_Optimalapproach {
        public static int lastOccurrence(int[] arr, int n, int x) {
            int low = 0, high = n - 1;
            int result = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2;

                if (arr[mid] == x) {
                    result = mid;       // store the index
                    low = mid + 1;      // search on right side
                }
                else if (arr[mid] < x) {
                    low = mid + 1;      // go right
                }
                else {
                    high = mid - 1;     // go left
                }
            }
            return result;
        }

        public static void main(String[] args) {
            int[] arr = {1, 2, 2, 2, 3, 4, 4, 5};
            int x = 2;
            int index = lastOccurrence(arr, arr.length, x);
            System.out.println("Last occurrence of " + x + " is at index: " + index);
        }
    }



