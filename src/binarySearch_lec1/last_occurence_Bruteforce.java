package binarySearch_lec1;

public class last_occurence_Bruteforce {
    public static int last_occurence(int[] arr,int x,int n){
        int result=-1;

        for (int i=0;i<n;i++){
            if (arr[i]==x) {
                result=i;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr={1,2,2,2,3,4,4,5};
        int x=2;
        int n=arr.length;
        int idx=last_occurence(arr,x,n);
        System.out.println("The last occurence of target "+x+" is : "+idx);
    }
}

