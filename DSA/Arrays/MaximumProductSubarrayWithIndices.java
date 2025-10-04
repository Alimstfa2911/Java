public class MaximumProductSubarrayWithIndices {

    static void MaximumProductSubarray(int[] nums) {
        int n = nums.length;

        int maxEndingHere = nums[0];
        int minEndingHere = nums[0];
        int maxSoFar = nums[0];

        int start = 0, end = 0;
        int tempStart = 0;

        for (int i = 1; i < n ; i++) {
            int curr = nums[i];
            int tempMax = maxEndingHere;

            if (curr > curr * maxEndingHere && curr > curr * minEndingHere) {
                maxEndingHere = curr;
                minEndingHere = curr;
                tempStart = i;
            } else {
                maxEndingHere = Math.max(curr, Math.max(curr * maxEndingHere, curr * minEndingHere));
                minEndingHere = Math.min(curr, Math.min(curr * tempMax, curr * minEndingHere));
            }

            if (maxEndingHere > maxSoFar) {
                maxSoFar = maxEndingHere;
                start = tempStart;
                end = i;
            }
        }

        for (int i = start; i<=end ; i++) {
            System.out.print(nums[i] + " ");
        }
    }

    public static void main(String args[]) {
        int[] nums = {2, 3, -2, 4};
        MaximumProductSubarray(nums);
    }
}