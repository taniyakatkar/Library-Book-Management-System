package Stack_and_Queues;
import java.util.Arrays;
public class next_Smallest_Number_Brute {
    public static int[] NextGreatestNumber(int[] arr){
        int n= arr.length;
        int[] ans= new int[n];
        Arrays.fill(ans, -1);

        // Traverse each element in the array
        for (int i = 0; i < n; i++) {
            int curr = arr[i];

            // Look ahead to find the next smaller element
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < curr) {
                    // Store and break on finding the smaller element
                    ans[i] = arr[j];
                    break;
                }
            }
        }

        // Return the answer array
        return ans;
    }


    public static void main(String[] args) {
        int[] arr={4,8,5,2,25};
        int[] sol= NextGreatestNumber(arr);
        System.out.println(Arrays.toString(sol));
    }
}
