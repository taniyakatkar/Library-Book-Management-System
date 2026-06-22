package Sliding_Window_and_Two_pointer;

public class max_consecutive_ones_brute {
    public static int longConsecutive(int[] arr,int k){
        int maxlen=0;
        for (int i=0;i< arr.length; i++){
            int zeros=0;
            for (int j=i;j< arr.length;j++){
                if (arr[j]==0){
                    zeros++;
                }
                if (zeros>k){
                    break;
                }
                maxlen=Math.max(maxlen,j-i+1);
            }
        }
        return maxlen;
    }
    public static void main(String[] args) {
        int[] arr={1,0,1,1,0};
        int k=1;
        System.out.println(longConsecutive(arr,k));
    }
}
