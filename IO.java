import java.util.*;

public class IO {
    public static void main(String[] args) {

        //1.
        Scanner sc = new Scanner(System.in);
        System.out.print("Name : ");
        String name = sc.next();
        System.out.print("age :");
        int age = sc.nextInt();
        System.out.println("Department : ");
        String dep = sc.next();
        System.out.print("Name : "+name);
         System.out.print(", age :"+age);
         System.out.println(", Department : "+dep);

         //2.
        System.out.println("Enter first number : ");
        int num1 = sc.nextInt();
        System.out.println("Enter Second number : ");
        int num2 =sc.nextInt();
        System.out.println("Sum of two numbers : "+(num1+num2));

        //3.
        System.out.println("Enter first number : ");
        int a = sc.nextInt();
        System.out.println("Enter Second number : ");
        int b =sc.nextInt();
        System.out.println("Addition : "+(a+b));
        System.out.println("Subtraction : "+(a-b));
        System.out.println("Multiplication : "+(a*b));
        System.out.println("Division : "+(double)(a/b));
        System.out.println("Modulo : "+(a%b));

        //4.
        System.out.println("Enter length : ");
        int length = sc.nextInt();
        System.out.println("Enter breadth : ");
        int  breadth =sc.nextInt();
        System.out.println("Area of Rectangle : "+(length*breadth));

        //5.
        final double pi = 3.14;
        System.out.println("Enter Radius of a Circle : ");
        int  radius =sc.nextInt();
        System.out.println("Area of Circle : "+(pi*radius*radius));

        //6.
        System.out.println("Enter celsius value;");
        double c = sc.nextDouble();
        System.out.println("Converted into fahrenheit : "+((c*1.8)+32));

        //7.
        System.out.println("Enter first number : ");
        int first = sc.nextInt();
        System.out.println("Enter Second number : ");
        int second =sc.nextInt();
        
        System.out.println(first+","+second);
        int temp = first;
        first = second;
        second = temp;
        System.out.println(first+","+second);

        //8.
        System.out.println("Before Swapping :"+first+","+second);
        first = first+second;
        second = first -second;
        first = first - second;
        System.out.println("After Swaping :"+first+","+second);
        
        //9.
        System.out.println("Enter Principle Amount : ");
        double p = sc.nextDouble();
        System.out.println("Enter Time : ");
        double t =sc.nextDouble();
        System.out.println("Enter Rate of Intrest : ");
        Double r = sc.nextDouble();
        System.out.println("Total intrest : "+((p*t*r)/100));

        //10.
        int sum = 0;
        for(int i = 1;i<=5;i++){
            System.out.println("Enter "+i+"value :");
            int num = sc.nextInt();
            sum += num;
        }
        System.out.println("Average of Five numbers are : "+(sum/5));
    
        sc.close();
    }
}