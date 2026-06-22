package Bit_Interview_prblms;

public class count_num_to_flip {
    static int countFlips(int A, int B) {
        int x = A ^ B;
        int count = 0;

        while (x != 0) {
            x = x & (x - 1); // remove rightmost set bit
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        int A = 29, B = 15;
        System.out.println(countFlips(A, B)); // 2
    }
}
