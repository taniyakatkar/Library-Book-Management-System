package arraysMedium;

import java.util.*;

public class RearrangeBySign_brute {
    public static int[] rearrangeArray(int[] nums) {
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();

        // Step 1: Separate the positive and negative numbers
        for (int num : nums) {
            if (num >= 0) {
                pos.add(num);
            } else {
                neg.add(num);
            }
        }

        // Step 2: Merge alternately
        int[] result = new int[nums.length];
        int i = 0;

        for (int j = 0; j < pos.size(); j++) {
            result[i] = pos.get(j);
            i++;
            result[i]= neg.get(j);
            i++;
        }

        return result;
    }

    // Driver Code
    public static void main(String[] args) {
        int[] nums = {3, 1, -2, -5, 2, -4};
        int[] rearranged = rearrangeArray(nums);

        System.out.println(Arrays.toString(rearranged));
    }
}
