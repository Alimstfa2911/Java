import java.util.HashSet;
import java.util.Set;

public class FindDuplicates {

    static int findDuplicates(int[] arr) {
        Set<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (set.contains(num)) {
                return num;
            }
            set.add(num);
        }

        return -1;
    }

    static int findDuplicatesFloyd(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while ( slow != fast );

        slow = nums[0];
        while ( slow != fast ) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String args[]) {

        int[] arr = {1, 3, 4, 2, 2};
        System.out.println("Duplicates using HashSet : " + findDuplicates(arr));
        System.out.println("Duplicates using FLoyd's : " + findDuplicatesFloyd(arr));
    }
}