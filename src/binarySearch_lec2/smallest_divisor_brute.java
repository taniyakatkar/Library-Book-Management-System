package binarySearch_lec2;

public class smallest_divisor_brute {
    public static int minDivisor( int[] arr, int threshold){
        int n= arr.length;

        //Find the max element in the arr
        int max=arr[0];
        for (int num: arr){
            max=Math.max(max, num);
        }
        // Trying all the possible divisors from 1 to max
        for (int d=1; d<=max; d++){
            int sum=0;
            for (int i=0; i<n; i++){
                sum+= (int) Math.ceil((double) arr[i]/d);
            }
            if(sum<= threshold){
                return d;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr={1,2,5,9};
        int threshold=6;
        int ans= minDivisor(arr, threshold);
        System.out.println(ans);
    }
}
