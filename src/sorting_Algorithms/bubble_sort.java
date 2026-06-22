package sorting_Algorithms;

public class bubble_sort {
    public static void bubblesort(int[]arr){
        int n= arr.length;
        for(int i=0;i<n-1;i++){
            int didswap=0;
            for (int j=0;j<n-1-i;j++){
                if (arr[j]>arr[j+1]){
                    //swap
                    int temp=arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]=temp;
                    didswap=1;
                }
            }
            if(didswap==0){
                break;
            }

        }
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        bubblesort(arr);
        for (int num:arr) {
            System.out.print(num+" ");
        }
    }
}
