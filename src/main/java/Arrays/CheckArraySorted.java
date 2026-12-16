
public class CheckArraySorted {

    public static boolean isSorted(int[] arr) {

        if (arr == null || arr.length <= 1) {
            return true;
        }

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] arr1 = {10, 20, 30, 40, 50};
        int[] arr2 = {10, 30, 20, 40};
        int[] arr3 = {5, 5, 10, 10, 20};

        System.out.println("Array 1 sorted: " + isSorted(arr1));
        System.out.println("Array 2 sorted: " + isSorted(arr2));
        System.out.println("Array 3 sorted: " + isSorted(arr3));
    }
}
