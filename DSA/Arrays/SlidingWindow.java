public class SlidingWindow {

    public static void main(String args[]) {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        int n = nums.length;
        int[] result = new int[n - k + 1];

        int max = nums[0];
        for (int i = 1; i < k; i++) {
            max = Math.max(max, nums[i]);
        }
        result[0] = max;

        for (int i = k; i < n; i++) {
            if (nums[i - k] == max) {
                max = nums[i - k + 1];
                for (int j = i - k + 1; j <= i; j++) {
                    max = Math.max(max, nums[j]);
                }
            } else {
                
                max = Math.max(max, nums[i]);
            }

            result[i - k + 1] = max;
        }

        System.out.println("Sliding window Maximum:");
        for (int x : result) {
            System.out.print(x + " ");
        }
    }
}
