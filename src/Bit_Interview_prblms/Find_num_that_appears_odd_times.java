package Bit_Interview_prblms;

public class Find_num_that_appears_odd_times {
    static int FindOdd(int[]arr ){
        int n=arr.length;
        int xor=0;
        for (int i=0; i<n;i++){
            xor=xor^arr[i];
        }
        return xor;
    }
    public static void main(String[] args) {
        int[] arr= {4, 3, 2, 4, 2, 3, 3};
        System.out.println(FindOdd(arr));
    }
}
