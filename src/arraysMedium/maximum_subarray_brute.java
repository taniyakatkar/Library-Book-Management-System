package arraysMedium;

public class maximum_subarray_brute {
    public static int maxsub(int[] arr,int n){
        int max=Integer.MIN_VALUE;

        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                int sum=0;
                for (int k=i;k<=j;k++){
                    sum+=arr[k];
                }
                max=Math.max(max,sum);
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr={1,2,3};
        int n= arr.length;
        int ans=maxsub(arr,n);
        System.out.println(ans+" ");
    }
}
