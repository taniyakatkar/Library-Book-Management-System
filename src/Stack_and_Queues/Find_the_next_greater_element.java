
package Stack_and_Queues;
import java.util.Arrays;
import java.util.Stack;
public class Find_the_next_greater_element {
    // Function to find next greater elements
    public static int[] nextGreater(int[] nums) {
        // Stack to store elements
        Stack<Integer> st = new Stack<>();

        // Result array of same size
        int n = nums.length;
        int[] res = new int[n];

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Pop all smaller or equal elements
            while (!st.isEmpty() && st.peek() <= nums[i]) {
                st.pop();
            }

            // If stack is empty, no greater element
            if (st.isEmpty())
                res[i] = -1;
            else
                res[i] = st.peek();

            // Push current element
            st.push(nums[i]);
        }

        // Return the result
        return res;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 2, 10};
        int[] sol=nextGreater(nums);
        System.out.println(Arrays.toString(sol));
    }
}



