package Sliding_Window_and_Two_pointer;

public class long_consecutive_optimal{
    public static int longConsecutive(int[] arr, int k){

        int left=0;
        int zerocount=0;
        int maxlen=0;

        for (int i=0;i< arr.length;i++){        // i= right ahe apan directly ithe use kel right bcz as a window use kelay
            if (arr[i]==0){
                zerocount++;
            }
            while (zerocount>k){
                if (arr[left]==0){
                    zerocount--;
                }
                left++;
            }
            maxlen= Math.max(maxlen, i-left+1);
        }
        return maxlen;
    }
    public static void main(String[] args) {
        int[] arr={1,0,1,1,0};
        int k=1;
        System.out.println(longConsecutive(arr,k));
    }
}

