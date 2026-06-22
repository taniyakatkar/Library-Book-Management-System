package Revision;

public class Second_largest_optimal {
    static int secondLargest(int[] arr){
        int largest=arr[0];
        int slargest= -1;
        for (int i=0; i< arr.length;i++){
            if (arr[i]> largest){
                largest=arr[i];
            }
        }
        for (int i=0;i< arr.length;i++){
            if (arr[i]> slargest && arr[i]!= largest){
                slargest=arr[i];
            }
        }
        return slargest;
    }
    public static void main(String[] args) {
        int[] arr={2,5,1,3,0};
        System.out.println(secondLargest(arr));
    }
}
