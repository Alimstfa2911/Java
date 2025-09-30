// Two Sum

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

    // Approach - 1 Two pointer

    static int[] twoSum(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while ( left <= right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                return new int[]{arr[left], arr[right]};
            } else if( sum > target) {
                right--;
            } else {
                left++;
            }
        }

        return new int[]{-1, -1};
    }

    // Approach - 2 Binary

    static int[] binarySum(int[] arr, int target) {

        for (int i = 0; i< arr.length; i++) {
            int complement = target - arr[i];

            int index = Arrays.binarySearch(arr, i+1, arr.length, complement);
            if (index > i) {
                return new int[]{i, index};
             }
        }

        return new int[]{-1, -1};
    }

    // Approach - 3 Hashmap

    static int[] twoSumMap(int[] arr, int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if( mp.containsKey(complement)) {
                return new int[]{mp.get(complement), i};
            }

            mp.put(arr[i], i);
        }
        return new int[]{-1, -1}; 

    }

    public static void main(String args[]) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int target = 0;

        // int[] res = twoSum(arr, target);

        // int[] res = binarySum(arr, target);

        int[] res = twoSumMap(arr, target);

        for (int num : res) {
            System.out.print(num + " ");
        }
    }
}