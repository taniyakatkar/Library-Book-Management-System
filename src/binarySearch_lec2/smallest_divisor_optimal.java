package binarySearch_lec2;

public class smallest_divisor_optimal {
    public static boolean canMake(int[] arr, int divisor, int threshold){
        int sum=0;
        for (int n : arr) {
            sum += (n + divisor - 1) / divisor;  // ceil
        }
        return sum <= threshold;
    }
    public static int minDivisor(int[] arr, int threshold){
        //Find the max element in the arr
        int max=arr[0];
        for (int num: arr){
            max=Math.max(max, num);
        }
        int low=1;
        int high=max;
        int ans=-1;

        while(low<=high){
            int mid=(low+high)/2;

            if (canMake(arr, mid, threshold)) {
                ans=mid;
                high=mid-1;

            }else{
                low=mid+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr={1,2,5,9};
        int threshold=6;
        int ans= minDivisor(arr, threshold);
        System.out.println(ans);
    }
}
