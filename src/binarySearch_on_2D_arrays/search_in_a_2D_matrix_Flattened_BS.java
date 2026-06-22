package binarySearch_on_2D_arrays;

public class search_in_a_2D_matrix_Flattened_BS {
    public static boolean searchFlattenedBS(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int low = 0, high = n * m - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midVal = matrix[mid / m][mid % m];
            if (midVal == target) {
                return true;
            } else if (midVal < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 3, 5, 7},
                {10, 11, 16, 20},
                {23, 30, 34, 60}
        };
        int target = 3;

        if (searchFlattenedBS(matrix, target)) {
            System.out.println("Target found using Flattened Binary Search!");
        } else {
            System.out.println("Target NOT found using Flattened Binary Search.");
        }
    }
}
