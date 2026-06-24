import java.util.Scanner;
// Creating the class and packages

public class Calculator {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int substract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        return a / b;
    }

    // MAIN METHOD
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        while (choice != 5) {
            System.out.println("Welcome to Calculator 🧮");
            System.out.println("1. Add");
            System.out.println("2. Substract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter first number: ");
                    int a = sc.nextInt();
                    System.out.print("Enter second number: ");
                    int b = sc.nextInt();
                    System.out.println("Result: " + add(a, b));
                    break;
                case 2:
                    System.out.print("Enter first number: ");
                    int c = sc.nextInt();
                    System.out.print("Enter second number: ");
                    int d = sc.nextInt();
                    System.out.println("Result: " + substract(c, d));
                    break;
                case 3:
                    System.out.print("Enter first number: ");
                    int e = sc.nextInt();
                    System.out.print("Enter second number: ");
                    int f = sc.nextInt();
                    System.out.println("Result: " + multiply(e, f));
                    break;
                case 4:
                    System.out.print("Enter first number: ");
                    int g = sc.nextInt();
                    System.out.print("Enter second number: ");
                    int h = sc.nextInt();
                    System.out.println("Result: " + divide(g, h));
                    break;
                case 5:
                    System.out.println("Thankyou for using calculator!!!");
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
        sc.close();

    }
}