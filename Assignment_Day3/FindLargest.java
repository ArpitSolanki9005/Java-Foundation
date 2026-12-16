// Q5. Create a method to find the largest of three numbers.
package Assignment_Day3;

public class FindLargest {
 static int findLargest(int a, int b, int c) {
        int largest = a;
        if (b > largest) {
            largest = b;
        }
        if (c > largest) {
            largest = c;
        }
        return largest;
    }  
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
        int num3 = 15;
        int largest = findLargest(num1, num2, num3);
        System.out.println("The largest of " + num1 + ", " + num2 + ", and " + num3 + " is: " + largest);
    } 
}
