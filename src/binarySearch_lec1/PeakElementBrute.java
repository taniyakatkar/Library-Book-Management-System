package binarySearch_lec1;

public class PeakElementBrute {
    public static int peak_Element(int[] nums, int n){
        // If there's only one element, it's the peak
        if (n == 1) return 0;

        // Check first element
        if (nums[0] > nums[1])
            return 0;

        // Check middle elements
        for (int i = 1; i < n - 1; i++) {
            if (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) {
                return i;
            }
        }

        // Check last element
        if (nums[n - 1] > nums[n - 2])
            return n;

        return -1; // If no peak found (shouldn't happen)
    }
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5};
        int n= nums.length;
        System.out.println(peak_Element(nums,n));
    }
}
