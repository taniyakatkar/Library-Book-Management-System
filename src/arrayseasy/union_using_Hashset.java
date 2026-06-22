package arrayseasy;
import java.util.ArrayList;
import java.util.HashSet;
public class union_using_Hashset {
    public static ArrayList<Integer> find_union(int[] arr1, int[] arr2,int n, int m){
        HashSet<Integer> s=new HashSet<>();
        ArrayList<Integer> union= new ArrayList<>();

        for (int i=0;i<n;i++){
            s.add(arr1[i]);
        }
        for (int i=0;i<m;i++){
            s.add(arr2[i]);
        }
        for (int x:s) {
            union.add(x);
        }
        return union;
    }
    public static void main(String[] args) {
        int n=10, m=7;
        int arr1[]= {1,2,3,4,5,6,7,8,9,10};
        int arr2[]={2,3,4,4,5,11,12};
        ArrayList<Integer> union=find_union(arr1,arr2,n,m);
        System.out.println("The Union of arr1 and arr2 is :");
        for (int val:union) {
            System.out.print(val+" ");
        }

    }
}
