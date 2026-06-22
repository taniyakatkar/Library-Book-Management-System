package Revision;

public class largest_element_in_array_optimal {
    static int Largest(int[] arr){
        int max=arr[0];
        for (int i=0; i<arr.length;i++){
            if (arr[i]> max){
                max=arr[i];
            }
        }
        return max;
    }

    static int minimum(int [] arr){
        int min=arr[0];
        for (int i=0;i< arr.length;i++){
            if (arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
    public static void main(String[] args) {
        int[] arr={2,5,1,3,0,-1,-4};
        System.out.println(Largest(arr));
        System.out.println(minimum(arr));
    }
}
