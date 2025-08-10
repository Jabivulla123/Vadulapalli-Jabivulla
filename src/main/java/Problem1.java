import java.util.Scanner;
public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number a: ");
        double a = sc.nextDouble();
        System.out.print("Enter number b: ");
        double b = sc.nextDouble();
        System.out.print("Enter operation (add, subtract, multiply, divide): ");
        String op = sc.next();
        if (op.equalsIgnoreCase("add")) {
            System.out.println("Result: " + (a + b));
        } else if (op.equalsIgnoreCase("subtract")) {
            System.out.println("Result: " + (a - b));
        } else if (op.equalsIgnoreCase("multiply")) {
            System.out.println("Result: " + (a * b));
        } else if (op.equalsIgnoreCase("divide")) {
            if (b != 0) {
                System.out.println("Result: " + (a / b));
            } else {
                System.out.println("Error: Division by zero is not allowed.");
            }
        } else {
            System.out.println("Error: Invalid operation.");
        }
    }
}