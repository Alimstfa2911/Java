import java.util.*;

public class LinearSearch {
    public static void main(String args[]) {
        int[] arr = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
        int target = 40;

        boolean found = false;

        for (int num : arr) {
            if (num == target) {
                System.out.println("Found " + target);
                found = true;
                break;
            }
        }   

        if(!found) {
            System.out.println(target + " not found");
        }
    }
}