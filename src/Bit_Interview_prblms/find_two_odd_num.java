package Bit_Interview_prblms;

public class find_two_odd_num {
    static void findTwoOdd(int[] arr) {

        int xorAll = 0;

        for (int num : arr) {
            xorAll ^= num;
        }

        int rmsb = xorAll & (-xorAll);

        int x = 0, y = 0;

        for (int num : arr) {
            if ((num & rmsb) != 0)
                x ^= num;
            else
                y ^= num;
        }

        System.out.println(x + " " + y);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 1, 4};
        findTwoOdd(arr);
    }
}
