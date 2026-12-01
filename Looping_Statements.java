
import java.util.*;

public class Looping_Statements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Print numbers from 1 to 100
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 2. Print even numbers between 1 and 100
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // 3. Print odd numbers between 1 and 100
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // 4. Multiplication table
        System.out.println("Enter a number for multiplication table:");
        int num = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }

        // 5. Sum of numbers from 1 to N
        System.out.println("Enter N value:");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum of numbers: " + sum);

        // 6. Factorial using while loop
        System.out.println("Enter a number to find factorial:");
        int factNum = sc.nextInt();

        long factorial = 1;
        int i = 1;

        if (factNum < 0) {
            System.out.println("Factorial is not defined for negative numbers");
        } else {
            while (i <= factNum) {
                factorial = factorial * i;
                i++;
            }

            System.out.println("Factorial: " + factorial);
        }

        // 7. Print numbers from 100 to 1 in reverse order
        for (int j = 100; j > 0; j--) {
            System.out.print(j + " ");
        }
        System.out.println();

        // 8. Count the number of digits
        System.out.println("Enter a number to count digits:");
        int digitNum = sc.nextInt();

        int temp = Math.abs(digitNum);
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                count++;
                temp = temp / 10;
            }
        }

        System.out.println("Number of digits: " + count);

        // 9. Sum of digits
        System.out.println("Enter a number to find sum of digits:");
        int sumNum = sc.nextInt();

        int temp2 = Math.abs(sumNum);
        int digitSum = 0;

        while (temp2 > 0) {
            int digit = temp2 % 10;
            digitSum = digitSum + digit;
            temp2 = temp2 / 10;
        }

        System.out.println("Sum of digits: " + digitSum);

        // 10. Reverse a given number
        System.out.println("Enter a number to reverse:");
        int reverseNum = sc.nextInt();

        int temp3 = Math.abs(reverseNum);
        int reverse = 0;

        while (temp3 > 0) {
            int digit = temp3 % 10;
            reverse = reverse * 10 + digit;
            temp3 = temp3 / 10;
        }

        if (reverseNum < 0) {
            reverse = -reverse;
        }

        System.out.println("Reversed Number: " + reverse);

        sc.close();
    }
}
