package arrayseasy;

public class rotate_array_by_k_reversal_method {
    public static void reverse(int[] arr, int start, int end) {
            while (start < end) {
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;
                start++;
                end--;
            }
        }

        public static void rotateRightByD(int[] arr, int n, int d) {
            if (n == 0 || d == 0) return;

            d = d % n; // In case d > n

            // Step 1: Reverse last d elements
            reverse(arr, 0, d-1);

            // Step 2: Reverse first n-d elements
            reverse(arr, d, n - 1);

            // Step 3: Reverse the entire array
            reverse(arr, 0, n - 1);
        }

        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 4, 5, 6, 7};
            int d = 3;
            int n = arr.length;

            rotateRightByD(arr,n, d);
            System.out.println("After rotating to the right by " + d + " positions:");
            for (int num : arr) {
                System.out.print(num + " ");
            }
        }
    }

