package arrayseasy;

public class linear_search {
    public static int search(int[] arr,int num,int n){
        for (int i=0;i<n;i++){
            if (arr[i]==num){
                return arr[i];
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr={1,5,6,9,8,73,65,52};
        int num=65;
        int n= arr.length;
       int a= search(arr,num,n);
        System.out.println(a);
    }
}
