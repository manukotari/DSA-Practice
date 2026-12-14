
public class SecondLargestElement {

    public static int findSecondLargest(int[] arr) {

        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements");
        }

        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("No distinct second largest element");
        }

        return secondLargest;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 20, 5};

        int result = findSecondLargest(arr);

        System.out.println("Second Largest Element: " + result);
    }
}
