
import java.util.*;

public class Pattern_Programs {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Increasing Star Pattern
        // *
        // * *
        // * * *
        // * * * *
        // * * * * *

        System.out.println("1. Increasing Star Pattern:");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 2. Decreasing Star Pattern
        // * * * * *
        // * * * *
        // * * *
        // * *
        // *

        System.out.println("2. Decreasing Star Pattern:");

        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 3. Increasing Number Pattern
        // 1
        // 12
        // 123
        // 1234
        // 12345

        System.out.println("3. Increasing Number Pattern:");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        // 4. Repeated Number Pattern
        // 1
        // 22
        // 333
        // 4444
        // 55555

        System.out.println("4. Repeated Number Pattern:");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }

        // 5. Pyramid Star Pattern
        //     *
        //    ***
        //   *****
        //  *******
        // *********

        System.out.println("5. Pyramid Star Pattern:");

        for (int i = 1; i <= 5; i++) {

            // Print spaces
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }

            // Print stars
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            System.out.println();
        }

        sc.close();
    }
}
