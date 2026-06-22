package arrayseasy;

public class check_array_sorted {
    public static boolean isSortedAscending(int[] arr,int n){
        for (int i = 1; i <n; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
    public static boolean isSortedDescending(int[] arr,int n){
        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int[] arr={3,4,5,1,2};
        int n= arr.length;

        if (isSortedAscending(arr,n)) {
            System.out.println("Array is sorted in ascending order.");
        } else if (isSortedDescending(arr,n)) {
            System.out.println("Array is sorted in descending order.");
        } else {
            System.out.println("Array is not sorted.");
        }
    }
}
