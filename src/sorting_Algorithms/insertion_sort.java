package sorting_Algorithms;

public class insertion_sort {
    public static void insertsort(int[] arr){
        int n= arr.length;
        for(int i=0;i<n;i++) {
            int j = i;
            while (j > 0 && arr[j-1] > arr[j]){
                int temp=arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;

                j--;
            }
        }
    }
    public static void main(String[] args) {
        int[] arr={14,9,15,12,6,8,13};
        insertsort(arr);
        for (int num:arr) {
            System.out.print(num+" ");
        }
    }
}
