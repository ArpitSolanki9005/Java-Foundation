package Assignement_Day2;
import java.util.Scanner;
public class LoopProblem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.print(i+"\t");
            } 
            }
        System.out.println("\n");
        }
        
        // Without using an if condition, write a Java program to print all odd numbers from 1 to 20.
       /*

       for (int i = 1; i <= 20; i+=2) {
            System.out.println(i);
        }

       */
        
    }
    


