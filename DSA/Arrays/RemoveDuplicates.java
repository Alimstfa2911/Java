import java.util.*;

public class RemoveDuplicates {

    // Approach - 1 Two pointers

    static void removeDuplicates(int[] arr) {
        if (arr.length == 0) return;

        int i = 0;
        for (int j = 1; j < arr.length; j++) {
            if(arr[j] != arr[i]) {
                i++;
                arr[i] = arr[j];
            }
        }
        
        for(int k=0; k<i+1; k++) {
            System.out.print(arr[k] + " ");
        }
    }

    // Using extra space

    static void removeBySet(int[] arr) {
        Set<Integer> set = new LinkedHashSet<>();
        for(int num : arr) {
            set.add(num);
        }

        int i =0;
        for (int num : set) {
            arr[i++] = num;
        }

        for (int num : set) {
            System.out.println(num + " ");
        }
    }

    public static void main(String args[]) {

        int[] arr = {1, 2, 3, 3, 4, 5, 5, 6, 7, 7, 8, 9, 10, 10};

        for (int num : arr) {
            System.out.print(num +" ");
        }
        removeBySet(arr);

    }
}