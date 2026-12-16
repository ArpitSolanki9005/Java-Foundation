// Q2. Create a method to add two numbers and return their sum.
package Assignment_Day3;

public class Sum {
    static int addNumbers(int a, int b) {
        return a + b;
    }   
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
        int sum = addNumbers(num1, num2);
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
    }
}
