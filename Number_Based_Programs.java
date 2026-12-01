
import java.util.*;

public class Number_Based_Programs {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Check whether a number is Palindrome
        //name=eman (Not Palindrome) hahah=hahah(Palindrome)
        System.out.println("Enter a number to check Palindrome:");
        int num = sc.nextInt();

        int original = num;
        int temp = Math.abs(num);
        int reverse = 0;

        while (temp > 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        if (num >= 0 && original == reverse) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }

        // 2. Check whether a number is Armstrong
        System.out.println("Enter a number to check Armstrong:");
        int arm = sc.nextInt();

        int originalArm = arm;
        int tempArm = Math.abs(arm);
        int digits = 0;
        int sumArm = 0;

        int countTemp = tempArm;

        if (countTemp == 0) {
            digits = 1;
        } else {
            while (countTemp > 0) {
                digits++;
                countTemp = countTemp / 10;
            }
        }

        while (tempArm > 0) {
            int digit = tempArm % 10;
            sumArm += (int) Math.pow(digit, digits);
            tempArm = tempArm / 10;
        }

        if (arm >= 0 && sumArm == originalArm) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        // 3. Check whether a number is Prime
        System.out.println("Enter a number to check Prime:");
        int prime = sc.nextInt();

        boolean isPrime = true;

        if (prime <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= prime / i; i++) {
                if (prime % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }

        // 4. Print all Prime numbers between 1 and 100
        System.out.println("Prime numbers between 1 and 100:");

        for (int i = 2; i <= 100; i++) {
            boolean primeCheck = true;

            for (int j = 2; j <= i / j; j++) {
                if (i % j == 0) {
                    primeCheck = false;
                    break;
                }
            }

            if (primeCheck) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // 5. Find factors of a given number
        System.out.println("Enter a number to find Factors:");
        int factor = sc.nextInt();

        if (factor == 0) {
            System.out.println("Every non-zero integer is a factor of 0");
        } else {
            System.out.println("Factors:");

            for (int i = 1; i <= Math.abs(factor); i++) {
                if (factor % i == 0) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }

        // 6. Find GCD of two numbers
        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        int x = Math.abs(a);
        int y = Math.abs(b);

        while (y != 0) {
            int rem = x % y;
            x = y;
            y = rem;
        }

        System.out.println("GCD: " + x);

        // 7. Find LCM of two numbers
        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        int p = Math.abs(num1);
        int q = Math.abs(num2);

        int gcdA = p;
        int gcdB = q;

        while (gcdB != 0) {
            int rem = gcdA % gcdB;
            gcdA = gcdB;
            gcdB = rem;
        }

        if (p == 0 || q == 0) {
            System.out.println("LCM: 0");
        } else {
            long lcm = (long) p / gcdA * q;
            System.out.println("LCM: " + lcm);
        }

        // 8. Generate Fibonacci series up to N terms
        System.out.println("Enter number of Fibonacci terms:");
        int n = sc.nextInt();

        int first = 0;
        int second = 1;

        if (n <= 0) {
            System.out.println("Enter a positive number of terms");
        } else {
            for (int i = 1; i <= n; i++) {
                System.out.print(first + " ");

                int next = first + second;
                first = second;
                second = next;
            }
            System.out.println();
        }

        // 9. Check whether a number is Perfect
        System.out.println("Enter a number to check Perfect Number:");
        int perfect = sc.nextInt();

        int perfectSum = 0;

        if (perfect > 0) {
            for (int i = 1; i <= perfect / 2; i++) {
                if (perfect % i == 0) {
                    perfectSum = perfectSum + i;
                }
            }
        }

        if (perfect > 0 && perfectSum == perfect) {
            System.out.println("Perfect Number");
        } else {
            System.out.println("Not a Perfect Number");
        }

        // 10. Check whether a number is Strong
        System.out.println("Enter a number to check Strong Number:");
        int strong = sc.nextInt();

        int originalStrong = strong;
        int tempStrong = Math.abs(strong);
        int strongSum = 0;

        if (tempStrong == 0) {
            strongSum = 1;
        }

        while (tempStrong > 0) {
            int digit = tempStrong % 10;
            int factorial = 1;

            for (int i = 1; i <= digit; i++) {
                factorial = factorial * i;
            }

            strongSum = strongSum + factorial;
            tempStrong = tempStrong / 10;
        }

        if (strong >= 0 && strongSum == originalStrong) {
            System.out.println("Strong Number");
        } else {
            System.out.println("Not a Strong Number");
        }

        sc.close();
    }
}
