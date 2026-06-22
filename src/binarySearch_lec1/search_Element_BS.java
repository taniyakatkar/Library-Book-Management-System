package binarySearch_lec1;

public class search_Element_BS {
    public static int searchElement(int [] arr, int n){
        int low=0, high=n;

        while(low<high){
            int mid=(low+high)/2;
            if (mid%2==1) mid--;

            if (arr[mid]==arr[mid+1]){
                low=mid+2;
            }else{
                high=mid;
            }
        }
        return arr[low];
    }
    public static void main(String[] args) {
        int [] arr={1,1,2,2,3,4,4,};
        int n= arr.length;
        System.out.println(searchElement(arr,n));
    }
}
