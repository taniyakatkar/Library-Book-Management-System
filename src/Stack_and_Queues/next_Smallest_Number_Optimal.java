package Stack_and_Queues;

import java.util.*;
import java.util.Stack;

public class next_Smallest_Number_Optimal {
    public static int[] NextSmallestNumber(int[] arr){
        int n= arr.length;
        Stack< Integer> st= new Stack<>();
        int [] ans= new int[n];
        Arrays.fill(ans, -1);

        for (int i=n-1; i>=0; i--){
            while (!st.isEmpty() && st.peek()>= arr[i]){
                st.pop();
            }
            if (!st.isEmpty()){
                ans[i]=st.peek();
            }
            st.push(arr[i]);
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr={4,8,5,2,25};
        int[] sol= NextSmallestNumber(arr);
        System.out.println(Arrays.toString(sol));
    }
}
