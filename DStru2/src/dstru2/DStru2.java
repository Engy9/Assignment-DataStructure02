/*Q1---> ُEngy
 Q2----> youssef ibrahim
Q3 ----> youssef hamdi
Q4 -----> fatma mohamed  */
package dstru2;

public class DStru2 extends Exercises12 {

    public static void main(String[] args) {
        //Exercise One:
                System.out.println("**QustionOne:");

        int[][] m1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] m2 = {
            {7, 8, 9},
            {3, 2, 1},
            {6, 5, 4}
        };

        System.out.println("=== First Matrix ===");
        printLower(m1);
        printUpper(m1);

        System.out.println("=== Second Matrix ===");
        printLower(m2);
        printUpper(m2);

        
                        System.out.println("");

//Exercise TWO:
                       System.out.println("**QustionTwo:");

int[][] matrix = {
            {10, 15, 20},
            {15, 30, 25},
            {20, 25, 40}
        };

        int n = matrix.length;
        int size = (n * (n + 1)) / 2;
        int[] oneDArray = new int[size];

        int index = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                oneDArray[index] = matrix[i][j];
                index++;
            }
        }
        System.out.print("1D Array: ");
        for (int i = 0; i < oneDArray.length; i++) {
            System.out.print(oneDArray[i] + " ");
        }

    }
}
