package binarySearch_lec1;

public class binarysearch_Recursive {
    public static int BS(int[] arr, int low, int high, int target) {
        if (low >= high) {
            return -1;  //Base case
        }
        int mid = (low + high) / 2;
        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] > target) {
            return BS(arr, low, mid - 1, target);
        } else return BS(arr, mid + 1, high, target);
    }

    public static void main(String[] args) {
        int[] arr = {3, 4, 6, 7, 9, 12, 16, 17};
        int target = 16;
        int n = arr.length;
        int result = BS(arr, 0, n, target);
        if (result != -1) {
            System.out.println("Element found: " + result);
        } else System.out.println("Not found");
    }
}
