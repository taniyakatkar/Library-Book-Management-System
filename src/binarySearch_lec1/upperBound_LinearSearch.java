package binarySearch_lec1;

public class upperBound_LinearSearch {
    public static int upperbound(int[] arr,int n,int x){
        for (int i=0;i<n;i++){
            if(arr[i]>x) {
                return i;
            }
        }
        return n;
    }
    public static void main(String[] args) {
        int [] arr={ 3,5,8,15,19};
        int n=5;
        int x=9;
        int idx=upperbound(arr,n,x);
        System.out.println(idx);
    }
}
