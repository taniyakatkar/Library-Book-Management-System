package arraysMedium;

import java.util.HashMap;

public class two_sum_better {
    public static int[] twoSum(int n,int[] arr, int target){
         int[] ans= new int[2];
         ans[0]=ans[1]=-1;
        HashMap<Integer,Integer> map= new HashMap<>();
        for (int i=0;i<n;i++){
            int num=arr[i];
            int minus=target-num;
            if (map.containsKey(minus)){
                ans[0]=map.get(minus);
                ans[1]=i;
                return ans;
            }
            map.put(arr[i],i);
        }
        return ans;
    }
    public static void main(String[] args) {

        int[] arr = {2, 6, 5, 8, 11};
        int n = arr.length;
        int target = 14;
        int[] ans = twoSum(n, arr, target);
        System.out.println("This is the answer: [" + ans[0] + ", "
                + ans[1] + "]");

    }
}
