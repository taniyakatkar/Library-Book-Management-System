package Revision;

import java.util.HashSet;

public class remove_duplicates_from_sorted_array_hash {
    public static void main(String[] args) {
        int[] arr={1,1,2,2,2,3,3,5,5,4,6,7,8,9};

        HashSet<Integer> set= new HashSet<>();

        for (int num: arr){
            set.add(num);
        }
        for (int num: set){
            System.out.println(set);
        }
    }
}
