package Revision;

public class second_largest_element_optimal_recursive {
    static int secondLargest(int[] arr){
        int max=arr[0];
        int slargest=-1;
        for (int i=0; i< arr.length;i++){
            if (arr[i]>max){
                slargest=max;
                max=arr[i];
            }else {
                if (arr[i]> slargest && arr[i]!=max){
                    slargest=arr[i];
                }
            }
        }
        return slargest;
    }
    public static void main(String[] args) {
        int[] arr={2,5,1,3,0};
        System.out.println(secondLargest(arr));
    }
}
