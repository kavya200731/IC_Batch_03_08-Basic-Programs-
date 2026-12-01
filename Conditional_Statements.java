import java.util.*;

public class Conditional_Statements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1.
        System.out.println("Enter a number :");
        int n = sc.nextShort();
        if (n < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Positive");
        }

        // 2.
        System.out.print("Enter num to check even or odd :");
        int n1 = sc.nextInt();
        if (n1 % 2 == 0) {
            System.out.println("Even number...!");
        } else {
            System.out.println("Odd number.....!");
        }

        // 3.
        System.out.println("Enter first number : ");
        int first = sc.nextInt();
        System.out.println("Enter Second number : ");
        int second = sc.nextInt();
        if (first < second) {
            System.out.println("Second number is Big...!");
        } else {
            System.out.println("First number is Big.....!");
        }

        // 4.
        System.out.println("Enter first number : ");
        int firs = sc.nextInt();
        System.out.println("Enter Second number : ");
        int secon = sc.nextInt();
        System.out.println("Enter Third number : ");
        int Thir = sc.nextInt();
        if (firs > secon) {
            if (firs > Thir) {
                System.out.println("First is Big....!");
            } else {
                System.out.println("Third is big");
            }
        } else if (secon > Thir) {
            System.out.println("Second is Big....!");
        } else {
            System.out.println("Third is Big...!");
        }

        // 5.
        System.out.println("Enter the age of you : ");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println("Eligible....!");
        } else {
            System.out.println("Not Eligible.....!");
        }

        // 6.
        System.out.println("Enter an year :");
        int year = sc.nextInt();
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("Leap Year.......!");
        }else{
            System.out.println("Not a Leap Year........!");
        }

        //7.
        System.out.println("Enter an character :");
        char ch = sc.next().charAt(0);
        Character.toLowerCase(ch);
        if(ch =='a' ||ch =='e'||ch =='i'||ch =='o'||ch =='u'){
            System.out.println("An Vowel...!");
        }else{
            System.out.println("Not an Vowel...!");
        }


        //8.
        System.out.println("enter marks...!");
        int marks = sc.nextInt();
        if(marks>=35){
            System.out.println("Pass......!");

            //9.
            if (marks<=100&&marks>=90) {
                System.out.println("A Grade");
            } else if (marks<=89&&marks>=75) {
                System.out.println("B Grade");
            } else if (marks<=74&&marks>=60) {
                System.out.println("C Grade");
            } else if (marks<=59&&marks>=35) {
                System.out.println("D Grade");
            }
        }else{
            System.out.println("Fail...");
        }

        //10.
        System.out.println("Enter a value to check whether it divide with both 5 & 11 :");
        int value = sc.nextInt();
        if (value%5==0&&value%11==0) {
            System.out.println("Divisible by both 5 and 11....!");
        } else {
            System.out.println("Not Divisible By Both 5 and 11...!");
        }
        
        sc.close();
    }
}
