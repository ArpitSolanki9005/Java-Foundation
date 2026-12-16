//3.Problem: Find the largest element in an array
//4.Problem: Given an integer array, find the smallest element in the array.
package Assignment_Day4;

public class ExampleArray3 {
    public static void main(String[] args) {
        // int[] arr = {5, 10, 15, 20, 25};
        int[] arr = {5, 10, 3, 20, 25};
        // int largest = arr[0];
        int smallest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            // if (arr[i] > largest) {
            //     largest = arr[i];
            // }
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        // System.out.println("Largest element = " + largest);
        System.out.println("Smallest element = " + smallest);
    }
}
