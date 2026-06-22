package binarySearch_lec1;

public class binarysearch {
    public static int iterativeBS(int [] arr,int n,int target){
        int low=0;
        int high=n;

        while(low<=high){
            int mid=(low+high)/2;
            if (arr[mid]==target) return mid;
            else if (target> arr[mid]) low=mid+1;
            else  high=mid-1;
        }
        return -1;
    }
    public static void main(String[] args) {
        int [] arr={3,4,6,7,9,12,16,17};
        int target=16;
        int n= arr.length;
         int result=iterativeBS(arr,n,target);
        System.out.println(result);
    }
}
