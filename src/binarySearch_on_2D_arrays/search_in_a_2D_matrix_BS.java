package binarySearch_on_2D_arrays;

public class search_in_a_2D_matrix_BS {
    public static boolean search(int[][] arr, int target){
        int n=arr.length;
        int m=arr[0].length;

        for (int i=0;i<n;i++){
            int low=0, high=m-1;

            while (low<=high){
                int mid=(low+high)/2;
                if (arr[i][mid]==target){
                    return true;
                }else if (arr[i][mid]<target){
                    low=mid+1;
                }else {
                    high=mid-1;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[][] arr={
                {1,3,5,7},
                {10,11,16,20},
                {23,30,34,60}
        };
        int target=100;

        System.out.println(search(arr,target));
    }
}
