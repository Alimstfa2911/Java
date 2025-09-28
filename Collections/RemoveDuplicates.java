import java.util.*;

public class RemoveDuplicates {
    public static void main(String args[]) {
        int[] arr = {10, 20, 30, 10, 50, 40, 20, 50};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        TreeSet<Integer> sortedSet = new TreeSet<>();
        for (int num : arr) {
            sortedSet.add(num);
        }

        System.out.println("Array without duplicates : " + set);
        System.out.println("Array in sorted Set : " + sortedSet);
    }
}