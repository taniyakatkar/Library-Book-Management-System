package arraysMedium;

public class buy_and_sell_brute {
        public static void main(String[] args) {
            int arr[] = {7,1,5,3,6,4};
            int maxPro = maxProfit(arr);
            System.out.println("Max profit is: " + maxPro);
        }

        static int maxProfit(int[] arr) {
            int maxPro = 0;
            for (int i = 0; i < arr.length; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[j] > arr[i]) {
                        int diff=arr[j] - arr[i];
                        maxPro = Math.max(diff, maxPro);
                    }
                }
            }
            return maxPro;
        }
    }



