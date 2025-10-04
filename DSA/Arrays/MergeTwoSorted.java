public class MergeTwoSorted {

    static int[] mergeWitExtraArray(int[] arr1, int[] arr2) {
        int n = arr1.length, m = arr2.length;
        int[] res = new int[n+m];

        int i = 0, j = 0, k = 0;

        while (i < n && j < m) {
            if (arr1[i] <= arr2[j]) {
                res[k++] = arr1[i++];
            } else {
                res[k++] = arr2[j++];
            }
        }

        while ( i < n) {
            res[k++] = arr1[i++];
        }

        while ( j < m) {
            res[k++] = arr2[j++];
        }

        return res;
    }

    public static void main(String args[]) {
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7};
        int[] arr2 = {1, 2, 4, 6, 9};

        int[] merged = mergeWitExtraArray(arr1, arr2);

        for ( int num : merged) {
            System.out.print(num + " ");
        }
    }
}