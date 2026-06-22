package arrayseasy;

public class largest_element_Recursive_approach {

    // Recursive function to find the maximum
    public static int recursive(int[] arr, int n) {
        // Base case
        if (n == 1) {
            return arr[0];
        }

        // Get the maximum of the rest
        int maxOfRest = recursive(arr, n - 1);

        // Compare last element with max of the rest
        return Math.max(arr[n - 1], maxOfRest);
    }

    public static void main(String[] args) {
        int[] arr = {1, 6, 7, 8, 9, 5, 47, 75};

        int max = recursive(arr, arr.length);  // Store the result

        System.out.println("The largest element is: " + max);
    }
}

