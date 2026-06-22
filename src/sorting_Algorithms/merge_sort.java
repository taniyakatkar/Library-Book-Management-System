package sorting_Algorithms;

public class merge_sort {

    public static void mergesort(int[] arr,int low,int high){
        if (low < high) {
            int mid = (low + high) / 2;

            // Recursively sort the left half
            mergesort(arr, low, mid);

            // Recursively sort the right half
            mergesort(arr, mid + 1, high);

            // Merge the two halves
            merge(arr, low, mid, high);
        }
    }

    public static void merge (int[]arr,int low,int mid, int high){
        int n = high - low + 1;
        int[] temp = new int[n];

        int left = low;
        int right = mid + 1;
        int k = 0;

        // Compare and merge
        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) {
                temp[k] = arr[left];
                k++; left++;
            } else {
                temp[k] = arr[right];
                k++; right++;
            }
        }

        // Copy remaining elements from left half
        while (left <= mid) {
            temp[k] = arr[left];
            k++; left++;
        }

        // Copy remaining elements from right half
        while (right <= high) {
            temp[k] = arr[right];
            k++; right++;
        }

        // Copy temp back into original array
        for (int i = 0; i < n; i++) {
            arr[low + i] = temp[i];
        }
    }

    public static void main(String[] args) {
        int[] arr={3,2,5,4,1,3};

        System.out.println("Before Sorting");
        for (int i=0;i< arr.length;i++) {
            System.out.print(arr[i]);
        }
            mergesort(arr,0,arr.length-1);

            System.out.println();

        System.out.println("After Sorting");
            for (int i=0;i< arr.length;i++){
                System.out.print(arr[i]);
            }
    }
}
