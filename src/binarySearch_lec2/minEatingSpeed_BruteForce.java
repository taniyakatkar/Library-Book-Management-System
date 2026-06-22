package binarySearch_lec2;

public class minEatingSpeed_BruteForce {
    public static int minEating(int[] piles, int h){
        int maxPile=0;
        for (int pile: piles){
            maxPile= Math.max(maxPile,pile);
        }
        for (int k=1;k<=maxPile;k++){
            int hours=0;
            for (int pile:piles){
                hours+=Math.ceil((double)pile/k);
            }
            if (hours<=h){
                return k;
            }
        }
        return maxPile;
    }
    public static void main(String[] args) {
        int[] piles = {3, 6, 7, 11};
        int h = 8;
        System.out.println(minEating(piles,h));
    }
}
