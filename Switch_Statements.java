
import java.util.*;

public class Switch_Statements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. 
        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        System.out.println("Enter operator (+, -, *, /):");
        char operator = sc.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println("Addition: " + (num1 + num2));
                break;
            case '-':
                System.out.println("Subtraction: " + (num1 - num2));
                break;
            case '*':
                System.out.println("Multiplication: " + (num1 * num2));
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println("Division: " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }

        // 2. 
        System.out.println("Enter day number (1-7):");
        int day = sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid Day");
        }

        // 3.
        System.out.println("Enter month number (1-12):");
        int month = sc.nextInt();

        switch (month) {
            case 1:
                System.out.println("January");
                break;
            case 2:
                System.out.println("February");
                break;
            case 3:
                System.out.println("March");
                break;
            case 4:
                System.out.println("April");
                break;
            case 5:
                System.out.println("May");
                break;
            case 6:
                System.out.println("June");
                break;
            case 7:
                System.out.println("July");
                break;
            case 8:
                System.out.println("August");
                break;
            case 9:
                System.out.println("September");
                break;
            case 10:
                System.out.println("October");
                break;
            case 11:
                System.out.println("November");
                break;
            case 12:
                System.out.println("December");
                break;
            default:
                System.out.println("Invalid Month");
        }

        // 4. 
        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        switch (Character.toLowerCase(ch)) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Vowel");
                break;
            default:
                System.out.println("Not a Vowel");
        }

        // 5. 
        System.out.println("Enter product category (electronics/clothing/grocery):");
        String category = sc.next();

        System.out.println("Enter product price:");
        double price = sc.nextDouble();

        System.out.println("Enter quantity:");
        int quantity = sc.nextInt();

        double total = price * quantity;
        double discount = 0;

        switch (category.toLowerCase()) {
            case "electronics":
                discount = total * 0.10;
                break;
            case "clothing":
                discount = total * 0.05;
                break;
            case "grocery":
                discount = 0;
                break;
            default:
                System.out.println("Invalid Category");
        }

        if (category.equalsIgnoreCase("electronics")
                || category.equalsIgnoreCase("clothing")
                || category.equalsIgnoreCase("grocery")) {

            System.out.println("Total Amount: " + total);
            System.out.println("Discount: " + discount);
            System.out.println("Final Bill: " + (total - discount));
        }

        sc.close();
    }
}
