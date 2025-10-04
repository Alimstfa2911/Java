import java.util.HashMap;

public class TwoSum {

    public static int[] twoSum(int[] arr, int target) {
        int n = arr.length;

        int i = 0, j = n-1;

        while ( i < j) {
            int sum = arr[i] + arr[j];

            if (sum > target ) {
                j--;
            } else if (sum < target) {
                i++;
            } else {
                return new int[]{i , j};
            }
        }

        return new int[] {-1, -1};
    }

    public static int[] twoSumMap(int[] arr, int target) {
        HashMap<Integer, Integer> hash = new HashMap<>();

        for (int i = 0; i<arr.length; i++) {
            int complement = target - arr[i];

            if (hash.containsKey(complement)) {
                return new int[]{arr[i], complement};
            } else {
                hash.put(arr[i], i);
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String args[]) {
        int[] arr = {1, 2, 2, 3, 4, 5, 5, 6, 7, 8, 8};

        int k = 9;

        // int[] res = twoSum(arr, k);

        int[] res = twoSumMap(arr, k);

        for (int num : res) {
            System.out.print(num + " ");
        }
    }
}