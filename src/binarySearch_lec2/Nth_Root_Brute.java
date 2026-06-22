package binarySearch_lec2;

public class Nth_Root_Brute {
    static int NthRootBrute(int n, int m) {
        int ans = -1;
        for (int i = 1; i <= m; i++) {
            long power = 1;
            for (int j = 1; j <= n; j++) {
                power *= i;
            }
            if (power == m) return i;
            if (power > m) break;
            ans = i;
        }
        return -1; // floor root
    }

    public static void main(String[] args) {
        int n = 2;
        int m=10;
        System.out.println(NthRootBrute(n,m));
    }
}
