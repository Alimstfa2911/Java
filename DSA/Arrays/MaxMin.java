// Find maximum and minimum

// import java.util.*;

public class MaxMin {

    // Approach - 1 Linear search

    static int max, min;

    public static void linearSearch(int[] arr) {
        max = arr[0];
        min = arr[0];

        for (int num : arr) {
            if(num > max) max = num;
            if(num < min) min = num;
        }

        System.out.println("Maximum : "+ max + " " + "Minimum : " + min);
    }

    // Approach 2 Divide and Conquer

    public static int divideMin(int[] arr, int left, int right) {
    
        if (left == right) {
            return arr[left];
        }

        int mid = left + (right - left) / 2;

        int minLeft = divideMin(arr, left, mid);
        int minRight = divideMin(arr, mid + 1, right);

        return Math.min(minLeft, minRight);
    }

    public static int divideMax(int[] arr, int left, int right) {
    
        if (left == right) {
            return arr[right];
        }

        int mid = left + (right - left) / 2;

        int maxLeft = divideMax(arr, left, mid);
        int maxRight = divideMax(arr, mid + 1, right);

        return Math.max(maxLeft, maxRight);
    }


    public static void main(String args[]) {
        int[] arr = {4, 55, 2, 56, 87, 97, 9, 12, 55};

        for (int num : arr) {
            System.out.println(num + " ");
        }

        System.out.println("Minimum : " + divideMin(arr, 0, arr.length - 1));
        System.out.println("Maximum : " + divideMax(arr, 0, arr.length - 1));

    }
}