package binarySearch_on_2D_arrays;

public class count_max_1s_in_row_optimal {

    // binary search to find index of first 1 in a sorted row
    public static int firstOneIndex(int[] row) {
        int low = 0;
        int high = row.length - 1;
        int ans = 0;      // default: no 1 found

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (row[mid] == 1) {
                ans = mid;         // possible first 1
                high = mid - 1;    // try to find an earlier 1
            } else {
                low = mid + 1;     // go right
            }
        }
        return ans;                // index of first 1 OR m if none
    }

    // main logic
    public static int rowWithMaxOnes(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;

        int maxRow = -1;
        int maxOnes = -1;

        for (int i = 0; i < n; i++) {
            int firstOne = firstOneIndex(arr[i]);  // binary search on row

            int onesCount = m - firstOne;          // how many 1s in this row

            if (onesCount > maxOnes) {
                maxOnes = onesCount;
                maxRow = i;
            }
        }
        return maxRow;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {0, 0, 1, 1},
                {0, 1, 1, 1},
                {0, 0, 0, 1},
                {1, 1, 1, 1}
        };

        System.out.println("Row with max 1s: " + rowWithMaxOnes(matrix));
    }
}
