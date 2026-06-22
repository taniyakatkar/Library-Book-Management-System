package binarySearch_lec2;

public class square_root_BF {
    public static int squareroot(int n){
        if(n==0 || n==1)
            return n;

            int ans=1;
            for(int i=1; i*i<=n; i++){
                ans=i;
            }

        return ans;
    }
    public static void main(String[] args) {
        int n=25;
        System.out.println(squareroot(n));
    }
}
