package binarySearch_lec2;

public class m_Bouquets_optimal {
    public static  boolean canMake(int[] bloom, int day, int m, int k){
        int consecutive=0;
        int bouquets=0;
        for (int i = 0; i < bloom.length; i++) {

            // If flower blooms on or before this day → it is usable
            if (bloom[i] <= day) {
                consecutive++;     // increase consecutive count

                // If we got k flowers together → make 1 bouquet
                if (consecutive == k) {
                    bouquets++;     // bouquet made
                    consecutive = 0; // reset for next bouquet
                }
            }
            else {
                // if flower not bloomed → break the sequence
                consecutive = 0;
            }
        }

        return bouquets >= m;  // return true if enough bouquets formed
    }

    public static int minDays(int[] bloomDay, int m, int k){
        // If total flowers < needed flowers, impossible
        if ((long) m * k > bloomDay.length) return -1;

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        // Step 1: Find min and max values in bloomDay
        for (int day : bloomDay) {
            low = Math.min(low, day);
            high = Math.max(high, day);
        }

        int ans = -1;

        // Step 2: Binary Search on Days
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canMake(bloomDay, mid, m, k)) {
                ans = mid;       // possible, try smaller day
                high = mid - 1;
            } else {
                low = mid + 1;   // not possible, need bigger day
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        int[] bloomDay={7,7,7,7,13,11,12,7};
        int m=2;
        int k=3;
        int ans= minDays(bloomDay,m,k);
        System.out.println(ans);
    }
}
