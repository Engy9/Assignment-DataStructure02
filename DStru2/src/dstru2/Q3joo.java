
//package dstru2;
public class Q3joo {
     public static boolean isSortedIterative(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }
    public static boolean isSortedRecursive(int[] arr, int index) {
        
        if (index == arr.length - 1) {
            return true;
        }
        if (arr[index] > arr[index + 1]) {
            return false;
        }

                 return isSortedRecursive(arr, index+1) ;
    }
}
public static void main(String[] args) {
        // TODO code application logic here
        int[] a1 = {1, 2, 2, 3, 3, 3, 4, 5};
        int[] a2 = {1, 3, 4, 9, 5, 4};

        System.out.println(Q3joo.isSortedIterative(a1) ? "Sorted" : "Not Sorted");
        System.out.println(Q3joo.isSortedRecursive(a1, 0) ? "Sorted" : "Not Sorted");

        System.out.println(Q3joo.isSortedIterative(a2) ? "Sorted" : "Not Sorted");
        System.out.println(Q3joo.isSortedRecursive(a2, 0) ? "Sorted" : "Not Sorted");
    }
