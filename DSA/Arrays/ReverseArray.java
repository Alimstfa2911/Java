// Reverse array


class ReverseArray {


//  Approach 1: Two pointers

    public static void reverse(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }


// Approach 2 : Recursion

    public static void reverseRec(int arr[], int left, int right) {
        if(left >= right) return;

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        reverseRec(arr, left + 1, right - 1);
    }

    public static void main(String args[]) {
        int arr[] = {1, 2, 3, 4, 5};
        reverseRec(arr, 0, arr.length - 1);
        for(int num : arr) {
            System.out.print(num + " ");
        }
    }
}


