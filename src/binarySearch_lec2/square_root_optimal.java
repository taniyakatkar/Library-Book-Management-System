package binarySearch_lec2;

public class square_root_optimal {
    public static int squareroot(int n){
        if(n==0 || n==1)
            return n;

        int start=1, end=n, ans=0;


        while(start<=end){
            int mid=(start+end)/2;

            if (mid==n/mid){
                return mid;
            }else if(mid < n/mid){
                ans=mid;
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int n=25;
        System.out.println(squareroot(n));
    }
}
