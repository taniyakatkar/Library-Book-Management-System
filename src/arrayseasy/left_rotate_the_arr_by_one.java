package arrayseasy;

public class left_rotate_the_arr_by_one {
    public static void solve(int[] arr, int n){
        int[] temp=new int[n];
        temp[n-1]=arr[0];
        for (int i=1;i<n;i++){
            temp[i-1]=arr[i];
        }
        // Copy temp back to arr
        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }

    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        int n= arr.length;
        System.out.println("Original array: ");
        for (int i=0;i<n;i++){
            System.out.print(arr[i] +" ");
        }
        System.out.println();
        System.out.println("Modified Array: ");
        solve(arr,n);
        for (int i=0;i<n;i++){
            System.out.print(+ arr[i] +" ");
        }

    }
}
