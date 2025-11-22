package dstru2;

public class Exercises12 {
 //ONe:
    public static void printLower(int[][] matrix) {
        int n = matrix.length;

        System.out.println("Lower:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j <= i) {
                    System.out.print(matrix[i][j] + " ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    public static void printUpper(int[][] matrix) {
        int n = matrix.length;

        System.out.println("Upper:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j >= i) {
                    System.out.print(matrix[i][j] + " ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    ///TWO: 
      public static int[] storeLowerTriangular(int[][] matrix) {

        int n = matrix.length;
        int size = n * (n + 1) / 2;   // عدد عناصر الجزء السفلي

        int[] oneD = new int[size];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {

                int index = (i * (i + 1)) / 2 + j; // mapping
                oneD[index] = matrix[i][j];
            }
        }

        return oneD;

    }
}
