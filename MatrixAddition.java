public class MatrixAddition {
    public static void main(String args[]) {
        int[][] A = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] B = {
            {7, 8, 9},
            {10, 11, 12}
        };

        int rows = A.length, cols = A[0].length;
        int[][] sum = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols ; j++) {
                sum[i][j] = A[i][j] + B[i][j];
            }
        }

        System.out.println("Matrix addition : ");
        
        for (int[] row : sum ) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}