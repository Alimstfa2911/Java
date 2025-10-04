// Sliding window for positive numbers

import java.util.HashMap;

public class SubarrayWithGivenSum {

    static void subarraySumPositive(int[] arr, int k) {
        int left = 0, sum = 0;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            while (sum > k && left <= right) {
                sum -= arr[left];
                left++;
            }

            if (sum == k) {
                System.out.println("Subarray found from index : " +left + " to " + right);
                return;
            }
        }
        System.out.println("No subarray with sim " + k);
    }

    static void subarrayWithGivenSumHash(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

       int prefixSum = 0;
       
       for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];

            if (prefixSum == k) {
                System.out.println("Subarray found from index 0 to " + i);
                return;
            }

            if (map.containsKey(prefixSum - k)) {
                System.out.println("Subarray found from index " + (map.get(prefixSum - k) + 1) + " to " + i);
                return;
            }

            map.put(prefixSum, i);
       }

       System.out.println("No subarray with sum " + k);
    }

    public static void main(String args[]) {
        // int[] arr = {1, 4, 20, 3, 10, 5};
        // int k = 33;
        // subarraySumPositive(arr, k);

        int[] arr = {10, 2, -2, -20, 10};
        int k = -10;
        subarrayWithGivenSumHash(arr, k);
    }
}