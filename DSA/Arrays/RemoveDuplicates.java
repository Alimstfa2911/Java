public class RemoveDuplicates {

    public static int removeDuplicates(int[] arr) {
        
        if (arr.length == 0) return 0;

        int i = 0;
        for (int j = 1; j<arr.length; j++) {
            if (arr[i] != arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }
        return i + 1;
    }

    public static void main(String args[]) {
        int[] arr = {1, 2, 3, 3, 4, 5, 6, 6, 7};

        int k = removeDuplicates(arr);

        System.out.println("Length :" + arr.length);
        
        for (int i = 0; i<k; i++ ) {
            System.out.print(arr[i] + " ");
        }
    }
}