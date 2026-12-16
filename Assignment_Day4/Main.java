// Lesson 6: Find Sum of Array Elements
// Problem: Given an array, calculate the sum of all elements.
package Assignment_Day4;

public class Main {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        System.out.println("Sum = " + sum);
    }
}
