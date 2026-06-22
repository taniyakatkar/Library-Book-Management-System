package arraysMedium;

public class two_sum_brute_force {
    public static int[] twosum(int[] arr,int target,int n){
        int[] ans = new int[2];
        ans[0]=ans[1]=-1;
        for (int i=0;i<n;i++){
            for (int j=i+1;j<n;j++){
                if (arr[i]+arr[j]==target){
                    ans[0]=i;
                    ans[1]=j;

                    return ans;
                }
            }
        }
            return ans;
    }
    public static void main(String[] args) {
        int[] arr={2,6,5,8,11};
        int target=14;
        int n= arr.length;
        int [] x=twosum(arr,target,n);
        for (int val:x) {
            System.out.print(val+" ");
        }
    }
}
