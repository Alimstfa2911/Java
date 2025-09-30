//  Roate array by k position 

public class RotateKPosition {

    // Extra array

    static void rotate(int[] arr, int k) {
        int n = arr.length;
        int[] res = new int[n];

        for (int i = 0; i<n; i++) {
            res[(i+k)%n] = arr[i];
        }

        for(int i=0; i<n ;i++) {
            arr[i] = res[i];
        }
    }

    // Reverse methods

    static void reverse(int[] arr, int left, int right) {
        
         while(left <= right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
         }

    }

    static void rotateReverse(int[] arr, int k) {
        int n = arr.length;
        k %= n;

        reverse(arr, 0, n-1);
        reverse(arr, 0, k-1);
        reverse(arr, k, n - 1);

    }



    public static void main(String args[]) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        rotateReverse(arr, 2);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}