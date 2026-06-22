package sorting_Algorithms;

public class quick_sort {

    public static void quicksort(int[] arr, int low, int high) {
        if (low < high) { // ✅ base case check
            int pivotIndex = partition(arr, low, high);
            quicksort(arr, low, pivotIndex - 1);  // Left half
            quicksort(arr, pivotIndex + 1, high); // Right half
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low + 1;
        int j = high;

        while (i <= j) {
            while (i <= high && arr[i] <= pivot) i++;
            while (j >= low + 1 && arr[j] > pivot) j--;

            if (i < j) {
                swap(arr, i, j);
            }
        }

        swap(arr, low, j); // place pivot at correct position
        return j;
    }

    public static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 5, 4, 1, 3};

        System.out.println("Before Sorting:");
        for (int value : arr) {
            System.out.print(value + " ");
        }

        quicksort(arr, 0, arr.length - 1);

        System.out.println("\nAfter Sorting:");
        for (int value : arr) {
            System.out.print(value + " ");
        }
    }
}
