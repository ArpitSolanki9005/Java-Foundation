//1.Problem: Create an integer array and print all its elements using a for loop.
package Assignment_Day4;

public class ExampleArray {
    public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25};

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Element at index " + i + ": " + arr[i]);
        }
    }
}
