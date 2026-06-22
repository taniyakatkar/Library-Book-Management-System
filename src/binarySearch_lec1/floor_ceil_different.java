package binarySearch_lec1;

public class floor_ceil_different {
    public static int findFloor(int [] arr,int x,int n){
        int low=0;
        int high=n-1;
        int floor=-1;

        while(low<high){
            int mid=(low+high)/2;
            if(arr[mid]==x){
                return arr[mid];
            } else if (arr[mid]<x) {
                floor=arr[mid];
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return floor;
    }
    public static int findCeil(int [] arr,int x,int n){
        int low=0;
        int high=n-1;
        int ceil=-1;

        while(low<high){
            int mid=(low+high)/2;
            if(arr[mid]==x){
                return arr[mid];
            } else if (arr[mid]<x) {
                low=mid+1;
            }else{
                ceil=arr[mid];
                high=mid-1;
            }
        }
        return ceil;
    }
    public static void main(String[] args) {
        int[] arr={2, 4, 6, 8, 10, 12};
        int x=6;
        int n= arr.length;

        int floor = findFloor(arr, x, n);
        int ceil = findCeil(arr, x, n);

        System.out.println("Floor of " + x + " = " + floor);
        System.out.println("Ceil of " + x + " = " + ceil);

    }
}
