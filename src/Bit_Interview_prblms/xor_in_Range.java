package Bit_Interview_prblms;

public class xor_in_Range {
    static int XorTill_n(int n){
        if (n%4==0) return n;
        if (n%4==1) return 1;
        if (n%4==0) return n+1;
        return 0;
    }
    static int XorFromLtoR(int L, int R){
        return XorTill_n(L-1) ^ XorTill_n(R);
    }
    public static void main(String[] args) {
        int L=4;
        int R=7;
        System.out.println(XorFromLtoR(L,R));
    }
}
