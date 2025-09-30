import java.util.*;

public class CountOccurences {

    static void countOccur(int[] arr) {
        HashMap<Integer, Integer> count = new HashMap<>();

        for (int num : arr) {
            if(!count.containsKey(num)) {
                count.put(num, 1);
            }else {
                count.put(num, count.get(num) + 1);
            }
        }

        for (Integer key : count.keySet()) {
            System.out.println(key + " occurs " + count.get(key));
        }
    }

    public static void main(String args[]) {
        int[] arr = {2, 3, 5, 4, 1, 2, 3, 4, 5};
        countOccur(arr);

    }
}