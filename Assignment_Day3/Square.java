// Q3. Create a method to find the square of a number.
// Q4. Create a method to check whether a number is even or odd.

package Assignment_Day3;

public class Square {
    static int findSquare(int n) {
        return n * n;
    }

    static boolean isEven(int n) {
        return n % 2 == 0;
    }


    public static void main(String[] args) {
        int num = 7;
        // int square = findSquare(num);
        // System.out.println("The square of " + num + " is: " + square);
           if (isEven(num)) {
                System.out.println(num + " is even.");
            } else {
                System.out.println(num + " is odd.");
            }     
    }
}
