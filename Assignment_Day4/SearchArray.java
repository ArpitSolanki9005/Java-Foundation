// Search for an element in an array
package Assignment_Day4;

public class SearchArray {
    public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25,7,80,4,90,100 ,};
        int target = 4;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println(target + " found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(target + " not found in the array.");
        }
    }
}
