package binarySearch_on_2D_arrays;

public class count_max_1s_in_row_brute {
    public static int max_ones(int[][] arr){
        int n= arr.length;
        int m=arr[0].length;

        int maxCount=0;
        int maxIndex=-1;

        for (int i=0;i<n;i++){
            int count=0;
            for (int j=0; j<m;j++){
                if (arr[i][j]==1){
                    count++;
                }
            }
            if (count> maxCount){
                maxCount=count;
                maxIndex=i;
            }
        }
        return maxIndex;
    }
    public static void main(String[] args) {
        int[][] arr={
                {0, 0, 1, 1},
                {0, 1, 1, 1},
                {0, 0, 0, 1},
                {1, 1, 1, 1}
        };
        int ans= max_ones(arr);
        System.out.println("The max 1's index is : " +ans);
    }
}
