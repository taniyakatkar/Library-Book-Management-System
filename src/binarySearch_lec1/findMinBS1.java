package binarySearch_lec1;

public class findMinBS1 {
    public static int findMin(int[] arr,int n){
        int low=0;
        int high=n-1;

        if (low<=high){
            int mid=(low+high)/2;
            if (arr[mid]>arr[high]){
                low=mid+1;
            }else{
                high=mid;
            }
        }
        return arr[low];
    }
    public static void main(String[] args) {
        int[] arr={4,5,6,7,0,1,2};
        int n= arr.length;

        System.out.println(findMin(arr,n));
    }
}
