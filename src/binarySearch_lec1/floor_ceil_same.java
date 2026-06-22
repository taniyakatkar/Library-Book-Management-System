package binarySearch_lec1;

public class floor_ceil_same {
    public static int[] floorceil(int[] arr,int x,int n){
        int low=0, high=n-1;
        int floor=-1;
        int ceil=-1;

        while (low<=high){
            int mid=(low+high)/2;
            if (arr[mid]==x){
               return new int[]{arr[mid], arr[mid]};
            }else if(arr[mid]<x){
                floor=arr[mid];
                low=mid+1;
            }else{
                ceil=arr[mid];
                high=mid-1;
            }
        }
        return new int[]{floor,ceil};
    }
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10, 12};
        int x = 5;
        int n= arr.length;

        int[] result= floorceil(arr,x,n);

        System.out.println("Floor of " + x + " = " + result[0]);
        System.out.println("Ceil of " + x + " = " + result[1]);
    }
}
