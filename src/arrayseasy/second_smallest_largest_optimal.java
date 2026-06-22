package arrayseasy;

public class second_smallest_largest_optimal {
    public static int secondlargest(int[] arr,int n){
        int largest=arr[0];
        int slargest=-1;
        for (int i=0;i<n;i++){
            if (arr[i]>largest ){
                slargest=largest;
                largest=arr[i];
            } else if (arr[i] != largest && arr[i] > slargest) {
            slargest = arr[i];
        }
        }
        return slargest;
    }
    public static int secondsmallest(int[] arr,int n){
        int smallest=arr[0];
        int ssmallest=Integer.MAX_VALUE;;
        for (int i=1;i<n;i++){
            if (arr[i]<smallest){
                ssmallest=smallest;
               smallest=arr[i];
            } else if (arr[i] != smallest && arr[i] < ssmallest) {
            ssmallest = arr[i];
        }
        }
        return ssmallest;
    }
    public static void main(String[] args) {
        int[] arr={5,5,5,5,5,5};
        int n= arr.length;
        int sl= secondlargest(arr,n);
        int ss= secondsmallest(arr,n);
        System.out.println(sl);
        System.out.println(ss);
    }
}
