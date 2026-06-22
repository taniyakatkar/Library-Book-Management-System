package arrayseasy;

public class second_Smallest_Largest_better {
    public static void main(String[] args) {
        int[] arr={1,2,4,7,7,5};
        int n=arr.length;
        //Finding largest number
        int largest=arr[0];
        for (int i=1;i<n;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        //find second largest number
        int slargest=-1;
        for (int i = 0; i<n; i++){
            if(arr[i]>slargest && arr[i]!=largest){
                slargest=arr[i];
            }
        }
        System.out.println(slargest);

        //finding Smallest number
        int smallest=arr[0];
        for (int i=1;i<n;i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        //find second Smallest number
        int ssmallest=-1;
        for (int i = 0; i<n; i++){
            if(arr[i]<ssmallest && arr[i]!=smallest){
                ssmallest=arr[i];
            }
        }
        System.out.println(ssmallest);
    }
}
