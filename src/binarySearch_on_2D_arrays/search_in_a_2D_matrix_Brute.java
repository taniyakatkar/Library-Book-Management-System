package binarySearch_on_2D_arrays;

public class search_in_a_2D_matrix_Brute {
    public static boolean search(int[][] arr,int target){
        int n=arr.length;
        int m=arr[0].length;

        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if (arr[i][j]==target){
                    return true;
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
        int target=3;

        System.out.println(search(arr,target));
    }
}
