public class MoveZeroEnd {

    static void moveZero(int[] arr) {
        int n = arr.length;
        
        int i = 0;

        for (int j = 0; j<n ; j++) {
            if(arr[j] != 0 ) {
                arr[i++] = arr[j];
            }
        }

        while(i<n) {
            arr[i++] = 0;
        }

        for(int num : arr) {
            System.out.print(num + " ");
        }
        
    }
    
    public static void main(String args[]) {
        int[] arr = {1, 2, 3, 1, 4, 5, 0, 1, 2, 0, 4, 1};
        moveZero(arr);
    }
}