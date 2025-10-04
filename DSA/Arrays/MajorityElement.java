import java.util.HashMap;

public class MajorityElement {

    static int majorityELement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int n = nums.length;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) > n / 2) {
                return num;
            }
        }
        return -1;
    }

    static int majorityMoore(int[] nums) {

        int count = 0, candidate = 0;

        for (int num : nums) {
            if(count == 0) {
                candidate = num;
            }

            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }

    public static void main(String args[]) {

        int[] nums = {2, 3, 1, 2, 5, 2, 7, 2, 2, 2, 3, 2, 1, 0};

        System.out.println("Majority ELement :" + majorityELement(nums));

        System.out.println("Majority element using moore's :" + majorityMoore(nums));
    }

}