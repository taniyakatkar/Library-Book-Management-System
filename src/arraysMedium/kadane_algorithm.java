package arraysMedium;

public class kadane_algorithm {
    public static int maxSubarraySum(int[] arr, int n) {
        int maxi = arr[0];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            if (sum > maxi) {
                maxi = sum;
            }

            // If sum < 0: discard the sum calculated
            if (sum < 0) {
                sum = 0;
            }
        }

        return maxi;
    }

    public static void main(String[] args) {
        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        int n = arr.length;
        int maxSum = maxSubarraySum(arr, n); // Changed from long to int
        System.out.println("The maximum subarray sum is: " + maxSum);
    }
}

