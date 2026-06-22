package arrayseasy;

public class rotate_the_array_by_d_elements {
    public static void Rotatetoright(int[] arr,int n,int d){
        if (n == 0)
            return;
        d = d % n;
        if (d > n)
            return;
        //Creating a temp array to store the elements [1,2]
        int temp[]=new int[d];
        for (int i=0;i<d;i++){
            temp[i]=arr[i];
        }
        //shifting the remaining array i.e [3,4,5,6,7]
        for (int i=d;i<n;i++){
            arr[i-d]=arr[i];
        }
        //putting the temp elements in last i.e 1,2 in main array
        for(int i=n-d;i<n;i++){
            arr[i]=temp[i-(n-d)];
        }

    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        int d=2;
        int n=7;
        Rotatetoright(arr, n, d);
        System.out.println("After Rotating the elements to right ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");



        }
    }
}
