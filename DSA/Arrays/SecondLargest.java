import java.util.*;

public class SecondLargest {

    //  Approach -1 t.c - n(logn)

    public static int secondLargest(int[] arr) {
        Arrays.sort(arr);
        return arr[arr.length - 2];
    }

    // Approach -2 t.c -> n

    public static int secondLargestByLinear(int[] arr) {
        int first = Integer.MIN_VALUE, second = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num <first) {
                second = num;
            }
        }

        return second;
    }

    public static void main(String args[]) {
        int[] arr = {11, 3, 44, 55, 64, 34, 56, 71, 1, 0, 100, 67, 99};
        System.out.println("Second Largest by linear search: " + secondLargestByLinear(arr));
    }
}