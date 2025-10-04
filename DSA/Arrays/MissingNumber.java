public class MissingNumber {

    static int missingNumberSum(int[] nums) {
        int n = nums.length + 1; 
        int total = n * (n+1)/2;
        System.out.println(total);

        int sum = 0;

        for (int i =0; i < n-1 ; i++) {
            sum += nums[i];
        }

        System.out.println(sum);

        return total - sum;

    }

    static int missingNumberXor(int[] nums) {
        int n = nums.length + 1;

        int xor1 = 0;
        for (int i = 1; i <= n; i++) {
            xor1 ^= i;
        }

        int xor2 = 0;
        for (int num : nums) {
            xor2 ^= num;
        }

        return xor1 ^ xor2;
    }

     public static void main(String args[]) {

        int[] nums = {1, 2, 4, 5, 6};
        System.out.println("Missing number (sum formula) : " +  missingNumberSum(nums));

        System.out.println("Missing number (xor formula) : " +  missingNumberXor(nums));
     }
}