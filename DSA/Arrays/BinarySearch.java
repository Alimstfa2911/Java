public class BinarySearch {
    public static void main(String args[] ) {
        int[] arr = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
        int target = 10;

        int low = 0, high = arr.length-1;

        while(low <= high) {

            int mid = low + (high - low)/2;
            if(arr[mid] > target) {
                high = mid;

            } else if( arr[mid] < target ){
                low = mid + 1;
            } else {
                System.out.print("Target found at " + mid);
                break;
            }
        }
    }
}