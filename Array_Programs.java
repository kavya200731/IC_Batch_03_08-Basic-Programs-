
import java.util.*;

public class Array_Programs {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Accept and display 10 array elements
        int[] arr = new int[10];

        System.out.println("Enter 10 array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array Elements:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // 2. Find the sum of all array elements
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        System.out.println("Sum of Array Elements: " + sum);

        // 3. Find the largest element in an array
        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        System.out.println("Largest Element: " + largest);

        // 4. Find the smallest element in an array
        int smallest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        System.out.println("Smallest Element: " + smallest);

        // 5. Count even and odd elements in an array
        int evenCount = 0;
        int oddCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even Elements: " + evenCount);
        System.out.println("Odd Elements: " + oddCount);

        // 6. Search for an element in an array
        System.out.println("Enter an element to search:");
        int search = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == search) {
                found = true;
                System.out.println("Element found at index: " + i);
                break;
            }
        }

        if (!found) {
            System.out.println("Element Not Found");
        }

        // 7. Reverse an array
        System.out.println("Reversed Array:");

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // 8. Sort an array in ascending order without built-in methods
        int[] sortedArr = arr.clone();

        for (int i = 0; i < sortedArr.length - 1; i++) {
            for (int j = 0; j < sortedArr.length - 1 - i; j++) {

                if (sortedArr[j] > sortedArr[j + 1]) {

                    int temp = sortedArr[j];
                    sortedArr[j] = sortedArr[j + 1];
                    sortedArr[j + 1] = temp;

                }
            }
        }

        System.out.println("Array in Ascending Order:");

        for (int i = 0; i < sortedArr.length; i++) {
            System.out.print(sortedArr[i] + " ");
        }
        System.out.println();

        // 9. Find the second-largest distinct element
        int secondLargest = 0;
        boolean secondFound = false;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < largest) {

                if (!secondFound || arr[i] > secondLargest) {
                    secondLargest = arr[i];
                    secondFound = true;
                }

            }
        }

        if (secondFound) {
            System.out.println("Second Largest Element: " + secondLargest);
        } else {
            System.out.println("No distinct second-largest element");
        }

        // 10. Remove duplicate elements from an array
        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < arr.length; i++) {

            boolean duplicate = false;

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }

            }

            if (!duplicate) {
                System.out.print(arr[i] + " ");
            }
        }

        System.out.println();

        sc.close();
    }
}
