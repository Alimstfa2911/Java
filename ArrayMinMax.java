
public class ArrayMinMax {
    public static void main(String args[]) {
        int arr[] = { 12, 5, 4, 7, 6, 8, 9, 10, 11, 3, 2, 1 };

        int min = arr[0];
        int max = arr[0];

        for (int num : arr) {
            if(num < min) min = num;
            if(num > max) max = num;
        }

        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
    }
}

