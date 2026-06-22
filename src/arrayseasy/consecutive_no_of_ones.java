package arrayseasy;

public class consecutive_no_of_ones {
    public static int findconsecutive(int []arr,int n){
        int count=0;
        int max=0;
        for (int i=0;i<n;i++){
            if(arr[i]==1){
                count++;
            }else{
                count=0;
            }
            max=Math.max(count,max);
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr={1,0,1,1,1,1,0,0,0,1,1};
        int n= arr.length;
        int ans=findconsecutive(arr,n);
        System.out.println(ans);
    }
}
